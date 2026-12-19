package zombie.client.render.gl;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Dual Kawase blur (Marius Bjørge, "Bandwidth-Efficient Rendering", SIGGRAPH 2015) — the same technique KDE
 * KWin and modern compositors use for frosted glass. The source is repeatedly down-sampled with a 5-tap filter
 * and up-sampled with an 8-tap tent filter, which gives a very wide, smooth gaussian-like blur for a fraction of
 * the cost of a separable gaussian.
 */
public final class KawaseBlur {
    /** {iterations, offset} per strength level 1..10. */
    private static final float[][] LEVELS = {
            {1, 1.25f}, {2, 1.5f}, {2, 2.5f}, {3, 2.0f}, {3, 2.75f},
            {3, 3.5f}, {4, 2.75f}, {4, 3.5f}, {5, 3.0f}, {5, 4.0f}
    };
    private static final int MAX_ITERATIONS = 5;

    /**
     * Roughly how far (in pixels of the blurred source) a blur of this strength spreads a single bright pixel
     * before it fades below one 8-bit step. Used to pad scissor boxes.
     */
    public static int reach(int strength) {
        float[] level = LEVELS[Math.max(1, Math.min(LEVELS.length, strength)) - 1];
        return (int) Math.ceil(level[1] * (1 << ((int) level[0] + 1)) * 1.25f);
    }

    private final ShaderProgram down;
    private final ShaderProgram up;
    private final RenderTarget[] targets = new RenderTarget[MAX_ITERATIONS];
    private final int vertexArray;
    private final int sampler;

    private int resultTexture;
    private int resultWidth;
    private int resultHeight;

    public KawaseBlur() {
        this(false);
    }

    /** @param hdr half-float targets: no banding in faint gradients (bloom), values above 1 survive */
    public KawaseBlur(boolean hdr) {
        down = ShaderProgram.fromResources("zombie:blur_down",
                "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/blur_down.fsh");
        down.bind();
        down.setInt("uTexture", 0);
        up = ShaderProgram.fromResources("zombie:blur_up",
                "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/blur_up.fsh");
        up.bind();
        up.setInt("uTexture", 0);
        for (int i = 0; i < targets.length; i++) {
            targets[i] = hdr ? new RenderTarget(false, false, org.lwjgl.opengl.GL30.GL_RGBA16F) : new RenderTarget();
        }
        vertexArray = glGenVertexArrays();

        // Minecraft binds its own sampler objects to texture units, which would override texture parameters.
        // We use a dedicated linear/clamp sampler so every tap of the kernel is bilinear-filtered.
        sampler = glGenSamplers();
        glSamplerParameteri(sampler, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
        glSamplerParameteri(sampler, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glSamplerParameteri(sampler, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(sampler, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
    }

    /**
     * Blurs {@code sourceTexture}. Must be called with GL state saved; it leaves arbitrary state behind.
     *
     * @param strength   1..10
     * @param saturation colour saturation applied on the final pass (1 = unchanged)
     */
    public void render(int sourceTexture, int width, int height, int strength, float saturation) {
        render(sourceTexture, width, height, strength, saturation, null, 0);
    }

    /**
     * Blurs {@code sourceTexture}, optionally scissoring the largest levels to {@code rect} (padded by the blur
     * reach plus {@code padSrcPx} pixels of {@code sourceTexture}) so small silhouettes do not pay full-screen cost.
     */
    public void render(int sourceTexture, int width, int height, int strength, float saturation,
                       ScreenRect rect, int padSrcPx) {
        float[] level = LEVELS[Math.max(1, Math.min(LEVELS.length, strength)) - 1];
        int iterations = (int) level[0];
        float offset = level[1];
        int reachPx = reach(strength);

        for (int i = 0; i < iterations; i++) {
            targets[i].ensureSize(width >> (i + 1), height >> (i + 1));
        }

        glDisable(GL_BLEND);
        glDisable(GL_DEPTH_TEST);
        glDisable(GL_SCISSOR_TEST);
        glDisable(GL_CULL_FACE);
        glDisable(GL_STENCIL_TEST);
        glColorMask(true, true, true, true);
        glBindVertexArray(vertexArray);
        glActiveTexture(GL_TEXTURE0);
        glBindSampler(0, sampler);

        // Down-sampling chain.
        down.bind();
        down.setFloat("uOffset", offset);
        for (int i = 0; i < iterations; i++) {
            RenderTarget target = targets[i];
            target.bindAsOutput();
            glBindTexture(GL_TEXTURE_2D, i == 0 ? sourceTexture : targets[i - 1].texture());
            down.setVec2("uHalfPixel", 0.5f / target.width(), 0.5f / target.height());
            down.setFloat("uSaturation", iterations == 1 ? saturation : 1.0f);
            if (rect != null && i <= 1) {
                int pad = Math.max(4, ((padSrcPx + reachPx) >> (i + 1)) + (int) Math.ceil(offset) + 3);
                glClearColor(0f, 0f, 0f, 0f);
                glClear(GL_COLOR_BUFFER_BIT);
                if (rect.apply(target.width(), target.height(), pad)) {
                    glDrawArrays(GL_TRIANGLES, 0, 3);
                }
                glDisable(GL_SCISSOR_TEST);
            } else {
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }
        }

        // Up-sampling chain (stops at half resolution — the result is magnified bilinearly for free).
        up.bind();
        up.setFloat("uOffset", offset);
        for (int i = iterations - 1; i > 0; i--) {
            RenderTarget target = targets[i - 1];
            target.bindAsOutput();
            glBindTexture(GL_TEXTURE_2D, targets[i].texture());
            up.setVec2("uHalfPixel", 0.5f / target.width(), 0.5f / target.height());
            up.setFloat("uSaturation", i == 1 ? saturation : 1.0f);
            if (rect != null && i - 1 <= 1) {
                int pad = Math.max(4, ((padSrcPx + reachPx) >> i) + (int) Math.ceil(offset) + 3);
                if (rect.apply(target.width(), target.height(), pad)) {
                    glDrawArrays(GL_TRIANGLES, 0, 3);
                }
                glDisable(GL_SCISSOR_TEST);
            } else {
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }
        }

        resultTexture = targets[0].texture();
        resultWidth = targets[0].width();
        resultHeight = targets[0].height();
    }

    public int resultTexture() {
        return resultTexture;
    }

    public int resultWidth() {
        return resultWidth;
    }

    public int resultHeight() {
        return resultHeight;
    }

    public void delete() {
        for (RenderTarget target : targets) {
            target.delete();
        }
        down.delete();
        up.delete();
        glDeleteVertexArrays(vertexArray);
        glDeleteSamplers(sampler);
    }
}
