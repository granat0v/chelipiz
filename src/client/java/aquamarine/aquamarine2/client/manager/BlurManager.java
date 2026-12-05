package aquamarine.aquamarine2.client.manager;

import aquamarine.aquamarine2.client.render.Shader;
import aquamarine.aquamarine2.client.render.Shaders;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.*;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/**
 * Hardware-downsampled two-pass separable Gaussian blur manager.
 * Captures the rendered backbuffer (FBO 0) at half resolution and performs multi-pass ping-pong Gaussian blur
 * while saving & restoring all OpenGL bindings cleanly.
 */
public class BlurManager {
    private int fboA = 0, texA = 0;
    private int fboB = 0, texB = 0;
    private int w = 0, h = 0;
    private int quadVao = 0;
    private int quadVbo = 0;
    private final Matrix4f identity = new Matrix4f().identity();
    private boolean hasValidBlur = false;

    private void ensureSize(int targetW, int targetH) {
        if (targetW <= 0 || targetH <= 0) return;
        if (targetW == w && targetH == h && fboA != 0) return;
        dispose();
        w = targetW;
        h = targetH;

        int[] pairA = createFbo(w, h);
        fboA = pairA[0];
        texA = pairA[1];

        int[] pairB = createFbo(w, h);
        fboB = pairB[0];
        texB = pairB[1];
    }

    private int[] createFbo(int width, int height) {
        int fbo = GL30.glGenFramebuffers();
        int tex = GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex);
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, width, height,
                          0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, 0L);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);

        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
        GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, tex, 0);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
        return new int[]{fbo, tex};
    }

    private void ensureQuad() {
        if (quadVao != 0) return;
        quadVao = GL30.glGenVertexArrays();
        quadVbo = GL15.glGenBuffers();
        // Fullscreen NDC quad (-1..1) with matching UVs (0..1) and white color
        float[] verts = new float[]{
                -1f, -1f, 0f, 0f, 1f, 1f, 1f, 1f,
                 1f, -1f, 1f, 0f, 1f, 1f, 1f, 1f,
                 1f,  1f, 1f, 1f, 1f, 1f, 1f, 1f,
                -1f, -1f, 0f, 0f, 1f, 1f, 1f, 1f,
                 1f,  1f, 1f, 1f, 1f, 1f, 1f, 1f,
                -1f,  1f, 0f, 1f, 1f, 1f, 1f, 1f,
        };
        FloatBuffer fb = BufferUtils.createFloatBuffer(verts.length);
        fb.put(verts).flip();

        GL30.glBindVertexArray(quadVao);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, quadVbo);
        GL15.glBufferData(GL15.GL_ARRAY_BUFFER, fb, GL15.GL_STATIC_DRAW);
        int stride = 8 * 4;
        GL20.glEnableVertexAttribArray(0);
        GL20.glVertexAttribPointer(0, 2, GL11.GL_FLOAT, false, stride, 0L);
        GL20.glEnableVertexAttribArray(1);
        GL20.glVertexAttribPointer(1, 2, GL11.GL_FLOAT, false, stride, 8L);
        GL20.glEnableVertexAttribArray(2);
        GL20.glVertexAttribPointer(2, 4, GL11.GL_FLOAT, false, stride, 16L);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
        GL30.glBindVertexArray(0);
    }

    public void captureAndBlur(float radius) {
        MinecraftClient mc = MinecraftClient.getInstance();
        int fbW = mc.getWindow().getFramebufferWidth();
        int fbH = mc.getWindow().getFramebufferHeight();
        if (fbW <= 4 || fbH <= 4 || radius <= 0.2f) {
            hasValidBlur = false;
            return;
        }

        int prevProg = GL11.glGetInteger(GL20.GL_CURRENT_PROGRAM);
        int prevVao = GL11.glGetInteger(GL30.GL_VERTEX_ARRAY_BINDING);
        int prevVbo = GL11.glGetInteger(GL15.GL_ARRAY_BUFFER_BINDING);
        int prevRead = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
        int prevDraw = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
        int prevActive = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        int prevTex = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
        boolean prevScissor = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
        boolean prevDepth = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        boolean prevBlend = GL11.glIsEnabled(GL11.GL_BLEND);
        IntBuffer vp = BufferUtils.createIntBuffer(16);
        GL11.glGetIntegerv(GL11.GL_VIEWPORT, vp);

        int halfW = Math.max(2, fbW / 2);
        int halfH = Math.max(2, fbH / 2);
        ensureSize(halfW, halfH);
        ensureQuad();

        GL11.glDisable(GL11.GL_SCISSOR_TEST);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDisable(GL11.GL_BLEND);

        // Downsample live window backbuffer (FBO 0) into fboA with hardware linear filter
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, 0);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, fboA);
        GL30.glBlitFramebuffer(0, 0, fbW, fbH, 0, 0, w, h, GL11.GL_COLOR_BUFFER_BIT, GL11.GL_LINEAR);

        GL11.glViewport(0, 0, w, h);
        Shader s = Shaders.blur();
        s.bind();
        s.setMat4("uProj", identity);
        s.setMat4("uModel", identity);
        s.setInt("uTex", 0);
        GL30.glBindVertexArray(quadVao);

        int iterations = radius > 10f ? 2 : 1;
        float passRad = radius / (iterations * 2.2f);
        for (int i = 0; i < iterations; i++) {
            float rStep = passRad * (1f + i * 0.65f);
            // Horizontal pass: texA -> fboB
            GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fboB);
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, texA);
            s.setVec2("uDir", 1f / w, 0f);
            s.setFloat("uRadius", rStep);
            GL11.glDrawArrays(GL11.GL_TRIANGLES, 0, 6);

            // Vertical pass: texB -> fboA
            GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fboA);
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, texB);
            s.setVec2("uDir", 0f, 1f / h);
            s.setFloat("uRadius", rStep);
            GL11.glDrawArrays(GL11.GL_TRIANGLES, 0, 6);
        }

        hasValidBlur = true;

        // Restore GL state
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, prevRead);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, prevDraw);
        GL11.glViewport(vp.get(0), vp.get(1), vp.get(2), vp.get(3));
        if (prevScissor) GL11.glEnable(GL11.GL_SCISSOR_TEST);
        if (prevDepth) GL11.glEnable(GL11.GL_DEPTH_TEST);
        if (prevBlend) GL11.glEnable(GL11.GL_BLEND);

        GL11.glBindTexture(GL11.GL_TEXTURE_2D, prevTex);
        GL13.glActiveTexture(prevActive);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, prevVbo);
        GL30.glBindVertexArray(prevVao);
        GL20.glUseProgram(prevProg);
    }

    public int blurredTexture() {
        return hasValidBlur ? texA : 0;
    }

    public void dispose() {
        if (fboA != 0) { GL30.glDeleteFramebuffers(fboA); fboA = 0; }
        if (texA != 0) { GL11.glDeleteTextures(texA); texA = 0; }
        if (fboB != 0) { GL30.glDeleteFramebuffers(fboB); fboB = 0; }
        if (texB != 0) { GL11.glDeleteTextures(texB); texB = 0; }
        hasValidBlur = false;
    }
}
