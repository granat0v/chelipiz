package aquamarine.aquamarine2.util;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL20;

import java.nio.IntBuffer;

/**
 * Saves and restores the raw GL state around our renders so Minecraft's
 * GlStateManager cache never desynchronises from the real pipeline.
 */
public final class GLState {
    private boolean depth, cull, blend, scissor;
    private int program, texture2d;
    private int vpX, vpY, vpW, vpH;
    private int srcAlpha, dstAlpha;

    public void save() {
        depth = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        cull = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        blend = GL11.glIsEnabled(GL11.GL_BLEND);
        scissor = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
        program = GL11.glGetInteger(GL20.GL_CURRENT_PROGRAM);
        texture2d = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
        IntBuffer vp = IntBuffer.allocate(4);
        GL11.glGetIntegerv(GL11.GL_VIEWPORT, vp);
        vpX = vp.get(0); vpY = vp.get(1); vpW = vp.get(2); vpH = vp.get(3);
        java.nio.IntBuffer one = java.nio.IntBuffer.allocate(1);
        GL11.glGetIntegerv(GL14.GL_BLEND_SRC_ALPHA, one);
        srcAlpha = one.get(0);
        one.clear();
        GL11.glGetIntegerv(GL14.GL_BLEND_DST_ALPHA, one);
        dstAlpha = one.get(0);
    }

    public void restore() {
        set(GL11.GL_DEPTH_TEST, depth);
        set(GL11.GL_CULL_FACE, cull);
        set(GL11.GL_BLEND, blend);
        set(GL11.GL_SCISSOR_TEST, scissor);
        GL20.glUseProgram(program);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, texture2d);
        GL11.glViewport(vpX, vpY, vpW, vpH);
        GL11.glBlendFunc(srcAlpha, dstAlpha);
    }

    private static void set(int cap, boolean on) {
        if (on) GL11.glEnable(cap);
        else GL11.glDisable(cap);
    }
}
