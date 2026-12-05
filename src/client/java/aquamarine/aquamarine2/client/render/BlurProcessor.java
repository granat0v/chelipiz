package aquamarine.aquamarine2.client.render;

import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL12C;
import org.lwjgl.opengl.GL13C;
import org.lwjgl.opengl.GL15C;
import org.lwjgl.opengl.GL20C;
import org.lwjgl.opengl.GL30C;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/**
 * Multi-pass Dual-Kawase FBO blur processor.
 * Reads directly from Minecraft's color texture into progressive downsampled ping-pong FBOs
 * and upsamples back to a clean half-res frosted glass texture with zero noise or feedback loops.
 */
public final class BlurProcessor implements AutoCloseable {
    private static final int LEVELS = 3; // 1/2, 1/4, 1/8 resolution pyramid

    private GlShader shader;
    private int quadVao;
    private int quadVbo;

    private final int[] fbos = new int[LEVELS];
    private final int[] texs = new int[LEVELS];
    private final int[] widths = new int[LEVELS];
    private final int[] heights = new int[LEVELS];

    private int lastFbW = -1;
    private int lastFbH = -1;
    private boolean initialized = false;

    public void initIfNeeded() {
        if (initialized) {
            return;
        }
        shader = new GlShader(
                "/assets/aquamarine2/shaders/blur_kawase.vsh",
                "/assets/aquamarine2/shaders/blur_kawase.fsh"
        );

        quadVao = GL30C.glGenVertexArrays();
        quadVbo = GL15C.glGenBuffers();

        GL30C.glBindVertexArray(quadVao);
        GL15C.glBindBuffer(GL15C.GL_ARRAY_BUFFER, quadVbo);

        float[] fullscreenVerts = {
                -1.0f, -1.0f, 0.0f, 0.0f,
                 1.0f, -1.0f, 1.0f, 0.0f,
                 1.0f,  1.0f, 1.0f, 1.0f,
                -1.0f, -1.0f, 0.0f, 0.0f,
                 1.0f,  1.0f, 1.0f, 1.0f,
                -1.0f,  1.0f, 0.0f, 1.0f
        };
        FloatBuffer buf = MemoryUtil.memAllocFloat(fullscreenVerts.length);
        buf.put(fullscreenVerts).flip();
        GL15C.glBufferData(GL15C.GL_ARRAY_BUFFER, buf, GL15C.GL_STATIC_DRAW);
        MemoryUtil.memFree(buf);

        int stride = 4 * Float.BYTES;
        GL20C.glEnableVertexAttribArray(0);
        GL20C.glVertexAttribPointer(0, 2, GL11C.GL_FLOAT, false, stride, 0L);
        GL20C.glEnableVertexAttribArray(1);
        GL20C.glVertexAttribPointer(1, 2, GL11C.GL_FLOAT, false, stride, 2L * Float.BYTES);

        GL30C.glBindVertexArray(0);
        GL15C.glBindBuffer(GL15C.GL_ARRAY_BUFFER, 0);
        initialized = true;
    }

    private void ensureTargets(int fbW, int fbH) {
        if (fbW == lastFbW && fbH == lastFbH && texs[0] != 0) {
            return;
        }
        deleteTargets();
        lastFbW = fbW;
        lastFbH = fbH;

        int w = Math.max(2, fbW / 2);
        int h = Math.max(2, fbH / 2);
        for (int i = 0; i < LEVELS; i++) {
            widths[i] = w;
            heights[i] = h;

            int tex = GL11C.glGenTextures();
            GL11C.glBindTexture(GL11C.GL_TEXTURE_2D, tex);
            GL11C.glTexImage2D(GL11C.GL_TEXTURE_2D, 0, GL11C.GL_RGBA8, w, h, 0, GL11C.GL_RGBA, GL11C.GL_UNSIGNED_BYTE, (ByteBuffer) null);
            GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_MIN_FILTER, GL11C.GL_LINEAR);
            GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_MAG_FILTER, GL11C.GL_LINEAR);
            GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_WRAP_S, GL12C.GL_CLAMP_TO_EDGE);
            GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_WRAP_T, GL12C.GL_CLAMP_TO_EDGE);

            int fbo = GL30C.glGenFramebuffers();
            GL30C.glBindFramebuffer(GL30C.GL_FRAMEBUFFER, fbo);
            GL30C.glFramebufferTexture2D(GL30C.GL_FRAMEBUFFER, GL30C.GL_COLOR_ATTACHMENT0, GL11C.GL_TEXTURE_2D, tex, 0);

            texs[i] = tex;
            fbos[i] = fbo;

            w = Math.max(2, w / 2);
            h = Math.max(2, h / 2);
        }
    }

    /**
     * Executes Dual-Kawase blur on sourceTexId and returns the blurred GL texture ID.
     */
    public int process(int sourceTexId, int fbW, int fbH, float radiusStrength) {
        if (sourceTexId <= 0 || fbW <= 2 || fbH <= 2 || radiusStrength <= 0.05f) {
            return sourceTexId;
        }
        initIfNeeded();
        ensureTargets(fbW, fbH);

        GL11C.glDisable(GL11C.GL_BLEND);
        GL11C.glDisable(GL11C.GL_SCISSOR_TEST);
        GL11C.glDisable(GL11C.GL_DEPTH_TEST);
        GL11C.glDisable(GL11C.GL_CULL_FACE);

        shader.bind();
        shader.setInt("uTex", 0);
        GL13C.glActiveTexture(GL13C.GL_TEXTURE0);
        GL30C.glBindVertexArray(quadVao);

        int maxLevel = radiusStrength < 4.5f ? 1 : (radiusStrength < 10.0f ? 2 : 2);
        float offsetScale = Math.max(0.65f, radiusStrength / 5.5f);

        // Downsample chain: sourceTex -> level 0 -> level 1 -> level 2
        int currentSrc = sourceTexId;
        int srcW = fbW;
        int srcH = fbH;
        shader.setInt("uPassType", 0);
        for (int i = 0; i <= maxLevel; i++) {
            GL30C.glBindFramebuffer(GL30C.GL_FRAMEBUFFER, fbos[i]);
            GL11C.glViewport(0, 0, widths[i], heights[i]);
            GL11C.glBindTexture(GL11C.GL_TEXTURE_2D, currentSrc);
            shader.setVec2("uTexelSize", 1.0f / srcW, 1.0f / srcH);
            shader.setFloat("uOffset", 1.0f + offsetScale * (0.45f + i * 0.35f));
            GL11C.glDrawArrays(GL11C.GL_TRIANGLES, 0, 6);

            currentSrc = texs[i];
            srcW = widths[i];
            srcH = heights[i];
        }

        // Upsample chain: level maxLevel -> ... -> level 0
        shader.setInt("uPassType", 1);
        for (int i = maxLevel - 1; i >= 0; i--) {
            GL30C.glBindFramebuffer(GL30C.GL_FRAMEBUFFER, fbos[i]);
            GL11C.glViewport(0, 0, widths[i], heights[i]);
            GL11C.glBindTexture(GL11C.GL_TEXTURE_2D, texs[i + 1]);
            shader.setVec2("uTexelSize", 1.0f / widths[i + 1], 1.0f / heights[i + 1]);
            shader.setFloat("uOffset", 1.0f + offsetScale * 0.55f);
            GL11C.glDrawArrays(GL11C.GL_TRIANGLES, 0, 6);
        }

        return texs[0];
    }

    private void deleteTargets() {
        for (int i = 0; i < LEVELS; i++) {
            if (fbos[i] != 0) {
                GL30C.glDeleteFramebuffers(fbos[i]);
                fbos[i] = 0;
            }
            if (texs[i] != 0) {
                GL11C.glDeleteTextures(texs[i]);
                texs[i] = 0;
            }
        }
    }

    @Override
    public void close() {
        deleteTargets();
        if (quadVao != 0) {
            GL30C.glDeleteVertexArrays(quadVao);
            quadVao = 0;
        }
        if (quadVbo != 0) {
            GL15C.glDeleteBuffers(quadVbo);
            quadVbo = 0;
        }
        if (shader != null) {
            shader.close();
            shader = null;
        }
        initialized = false;
    }
}
