package aquamarine.aquamarine2.render;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

import java.nio.FloatBuffer;

/**
 * Dual-Kawase blur of the framebuffer captured behind the HUD/GUI.
 * The captured image is downsampled through a chain of small FBOs and
 * upsampled back; the result can be drawn as a textured rect.
 */
public final class Blur {
    private static final int LEVELS = 5;

    private ShaderProgram down, up;
    private int quadVao, quadVbo;

    private int captureTex = -1, captureFbo = -1;
    private final int[] downTex = new int[LEVELS];
    private final int[] downFbo = new int[LEVELS];
    private final int[] upTex = new int[LEVELS];
    private final int[] upFbo = new int[LEVELS];
    private int capW, capH;
    private int finalTex = -1;
    private boolean ready;

    public void init() {
        if (ready) return;
        down = new ShaderProgram("blur_down");
        up = new ShaderProgram("blur_up");

        quadVao = GL30.glGenVertexArrays();
        quadVbo = GL15.glGenBuffers();
        GL30.glBindVertexArray(quadVao);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, quadVbo);
        FloatBuffer buf = org.lwjgl.BufferUtils.createFloatBuffer(16);
        buf.put(-1f).put(-1f).put(1f).put(-1f).put(-1f).put(1f).put(1f).put(1f).flip();
        GL15.glBufferData(GL15.GL_ARRAY_BUFFER, buf, GL15.GL_STATIC_DRAW);
        GL20.glEnableVertexAttribArray(0);
        GL20.glVertexAttribPointer(0, 2, GL11.GL_FLOAT, false, 8, 0L);
        GL30.glBindVertexArray(0);
        ready = true;
    }

    private void ensureTargets(int w, int h) {
        if (captureTex > 0 && capW == w && capH == h) return;
        capW = w; capH = h;
        deleteTargets();

        captureTex = GL11.glGenTextures();
        captureFbo = GL30.glGenFramebuffers();
        allocTex(captureTex, w, h);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, captureFbo);
        GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, captureTex, 0);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);

        int dw = w, dh = h;
        for (int i = 0; i < LEVELS; i++) {
            dw = Math.max(1, dw / 2);
            dh = Math.max(1, dh / 2);
            downTex[i] = GL11.glGenTextures();
            downFbo[i] = GL30.glGenFramebuffers();
            allocTex(downTex[i], dw, dh);
            bindColor(downFbo[i], downTex[i]);
            upTex[i] = GL11.glGenTextures();
            upFbo[i] = GL30.glGenFramebuffers();
            allocTex(upTex[i], dw, dh);
            bindColor(upFbo[i], upTex[i]);
        }
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
    }

    private static void allocTex(int tex, int w, int h) {
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex);
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, w, h, 0,
                GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, (java.nio.ByteBuffer) null);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_REPEAT);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_REPEAT);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
    }

    private static void bindColor(int fbo, int tex) {
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
        GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, tex, 0);
    }

    private void deleteTargets() {
        if (captureTex > 0) { GL11.glDeleteTextures(captureTex); GL30.glDeleteFramebuffers(captureFbo); }
        for (int i = 0; i < LEVELS; i++) {
            if (downTex[i] > 0) { GL11.glDeleteTextures(downTex[i]); GL30.glDeleteFramebuffers(downFbo[i]); downTex[i] = 0; }
            if (upTex[i] > 0) { GL11.glDeleteTextures(upTex[i]); GL30.glDeleteFramebuffers(upFbo[i]); upTex[i] = 0; }
        }
        captureTex = -1;
    }

    /**
     * Copy the currently bound read framebuffer into the capture texture and
     * run the blur chain. Call after the world/HUD batch has been flushed.
     */
    public void captureAndBlur(int fbW, int fbH) {
        init();
        int prevDraw = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
        int prevRead = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
        ensureTargets(fbW, fbH);
        // ensureTargets left FB0 bound — restore MC's target before the copy/draws
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, prevRead);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, prevDraw);

        // 1) capture current read framebuffer
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, captureTex);
        GL11.glCopyTexSubImage2D(GL11.GL_TEXTURE_2D, 0, 0, 0, 0, 0, fbW, fbH);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);

        int srcTex = captureTex;
        int srcW = fbW, srcH = fbH;

        // 2) down chain
        GL11.glDisable(GL11.GL_BLEND);
        for (int i = 0; i < LEVELS; i++) {
            int dw = downTex[i];
            GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, downFbo[i]);
            GL11.glViewport(0, 0, Math.max(1, srcW / 2), Math.max(1, srcH / 2));
            down.use();
            down.setInt("uTex", 0);
            down.setVec2("uTexel", 1f / srcW, 1f / srcH);
            drawQuad(srcTex);
            srcTex = dw;
            srcW = Math.max(1, srcW / 2);
            srcH = Math.max(1, srcH / 2);
        }

        // 3) up chain
        for (int i = LEVELS - 1; i >= 0; i--) {
            int dst = (i == 0) ? upTex[0] : upTex[i];
            int fbo = (i == 0) ? upFbo[0] : upFbo[i];
            int sw = srcW, sh = srcH;
            GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
            // level i texture is cap >> (i + 1) — viewport must match the attachment
            int dw = Math.max(1, capW >> (i + 1));
            int dh = Math.max(1, capH >> (i + 1));
            GL11.glViewport(0, 0, dw, dh);
            up.use();
            up.setInt("uTex", 0);
            up.setVec2("uTexel", 1f / Math.max(1, sw), 1f / Math.max(1, sh));
            drawQuad(srcTex);
            srcTex = dst;
            srcW = dw;
            srcH = dh;
        }
        finalTex = upTex[0];
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, prevRead);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, prevDraw);
        GL11.glEnable(GL11.GL_BLEND);
    }

    private void drawQuad(int tex) {
        org.lwjgl.opengl.GL13.glActiveTexture(org.lwjgl.opengl.GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex);
        GL30.glBindVertexArray(quadVao);
        GL11.glDrawArrays(GL11.GL_TRIANGLE_STRIP, 0, 4);
        GL30.glBindVertexArray(0);
    }

    /** Texture of the last blurred result (0 if none yet). */
    public int result() { return finalTex; }

    /** Draw the blurred backdrop over a screen region (v flipped for GL capture). */
    public void draw(ShapeBatch batch, float x, float y, float w, float h, int argb) {
        if (finalTex <= 0) return;
        batch.texture(finalTex);
        batch.texturedRect(x, y, w, h, 0f, 1f, 1f, 0f, argb);
    }

    /** Source rect inside the full capture for a window region (keeps content aligned). */
    public void drawRegion(ShapeBatch batch, float dx, float dy, float dw, float dh,
                           float sx, float sy, float sw, float sh, int argb) {
        if (finalTex <= 0 || capW == 0 || capH == 0) return;
        float u0 = sx / capW, v0 = 1f - sy / capH;
        float u1 = (sx + sw) / capW, v1 = 1f - (sy + sh) / capH;
        batch.texture(finalTex);
        batch.texturedRect(dx, dy, dw, dh, u0, v0, u1, v1, argb);
    }

    public void onResize() {
        deleteTargets();
        finalTex = -1;
    }
}
