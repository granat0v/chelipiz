package aquamarine.aquamarine2.util;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

/**
 * Saves and restores the raw GL state around our renders so Minecraft's
 * GlStateManager cache never desynchronises from the real pipeline.
 *
 * <p>All query buffers MUST be direct (BufferUtils) — LWJGL cannot take
 * heap buffers for glGet* pointers and the driver then reads/writes a bad
 * address (native AV in the GL driver).</p>
 */
public final class GLState {
    private boolean depth, cull, blend, scissor;
    private int program, activeTex, tex0, texActive, vao, arrayBuf;
    private int vpX, vpY, vpW, vpH;
    private int srcRGB, dstRGB, srcAlpha, dstAlpha;
    private int drawFbo, readFbo;
    private boolean cmR, cmG, cmB, cmA;
    private boolean saved;

    public void save() {
        depth = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        cull = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        blend = GL11.glIsEnabled(GL11.GL_BLEND);
        scissor = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
        program = GL11.glGetInteger(GL20.GL_CURRENT_PROGRAM);
        drawFbo = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
        readFbo = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
        ByteBuffer cmb = BufferUtils.createByteBuffer(4);
        GL11.glGetBooleanv(GL11.GL_COLOR_WRITEMASK, cmb);
        cmR = cmb.get(0) != 0; cmG = cmb.get(1) != 0;
        cmB = cmb.get(2) != 0; cmA = cmb.get(3) != 0;
        vao = GL11.glGetInteger(GL30.GL_VERTEX_ARRAY_BINDING);
        arrayBuf = GL11.glGetInteger(GL15.GL_ARRAY_BUFFER_BINDING);

        activeTex = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        tex0 = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
        GL13.glActiveTexture(activeTex);
        texActive = (activeTex == GL13.GL_TEXTURE0)
                ? tex0 : GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);

        IntBuffer b = BufferUtils.createIntBuffer(16);
        GL11.glGetIntegerv(GL11.GL_VIEWPORT, b);
        vpX = b.get(0); vpY = b.get(1); vpW = b.get(2); vpH = b.get(3);
        b.clear();
        GL11.glGetIntegerv(GL14.GL_BLEND_SRC_RGB, b);
        srcRGB = b.get(0); b.clear();
        GL11.glGetIntegerv(GL14.GL_BLEND_DST_RGB, b);
        dstRGB = b.get(0); b.clear();
        GL11.glGetIntegerv(GL14.GL_BLEND_SRC_ALPHA, b);
        srcAlpha = b.get(0); b.clear();
        GL11.glGetIntegerv(GL14.GL_BLEND_DST_ALPHA, b);
        dstAlpha = b.get(0);
        saved = true;
    }

    public void restore() {
        if (!saved) return;
        saved = false;

        set(GL11.GL_DEPTH_TEST, depth);
        set(GL11.GL_CULL_FACE, cull);
        set(GL11.GL_BLEND, blend);
        set(GL11.GL_SCISSOR_TEST, scissor);

        GL20.glUseProgram(program);

        // texture bindings: we only ever touch unit 0
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex0);
        if (activeTex != GL13.GL_TEXTURE0) {
            GL13.glActiveTexture(activeTex);
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, texActive);
        }

        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, arrayBuf);
        GL30.glBindVertexArray(vao);
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, readFbo);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, drawFbo);
        GL11.glViewport(vpX, vpY, vpW, vpH);
        GL11.glColorMask(cmR, cmG, cmB, cmA);
        GL14.glBlendFuncSeparate(srcRGB, dstRGB, srcAlpha, dstAlpha);
    }

    private static void set(int cap, boolean on) {
        if (on) GL11.glEnable(cap);
        else GL11.glDisable(cap);
    }
}
