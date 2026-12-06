package aquamarine.aquamarine2.client.render;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL30;

/**
 * Kawase dual-blur over Minecraft's main framebuffer.
 * Call {@link #capture()} once per frame before drawing GUI/HUD,
 * then {@link #render(float, float, float, float, float, float)} per panel.
 */
public final class Blur {
    private Blur() {
    }

    private static int fboHalf;
    private static int texHalf;
    private static int fboQuarter;
    private static int texQuarter;
    private static int curW = -1;
    private static int curH = -1;
    private static boolean available;
    private static boolean tried;

    public static boolean available() {
        return available;
    }

    private static void ensure(int fbW, int fbH) {
        if (tried && curW == fbW && curH == fbH) return;
        tried = true;
        curW = fbW;
        curH = fbH;
        delete();
        int hw = Math.max(1, fbW / 2), hh = Math.max(1, fbH / 2);
        int qw = Math.max(1, fbW / 4), qh = Math.max(1, fbH / 4);
        int[] half = createFbo(hw, hh);
        int[] quarter = createFbo(qw, qh);
        if (half == null || quarter == null) {
            available = false;
            return;
        }
        fboHalf = half[0]; texHalf = half[1];
        fboQuarter = quarter[0]; texQuarter = quarter[1];
        available = true;
    }

    private static int[] createFbo(int w, int h) {
        int tex = GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex);
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, w, h, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, (java.nio.ByteBuffer) null);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
        int fbo = GL30.glGenFramebuffers();
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
        GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, tex, 0);
        int status = GL30.glCheckFramebufferStatus(GL30.GL_FRAMEBUFFER);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, Render2D.targetFbo());
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
        if (status != GL30.GL_FRAMEBUFFER_COMPLETE) {
            GL11.glDeleteTextures(tex);
            GL30.glDeleteFramebuffers(fbo);
            return null;
        }
        return new int[]{fbo, tex};
    }

    private static void delete() {
        if (texHalf > 0) GL11.glDeleteTextures(texHalf);
        if (texQuarter > 0) GL11.glDeleteTextures(texQuarter);
        if (fboHalf > 0) GL30.glDeleteFramebuffers(fboHalf);
        if (fboQuarter > 0) GL30.glDeleteFramebuffers(fboQuarter);
        fboHalf = texHalf = fboQuarter = texQuarter = 0;
        available = false;
    }

    /** Copies the backbuffer into the blur chain. Call once per frame, before GUI draws. */
    public static void capture(float strength) {
        int fbW = Render2D.fbW(), fbH = Render2D.fbH();
        ensure(fbW, fbH);
        if (!available) return;
        int hw = Math.max(1, fbW / 2), hh = Math.max(1, fbH / 2);
        int qw = Math.max(1, fbW / 4), qh = Math.max(1, fbH / 4);

        // backbuffer -> half (linear downsample via blit)
        int target = Render2D.targetFbo();
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, target);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, fboHalf);
        GL30.glBlitFramebuffer(0, 0, fbW, fbH, 0, 0, hw, hh, GL11.GL_COLOR_BUFFER_BIT, GL11.GL_LINEAR);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, target);

        float s = Math.max(0.25f, strength);
        pass(texHalf, fboQuarter, hw, hh, qw, qh, s);
        pass(texQuarter, fboHalf, qw, qh, hw, hh, s);
        pass(texHalf, fboQuarter, hw, hh, qw, qh, s);
        pass(texQuarter, fboHalf, qw, qh, hw, hh, s);
    }

    private static void pass(int srcTex, int dstFbo, int srcW, int srcH, int dstW, int dstH, float strength) {
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, dstFbo);
        GL11.glViewport(0, 0, dstW, dstH);
        ShaderProgram prog = Render2D.blurProgram();
        prog.bind();
        prog.uniform2f("uScreen", Render2D.screenW(), Render2D.screenH());
        prog.uniform1i("uTex", 0);
        prog.uniform2f("uOffset", strength / srcW, strength / srcH);
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, srcTex);
        Render2D.quadNdc(-1f, -1f, 1f, 1f, 0f, 0f, 1f, 1f, 0xFFFFFFFF, prog);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, Render2D.targetFbo());
        GL11.glViewport(0, 0, Render2D.fbW(), Render2D.fbH());
    }

    /** Draws the blurred backdrop clipped to a rounded rect (GUI coords). */
    public static void render(float x, float y, float w, float h, float radius, float alpha) {
        if (!available || w <= 0 || h <= 0) return;
        ShaderProgram prog = Render2D.compositeProgram();
        prog.bind();
        prog.uniform2f("uScreen", Render2D.screenW(), Render2D.screenH());
        prog.uniform1i("uTex", 0);
        prog.uniform4f("uRect", x, y, w, h);
        prog.uniform1f("uRadius", Math.min(radius, Math.min(w, h) * 0.5f));
        prog.uniform1f("uAlpha", alpha);
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, texHalf);
        float sw = Render2D.screenW(), sh = Render2D.screenH();
        float u0 = x / sw, u1 = (x + w) / sw;
        float v0 = 1f - (y + h) / sh, v1 = 1f - y / sh;
        Render2D.quadNdc(
                (x / sw) * 2f - 1f, 1f - ((y + h) / sh) * 2f,
                ((x + w) / sw) * 2f - 1f, 1f - (y / sh) * 2f,
                u0, v0, u1, v1, 0xFFFFFFFF, prog);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
    }
}
