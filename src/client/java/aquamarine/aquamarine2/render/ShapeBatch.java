package aquamarine.aquamarine2.render;

import aquamarine.aquamarine2.util.ColorUtil;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/**
 * Batched immediate-mode renderer for the whole client UI.
 *
 * <p>All geometry is emitted as rotated quads with per-vertex metadata; the
 * single shape shader resolves rounded-rect SDFs, borders with a travelling
 * neon wave, soft shadows, and textured quads (font atlases / logo).</p>
 */
public final class ShapeBatch {
    // type
    public static final int T_FILL = 0;
    public static final int T_STROKE = 1;
    public static final int T_SHADOW = 2;
    public static final int T_TEXTURE = 3;

    private static final int FLOATS_PER_VERT = 2 + 4 + 4 + 4 + 4 + 4; // pos,color,data,meta,color2,uv
    private static final int VERTS_PER_QUAD = 4;
    private static final int INDS_PER_QUAD = 6;

    private ShaderProgram shader;
    private int vao, vbo, ebo;
    private FloatBuffer verts;
    private IntBuffer inds;
    private int quadCount;
    private int capacityQuads = 1024;

    private int fbW, fbH;
    private int currentTex = -1;
    private int defaultTex;
    private boolean inFrame;
    private final int[] scissorStack = new int[64];
    private int scissorDepth;

    private final float[] tmp = new float[8];
    private static boolean flushLogged;

    public void init() {
        shader = new ShaderProgram("shape");
        defaultTex = whiteTexture();

        vao = GL30.glGenVertexArrays();
        vbo = GL15.glGenBuffers();
        ebo = GL15.glGenBuffers();

        GL30.glBindVertexArray(vao);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vbo);
        allocate(capacityQuads);
        GL15.glBufferData(GL15.GL_ARRAY_BUFFER, (long) capacityQuads * VERTS_PER_QUAD * FLOATS_PER_VERT * 4,
                GL15.GL_DYNAMIC_DRAW);

        GL15.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, ebo);
        IntBuffer idx = org.lwjgl.BufferUtils.createIntBuffer(capacityQuads * INDS_PER_QUAD);
        for (int q = 0; q < capacityQuads; q++) {
            int b = q * 4;
            idx.put(b).put(b + 1).put(b + 2).put(b).put(b + 2).put(b + 3);
        }
        idx.flip();
        GL15.glBufferData(GL15.GL_ELEMENT_ARRAY_BUFFER, idx, GL15.GL_DYNAMIC_DRAW);

        int stride = FLOATS_PER_VERT * 4;
        int[] sizes = {2, 4, 4, 4, 4, 4};
        int offset = 0;
        for (int i = 0; i < sizes.length; i++) {
            GL20.glEnableVertexAttribArray(i);
            GL20.glVertexAttribPointer(i, sizes[i], GL11.GL_FLOAT, false, stride, (long) offset);
            offset += sizes[i] * 4;
        }
        GL30.glBindVertexArray(0);

        inFrame = false;
        quadCount = 0;
        currentTex = -1;
    }

    private void allocate(int quads) {
        verts = org.lwjgl.BufferUtils.createFloatBuffer(quads * VERTS_PER_QUAD * FLOATS_PER_VERT);
        capacityQuads = quads;
    }

    private static int whiteTexture() {
        int tex = GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex);
        ByteBuffer1x1();
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
        return tex;
    }

    private static void ByteBuffer1x1() {
        java.nio.ByteBuffer b = org.lwjgl.BufferUtils.createByteBuffer(4);
        b.put((byte) 0xFF).put((byte) 0xFF).put((byte) 0xFF).put((byte) 0xFF).flip();
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, 1, 1, 0,
                GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, b);
    }

    // ------------------------------------------------------------------ frame
    public void begin(int width, int height) {
        if (shader == null) init();
        fbW = width;
        fbH = height;
        inFrame = true;
        quadCount = 0;
        if (verts != null) verts.clear();
        currentTex = -1;
        scissorDepth = 0;
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDisable(GL11.GL_CULL_FACE);
        GL11.glDisable(GL11.GL_SCISSOR_TEST);
        GL11.glColorMask(true, true, true, true);
    }

    public int width() { return fbW; }
    public int height() { return fbH; }

    public void end() {
        flush();
        inFrame = false;
        while (scissorDepth > 0) popScissor();
    }

    /** Bind a texture for subsequent textured rects (flushes on change). */
    public void texture(int tex) {
        if (tex != currentTex) {
            flush();
            currentTex = tex;
        }
    }

    public void flush() {
        if (quadCount == 0) return;
        int drawn = quadCount;

        shader.use();
        shader.setVec2("uViewport", fbW, fbH);
        org.lwjgl.opengl.GL13.glActiveTexture(org.lwjgl.opengl.GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, currentTex >= 0 ? currentTex : defaultTex);
        shader.setInt("uTex", 0);

        GL30.glBindVertexArray(vao);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vbo);
        verts.flip();
        GL15.glBufferSubData(GL15.GL_ARRAY_BUFFER, 0, verts);
        GL11.glDrawElements(GL11.GL_TRIANGLES, quadCount * INDS_PER_QUAD, GL11.GL_UNSIGNED_INT, 0L);
        GL30.glBindVertexArray(0);
        if (!flushLogged) {
            flushLogged = true;
            int fbo = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
            int err = GL11.glGetError();
            System.out.println("[aquamarine2] flush#1 quads=" + drawn
                    + " drawFbo=" + fbo + " glErr=0x" + Integer.toHexString(err));
        }

        verts.clear();
        quadCount = 0;
    }

    private void grow() {
        flush();
        // re-upload index buffer for the larger capacity (bind OUR vao first so
        // the element-buffer binding stays attached to it, not the default vao)
        GL30.glBindVertexArray(vao);
        GL15.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, ebo);
        IntBuffer idx = org.lwjgl.BufferUtils.createIntBuffer(capacityQuads * 2 * INDS_PER_QUAD);
        for (int q = 0; q < capacityQuads * 2; q++) {
            int b = q * 4;
            idx.put(b).put(b + 1).put(b + 2).put(b).put(b + 2).put(b + 3);
        }
        idx.flip();
        GL15.glBufferData(GL15.GL_ELEMENT_ARRAY_BUFFER, idx, GL15.GL_DYNAMIC_DRAW);
        allocate(capacityQuads * 2);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vbo);
        GL15.glBufferData(GL15.GL_ARRAY_BUFFER, (long) capacityQuads * VERTS_PER_QUAD * FLOATS_PER_VERT * 4,
                GL15.GL_DYNAMIC_DRAW);
        GL30.glBindVertexArray(0);
    }

    // ---------------------------------------------------------------- shapes
    private void pushQuad(float x, float y, float w, float h, float rot,
                          float r, int type,
                          int c1, int c2,
                          float strokeW, float waveAmp, float wavePhase,
                          float u0, float v0, float u1, float v1) {
        if (quadCount >= capacityQuads) grow();

        float cx = x + w * 0.5f, cy = y + h * 0.5f;
        float cos = 1f, sin = 0f;
        if (rot != 0f) {
            cos = (float) Math.cos(rot);
            sin = (float) Math.sin(rot);
        }
        float[] xs = {x, x + w, x + w, x};
        float[] ys = {y, y, y + h, y + h};
        // uv per corner: (u0,v0) (u1,v0) (u1,v1) (u0,v1)
        float[] us = {u0, u1, u1, u0};
        float[] vs = {v0, v0, v1, v1};

        for (int i = 0; i < 4; i++) {
            float dx = xs[i] - cx, dy = ys[i] - cy;
            float px = cx + dx * cos - dy * sin;
            float py = cy + dx * sin + dy * cos;
            putVert(px, py, c1, w, h, r, type, strokeW, waveAmp, wavePhase, rot, c2, cx, cy, us[i], vs[i]);
        }
        quadCount++;
    }

    private void putVert(float x, float y, int c1,
                         float w, float h, float r, int type,
                         float strokeW, float waveAmp, float wavePhase, float rot, int c2,
                         float centerX, float centerY, float u, float v) {
        verts.put(x).put(y);
        verts.put(ColorUtil.r(c1)).put(ColorUtil.g(c1)).put(ColorUtil.b(c1)).put(ColorUtil.a(c1));
        verts.put(w).put(h).put(r).put(type);
        verts.put(strokeW).put(waveAmp).put(wavePhase).put(rot);
        verts.put(ColorUtil.r(c2)).put(ColorUtil.g(c2)).put(ColorUtil.b(c2)).put(ColorUtil.a(c2));
        // uv + shape centre in px — the SDF evaluates around vCenter (aUv.zw)
        verts.put(u).put(v).put(centerX).put(centerY);
    }

    /** Solid / gradient rounded rect. */
    public void rect(float x, float y, float w, float h, float r, int color) {
        texture(defaultTex);
        pushQuad(x, y, w, h, 0f, r, T_FILL, color, color, 0, 0, 0, 0, 0, 1, 1);
    }

    public void rectGrad(float x, float y, float w, float h, float r, int top, int bottom) {
        texture(defaultTex);
        pushQuad(x, y, w, h, 0f, r, T_FILL, top, bottom, 0, 0, 0, 0, 0, 1, 1);
    }

    public void rectRot(float x, float y, float w, float h, float rot, float r, int color) {
        texture(defaultTex);
        pushQuad(x, y, w, h, rot, r, T_FILL, color, color, 0, 0, 0, 0, 0, 1, 1);
    }

    /** Border stroke (optionally animated neon wave). */
    public void stroke(float x, float y, float w, float h, float r, float strokeW, int color,
                       float waveAmp, float wavePhase) {
        texture(defaultTex);
        pushQuad(x - strokeW, y - strokeW, w + strokeW * 2, h + strokeW * 2, 0f, r + strokeW,
                T_STROKE, 0, color, strokeW, waveAmp, wavePhase, 0, 0, 1, 1);
    }

    /** Soft outer shadow around the rect. */
    public void shadow(float x, float y, float w, float h, float r, float spread, int color) {
        texture(defaultTex);
        pushQuad(x - spread, y - spread, w + spread * 2, h + spread * 2, 0f, r + spread,
                T_SHADOW, color, color, spread, 0, 0, 0, 0, 1, 1);
    }

    /** Textured rect in UV space of the currently bound texture. */
    public void texturedRect(float x, float y, float w, float h,
                             float u0, float v0, float u1, float v1, int color) {
        pushQuad(x, y, w, h, 0f, 0f, T_TEXTURE, color, color, 0, 0, 0, u0, v0, u1, v1);
    }

    // --------------------------------------------------------------- scissor
    public void pushScissor(float x, float y, float w, float h) {
        flush();
        if (scissorDepth == 0) GL11.glEnable(GL11.GL_SCISSOR_TEST);
        // save previous
        int prevX = scissorDepth > 0 ? scissorStack[(scissorDepth - 1) * 4] : 0;
        int prevY = scissorDepth > 0 ? scissorStack[(scissorDepth - 1) * 4 + 1] : 0;
        int prevW = scissorDepth > 0 ? scissorStack[(scissorDepth - 1) * 4 + 2] : fbW;
        int prevH = scissorDepth > 0 ? scissorStack[(scissorDepth - 1) * 4 + 3] : fbH;

        int sx = Math.max(0, Math.round(x));
        int sy = Math.max(0, Math.round(fbH - (y + h)));
        int sw = Math.max(0, Math.round(w));
        int sh = Math.max(0, Math.round(h));
        // intersect with previous
        int ix = Math.max(sx, prevX), iy = Math.max(sy, prevY);
        int ix2 = Math.min(sx + sw, prevX + prevW), iy2 = Math.min(sy + sh, prevY + prevH);
        sx = ix; sy = iy; sw = Math.max(0, ix2 - ix); sh = Math.max(0, iy2 - iy);

        int i = scissorDepth * 4;
        scissorStack[i] = sx; scissorStack[i + 1] = sy;
        scissorStack[i + 2] = sw; scissorStack[i + 3] = sh;
        scissorDepth++;
        GL11.glScissor(sx, sy, sw, sh);
    }

    public void popScissor() {
        if (scissorDepth == 0) return;
        flush();
        scissorDepth--;
        if (scissorDepth == 0) {
            GL11.glDisable(GL11.GL_SCISSOR_TEST);
        } else {
            int i = scissorDepth * 4;
            GL11.glScissor(scissorStack[i], scissorStack[i + 1], scissorStack[i + 2], scissorStack[i + 3]);
        }
    }
}
