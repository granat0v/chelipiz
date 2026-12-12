package aquamarine.aquamarine2.client.render.fx;

import aquamarine.aquamarine2.client.module.impl.render.MotionBlur;
import aquamarine.aquamarine2.client.render.gl.GlStateBackup;
import aquamarine.aquamarine2.client.render.gl.RenderTarget;
import aquamarine.aquamarine2.client.render.gl.ShaderProgram;
import aquamarine.aquamarine2.client.render.world.WorldProjection;
import java.nio.FloatBuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Per-pixel camera motion blur (before the hand is drawn): each pixel is reprojected with the previous frame's
 * camera to get its screen velocity, then sampled along it. The previous camera is itself eased toward the current
 * one, which is what the "Speed" setting controls: the blur direction and length change smoothly between frames.
 */
public final class MotionBlurPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/MotionBlur");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final RenderTarget SCENE = new RenderTarget();
    private static final Matrix4f PREV_VIEW = new Matrix4f();
    private static final Matrix4f PREV_PROJ = new Matrix4f();
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final Matrix4f TMP = new Matrix4f();

    private static ShaderProgram program;
    /** One program per sample count (fixed loop), see {@link ShaderProgram#inject}. */
    private static final it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap<ShaderProgram> VARIANTS =
            new it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap<>();

    private static ShaderProgram variant(int samples) {
        ShaderProgram p = VARIANTS.get(samples);
        if (p == null) {
            p = ShaderProgram.fromResources("aquamarine:motion_blur_" + samples,
                    "assets/aquamarine2/fx/fullscreen.vsh", "assets/aquamarine2/fx/motion_blur.fsh",
                    "#define SAMPLES " + samples);
            VARIANTS.put(samples, p);
        }
        return p;
    }
    private static int framebuffer;
    private static int vertexArray;
    private static int linear;
    private static int nearest;
    private static boolean broken;
    private static boolean havePrev;
    private static boolean activeLastFrame;
    private static int warmupFrames;
    private static int lastWidth;
    private static int lastHeight;
    private static double prevX;
    private static double prevY;
    private static double prevZ;
    private static long lastNanos;

    private MotionBlurPass() {
    }

    public static void render() {
        MotionBlur module = MotionBlur.active();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (broken || module == null || mc.world == null) {
            havePrev = false;
            activeLastFrame = false;
            warmupFrames = 2;
            lastWidth = 0;
            lastHeight = 0;
            lastNanos = 0L;
            return;
        }
        if (!WorldProjection.isReady()) {
            havePrev = false;
            warmupFrames = 2;
            return;
        }
        if (!activeLastFrame) {
            activeLastFrame = true;
            havePrev = false;
            warmupFrames = 2;
            lastNanos = 0L;
        }
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)
                || !(target.getDepthAttachment() instanceof GlTexture depth)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        if (width != lastWidth || height != lastHeight) {
            lastWidth = width;
            lastHeight = height;
            havePrev = false;
            warmupFrames = 2;
        }
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 1f / 60f : Math.min(0.1f, Math.max(1.0e-4f, (now - lastNanos) / 1.0e9f));
        lastNanos = now;
        Matrix4f view = WorldProjection.view();
        Matrix4f proj = WorldProjection.projection();
        double cx = WorldProjection.cameraX();
        double cy = WorldProjection.cameraY();
        double cz = WorldProjection.cameraZ();
        if (!havePrev || Math.abs(cx - prevX) + Math.abs(cy - prevY) + Math.abs(cz - prevZ) > 8.0) {
            remember(view, proj, cx, cy, cz);
            warmupFrames = 2;
            return;
        }
        if (warmupFrames > 0) {
            // The first enable, a resize or a camera cut must never sample an uninitialised/stale history frame.
            remember(view, proj, cx, cy, cz);
            warmupFrames--;
            return;
        }
        STATE.save();
        try {
            GlStateBackup.neutral();
            init();
            glDisable(GL_BLEND);
            glDepthMask(false);
            SCENE.ensureSize(width, height);
            glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, color.getGlId(), 0);
            SCENE.bindAsOutput();
            glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
            glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);

            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, color.getGlId(), 0);
            glViewport(0, 0, width, height);
            glColorMask(true, true, true, false);
            glBindVertexArray(vertexArray);
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, depth.getGlId());
            glBindSampler(1, nearest);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, SCENE.texture());
            glBindSampler(0, linear);
            program = variant(module.samples());
            program.bind();
            program.setInt("uScene", 0);
            program.setInt("uDepth", 1);
            proj.invert(INV_PROJ);
            view.invert(INV_VIEW);
            // previous view-projection, relative to the current camera position
            TMP.set(PREV_PROJ).mul(PREV_VIEW);
            try (MemoryStack stack = MemoryStack.stackPush()) {
                FloatBuffer buf = stack.mallocFloat(16);
                glUniformMatrix4fv(program.uniform("uInvProj"), false, INV_PROJ.get(buf));
                glUniformMatrix4fv(program.uniform("uInvView"), false, INV_VIEW.get(buf));
                glUniformMatrix4fv(program.uniform("uPrevViewProj"), false, TMP.get(buf));
            }
            program.setVec3("uCamDelta", (float) (cx - prevX), (float) (cy - prevY), (float) (cz - prevZ));
            // the remembered camera trails by about 1/response seconds, independent of the frame rate
            program.setFloat("uScale", module.strength() * 1.6f);
            program.setFloat("uMaxLen", module.maxLength());
            program.setInt("uSamples", module.samples());
            program.setFloat("uAspect", (float) width / Math.max(1, height));
            glDrawArrays(GL_TRIANGLES, 0, 3);
            glBindSampler(1, 0);
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, 0);
            glActiveTexture(GL_TEXTURE0);
        } catch (Throwable t) {
            broken = true;
            LOGGER.error("Motion blur is not available on this system", t);
        } finally {
            STATE.restore();
        }
        // ease the remembered camera toward the current one: smooth changes of the blur
        float k = 1f - (float) Math.exp(-dt * module.response());
        lerpMatrix(PREV_VIEW, view, k);
        lerpMatrix(PREV_PROJ, proj, k);
        prevX += (cx - prevX) * k;
        prevY += (cy - prevY) * k;
        prevZ += (cz - prevZ) * k;
    }

    private static void remember(Matrix4f view, Matrix4f proj, double x, double y, double z) {
        PREV_VIEW.set(view);
        PREV_PROJ.set(proj);
        prevX = x;
        prevY = y;
        prevZ = z;
        havePrev = true;
    }

    /** Component-wise blend; fine for small rotations between frames (the view is re-orthonormalised). */
    private static void lerpMatrix(Matrix4f a, Matrix4f b, float k) {
        for (int c = 0; c < 4; c++) {
            for (int r = 0; r < 4; r++) {
                float va = a.get(c, r);
                a.set(c, r, va + (b.get(c, r) - va) * k);
            }
        }
    }

    private static void init() {
        if (program != null) {
            return;
        }
        program = ShaderProgram.fromResources("aquamarine:motion_blur", "assets/aquamarine2/fx/fullscreen.vsh",
                "assets/aquamarine2/fx/motion_blur.fsh");
        framebuffer = glGenFramebuffers();
        vertexArray = glGenVertexArrays();
        linear = sampler(GL_LINEAR);
        nearest = sampler(GL_NEAREST);
    }

    private static int sampler(int filter) {
        int s = glGenSamplers();
        glSamplerParameteri(s, GL_TEXTURE_MIN_FILTER, filter);
        glSamplerParameteri(s, GL_TEXTURE_MAG_FILTER, filter);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_COMPARE_MODE, GL_NONE);
        return s;
    }
}
