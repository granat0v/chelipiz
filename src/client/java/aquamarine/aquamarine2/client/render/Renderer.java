package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Time;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.*;
import org.lwjgl.stb.STBImage;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayDeque;
import java.util.Deque;

public final class Renderer {
    private static int vao;
    private static int vbo;
    private static FloatBuffer buf;
    private static final int MAX_VERTS = 16384;
    private static final int STRIDE_FLOATS = 8; // x, y, u, v, r, g, b, a
    private static int vertCount = 0;

    private static Matrix4f proj = new Matrix4f();
    private static Matrix4f model = new Matrix4f();
    private static final Deque<Matrix4f> modelStack = new ArrayDeque<>();
    private static final Deque<int[]> scissorStack = new ArrayDeque<>();

    // Saved OpenGL state so Blaze3D / GpuDevice is never disturbed
    private static int prevProgram;
    private static int prevVao;
    private static int prevVbo;
    private static int prevActiveTex;
    private static int prevTex2D;
    private static int prevDrawFbo;
    private static int prevReadFbo;
    private static final int[] prevViewport = new int[4];
    private static boolean prevBlend;
    private static boolean prevDepth;
    private static boolean prevCull;
    private static boolean prevScissor;
    private static boolean inFrame = false;

    private static int logoTexId = -1;

    private static void ensureBuffers() {
        if (vao != 0) return;
        vao = GL30.glGenVertexArrays();
        vbo = GL15.glGenBuffers();
        buf = BufferUtils.createFloatBuffer(MAX_VERTS * STRIDE_FLOATS);

        GL30.glBindVertexArray(vao);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vbo);
        GL15.glBufferData(GL15.GL_ARRAY_BUFFER, (long) MAX_VERTS * STRIDE_FLOATS * 4L, GL15.GL_STREAM_DRAW);

        int stride = STRIDE_FLOATS * 4;
        GL20.glEnableVertexAttribArray(0);
        GL20.glVertexAttribPointer(0, 2, GL11.GL_FLOAT, false, stride, 0L);
        GL20.glEnableVertexAttribArray(1);
        GL20.glVertexAttribPointer(1, 2, GL11.GL_FLOAT, false, stride, 8L);
        GL20.glEnableVertexAttribArray(2);
        GL20.glVertexAttribPointer(2, 4, GL11.GL_FLOAT, false, stride, 16L);

        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
        GL30.glBindVertexArray(0);
    }

    public static void beginFrame() {
        ensureBuffers();
        Shaders.init();

        prevProgram = GL11.glGetInteger(GL20.GL_CURRENT_PROGRAM);
        prevVao = GL11.glGetInteger(GL30.GL_VERTEX_ARRAY_BINDING);
        prevVbo = GL11.glGetInteger(GL15.GL_ARRAY_BUFFER_BINDING);
        prevActiveTex = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        prevTex2D = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
        prevDrawFbo = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
        prevReadFbo = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);

        IntBuffer vp = BufferUtils.createIntBuffer(16);
        GL11.glGetIntegerv(GL11.GL_VIEWPORT, vp);
        for (int i = 0; i < 4; i++) prevViewport[i] = vp.get(i);

        prevBlend = GL11.glIsEnabled(GL11.GL_BLEND);
        prevDepth = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        prevCull = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        prevScissor = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);

        MinecraftClient mc = MinecraftClient.getInstance();
        int fbW = Math.max(1, mc.getWindow().getFramebufferWidth());
        int fbH = Math.max(1, mc.getWindow().getFramebufferHeight());
        float sw = Math.max(1f, mc.getWindow().getScaledWidth());
        float sh = Math.max(1f, mc.getWindow().getScaledHeight());

        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
        GL11.glViewport(0, 0, fbW, fbH);

        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDisable(GL11.GL_CULL_FACE);
        GL11.glDisable(GL11.GL_SCISSOR_TEST);
        GL11.glEnable(GL11.GL_BLEND);
        GL14.glBlendFuncSeparate(
                GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA,
                GL11.GL_ONE, GL11.GL_ONE_MINUS_SRC_ALPHA
        );

        proj.identity().ortho(0f, sw, sh, 0f, -1000f, 1000f);
        model.identity();
        modelStack.clear();
        scissorStack.clear();
        vertCount = 0;
        buf.clear();
        inFrame = true;
    }

    public static void endFrame() {
        if (!inFrame) return;
        if (vertCount > 0) {
            vertCount = 0;
            buf.clear();
        }
        scissorStack.clear();
        modelStack.clear();

        if (prevScissor) GL11.glEnable(GL11.GL_SCISSOR_TEST); else GL11.glDisable(GL11.GL_SCISSOR_TEST);
        if (prevBlend) GL11.glEnable(GL11.GL_BLEND); else GL11.glDisable(GL11.GL_BLEND);
        if (prevDepth) GL11.glEnable(GL11.GL_DEPTH_TEST); else GL11.glDisable(GL11.GL_DEPTH_TEST);
        if (prevCull) GL11.glEnable(GL11.GL_CULL_FACE); else GL11.glDisable(GL11.GL_CULL_FACE);

        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, prevDrawFbo);
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, prevReadFbo);
        GL11.glViewport(prevViewport[0], prevViewport[1], prevViewport[2], prevViewport[3]);

        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, prevTex2D);
        GL13.glActiveTexture(prevActiveTex);

        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, prevVbo);
        GL30.glBindVertexArray(prevVao);
        GL20.glUseProgram(prevProgram);
        inFrame = false;
    }

    public static void pushTransform(float cx, float cy, float scale) {
        modelStack.push(new Matrix4f(model));
        model.translate(cx, cy, 0f).scale(scale, scale, 1f).translate(-cx, -cy, 0f);
    }

    public static void popTransform() {
        if (!modelStack.isEmpty()) {
            model.set(modelStack.pop());
        } else {
            model.identity();
        }
    }

    public static Matrix4f proj() { return proj; }
    public static Matrix4f model() { return model; }

    public static void put(float x, float y, float u, float v, int argb) {
        if (vertCount + 1 >= MAX_VERTS) return;
        buf.put(x).put(y).put(u).put(v)
           .put(Color.rf(argb)).put(Color.gf(argb)).put(Color.bf(argb)).put(Color.af(argb));
        vertCount++;
    }

    public static void quad(float x, float y, float w, float h, int cTL, int cTR, int cBR, int cBL) {
        quadUV(x, y, w, h, 0f, 0f, 1f, 1f, cTL, cTR, cBR, cBL);
    }

    public static void quadUV(float x, float y, float w, float h,
                              float u0, float v0, float u1, float v1,
                              int cTL, int cTR, int cBR, int cBL) {
        if (vertCount + 6 >= MAX_VERTS) flush(Shaders.solid());
        put(x, y, u0, v0, cTL);
        put(x + w, y, u1, v0, cTR);
        put(x + w, y + h, u1, v1, cBR);

        put(x, y, u0, v0, cTL);
        put(x + w, y + h, u1, v1, cBR);
        put(x, y + h, u0, v1, cBL);
    }

    public static void flush(Shader shader) {
        flush(shader, BlendMode.NORMAL);
    }

    public static enum BlendMode { NORMAL, ADDITIVE }

    public static void flush(Shader shader, BlendMode blend) {
        if (vertCount == 0) return;
        ensureBuffers();
        buf.flip();

        GL11.glEnable(GL11.GL_BLEND);
        if (blend == BlendMode.ADDITIVE) {
            GL14.glBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ZERO, GL11.GL_ONE);
        } else {
            GL14.glBlendFuncSeparate(
                    GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA,
                    GL11.GL_ONE, GL11.GL_ONE_MINUS_SRC_ALPHA
            );
        }

        shader.bind();
        shader.setMat4("uProj", proj);
        shader.setMat4("uModel", model);

        GL30.glBindVertexArray(vao);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vbo);
        GL15.glBufferSubData(GL15.GL_ARRAY_BUFFER, 0, buf);
        GL11.glDrawArrays(GL11.GL_TRIANGLES, 0, vertCount);

        buf.clear();
        vertCount = 0;

        if (blend == BlendMode.ADDITIVE) {
            GL14.glBlendFuncSeparate(
                    GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA,
                    GL11.GL_ONE, GL11.GL_ONE_MINUS_SRC_ALPHA
            );
        }
    }

    // ---- High-level GPU Shapes ----

    public static void roundRect(float x, float y, float w, float h, float radius, int fillColor) {
        roundRect(x, y, w, h, radius, radius, radius, radius, fillColor, 0f, 0);
    }

    public static void roundRectBorder(float x, float y, float w, float h, float radius,
                                       int fillColor, float borderW, int borderColor) {
        roundRect(x, y, w, h, radius, radius, radius, radius, fillColor, borderW, borderColor);
    }

    public static void topRoundRect(float x, float y, float w, float h, float radius, int fillColor) {
        // r.x = TR, r.y = BR, r.z = TL, r.w = BL
        roundRect(x, y, w, h, radius, 0f, radius, 0f, fillColor, 0f, 0);
    }

    public static void roundRect(float x, float y, float w, float h,
                                 float rTR, float rBR, float rTL, float rBL,
                                 int fill, float borderW, int borderColor) {
        if (w <= 0.1f || h <= 0.1f) return;
        float maxR = Math.min(w, h) * 0.5f;
        rTR = Math.min(rTR, maxR);
        rBR = Math.min(rBR, maxR);
        rTL = Math.min(rTL, maxR);
        rBL = Math.min(rBL, maxR);

        Shader s = Shaders.roundRect();
        s.bind();
        s.setVec2("uCenter", x + w * 0.5f, y + h * 0.5f);
        s.setVec2("uHalfSize", w * 0.5f, h * 0.5f);
        s.setVec4("uRadius", rTR, rBR, rTL, rBL);
        s.setFloat("uSoftness", 0.7f);
        s.setFloat("uBorderWidth", borderW);
        s.setColor("uBorderColor", borderColor);

        float pad = 1.5f + borderW;
        quad(x - pad, y - pad, w + pad * 2f, h + pad * 2f, fill, fill, fill, fill);
        flush(s, BlendMode.NORMAL);
    }

    /**
     * Fixed soft SDF box shadow using proper normal alpha blending and configurable spread, softness, offset, and tint.
     */
    public static void softShadow(float x, float y, float w, float h, float cornerRadius,
                                  float softness, float spread, float offsetX, float offsetY, int shadowColor) {
        if (Color.a(shadowColor) <= 1 || softness <= 0.2f || w <= 0f || h <= 0f) return;
        float sx = x + offsetX;
        float sy = y + offsetY;
        float pad = softness * 2.4f + Math.max(0f, spread) + 4f;

        Shader s = Shaders.shadow();
        s.bind();
        s.setVec2("uCenter", sx + w * 0.5f, sy + h * 0.5f);
        s.setVec2("uHalfSize", w * 0.5f, h * 0.5f);
        s.setFloat("uRadius", Math.min(cornerRadius, Math.min(w, h) * 0.5f));
        s.setFloat("uSoftness", softness);
        s.setFloat("uSpread", spread);
        s.setVec2("uCutCenter", x + w * 0.5f, y + h * 0.5f);
        s.setVec2("uCutHalf", w * 0.5f, h * 0.5f);
        s.setFloat("uCutRadius", Math.min(cornerRadius, Math.min(w, h) * 0.5f));

        quad(sx - pad, sy - pad, w + pad * 2f, h + pad * 2f,
             shadowColor, shadowColor, shadowColor, shadowColor);
        flush(s, BlendMode.NORMAL);
    }

    public static void themedShadow(float x, float y, float w, float h, float cornerRadius, float alphaScale) {
        ThemeManager tm = Aquamarine.get().themes();
        ThemeSettings ts = tm.settings();
        if (!ts.shadow || ts.shadowOpacity <= 0.01f || alphaScale <= 0.01f) return;

        int baseCol = ts.shadowAccentTint
                ? Color.lerp(0xFF020408, tm.accent(), 0.22f)
                : 0xFF020408;
        int col = Color.withAlpha(baseCol, Math.round(255f * ts.shadowOpacity * alphaScale));
        softShadow(x, y, w, h, cornerRadius, ts.shadowRadius, ts.shadowSpread,
                   ts.shadowOffsetX, ts.shadowOffsetY, col);
    }

    public static void glow(float x, float y, float w, float h, float radius, float glowRadius, int color) {
        if (glowRadius <= 0.2f || Color.a(color) <= 1) return;
        Shader s = Shaders.glow();
        s.bind();
        s.setVec2("uCenter", x + w * 0.5f, y + h * 0.5f);
        s.setVec2("uHalfSize", w * 0.5f, h * 0.5f);
        s.setFloat("uRadius", Math.min(radius, Math.min(w, h) * 0.5f));
        s.setFloat("uGlowRadius", glowRadius);

        float pad = glowRadius * 1.35f + 2f;
        quad(x - pad, y - pad, w + pad * 2f, h + pad * 2f, color, color, color, color);
        flush(s, BlendMode.ADDITIVE);
    }

    /**
     * Multi-layered harmonic neon wave filaments clipped to a rounded rect — ZERO background fill.
     */
    public static void neonWaves(float x, float y, float w, float h, float radius,
                                 int colorA, int colorB, float intensity, int waves, float speed) {
        if (intensity <= 0.005f || waves <= 0 || w <= 2f || h <= 2f) return;
        Shader s = Shaders.neon();
        s.bind();
        s.setFloat("uTime", Time.elapsed() * speed);
        s.setColor("uColorA", colorA);
        s.setColor("uColorB", colorB);
        s.setFloat("uIntensity", intensity);
        s.setInt("uWaves", waves);
        s.setVec2("uCenter", x + w * 0.5f, y + h * 0.5f);
        s.setVec2("uHalfSize", w * 0.5f, h * 0.5f);
        s.setFloat("uRadius", Math.min(radius, Math.min(w, h) * 0.5f));

        quad(x, y, w, h, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF);
        flush(s, BlendMode.ADDITIVE);
    }

    /**
     * Traveling neon wave outline along panel perimeter — ZERO interior fill.
     */
    public static void neonBorder(float x, float y, float w, float h, float radius,
                                  float thickness, int colorA, int colorB, float intensity, float speed) {
        if (intensity <= 0.005f || w <= 2f || h <= 2f) return;
        Shader s = Shaders.neonBorder();
        s.bind();
        s.setFloat("uTime", Time.elapsed() * speed);
        s.setVec2("uCenter", x + w * 0.5f, y + h * 0.5f);
        s.setVec2("uHalfSize", w * 0.5f, h * 0.5f);
        s.setFloat("uRadius", Math.min(radius, Math.min(w, h) * 0.5f));
        s.setFloat("uThickness", thickness);
        s.setFloat("uIntensity", intensity);
        s.setColor("uColorA", colorA);
        s.setColor("uColorB", colorB);

        float pad = 5f;
        quad(x - pad, y - pad, w + pad * 2f, h + pad * 2f, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF);
        flush(s, BlendMode.NORMAL);
    }

    /**
     * Draws rounded frosted-glass blur sampled from BlurManager's blurred scene texture.
     */
    public static void blurRoundRect(float x, float y, float w, float h, float radius, float opacity) {
        int tex = Aquamarine.get().blur().blurredTexture();
        if (tex <= 0 || opacity <= 0.01f || w <= 0.5f || h <= 0.5f) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        float sw = Math.max(1f, mc.getWindow().getScaledWidth());
        float sh = Math.max(1f, mc.getWindow().getScaledHeight());

        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex);

        Shader s = Shaders.blurRect();
        s.bind();
        s.setInt("uTex", 0);
        s.setVec2("uScreen", sw, sh);
        s.setVec2("uCenter", x + w * 0.5f, y + h * 0.5f);
        s.setVec2("uHalfSize", w * 0.5f, h * 0.5f);
        s.setFloat("uRadius", Math.min(radius, Math.min(w, h) * 0.5f));

        int col = Color.rgba(255, 255, 255, Math.round(255f * Math.min(1f, opacity)));
        float pad = 1.5f;
        quad(x - pad, y - pad, w + pad * 2f, h + pad * 2f, col, col, col, col);
        flush(s, BlendMode.NORMAL);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
    }

    /**
     * Unified signature panel/menu chrome:
     * 1) Fixed soft SDF drop shadow
     * 2) Optional frosted-glass scene blur
     * 3) Translucent body + slightly darker toned header + crisp hairline divider
     * 4) Shader neon wave filaments (zero fill) + traveling neon wave perimeter outline
     */
    public static void panelChrome(float x, float y, float w, float h, float radius,
                                   float headerH, float alpha, boolean frostedBlur, float neonScale) {
        if (alpha <= 0.005f || w <= 1f || h <= 1f) return;
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();

        themedShadow(x, y, w, h, radius, alpha);

        if (frostedBlur && ts.blur) {
            blurRoundRect(x, y, w, h, radius, 0.96f * alpha);
        }

        int bodyBg = Color.mulAlpha(tm.panelBg(), alpha);
        int borderCol = Color.mulAlpha(t.border, alpha);
        roundRectBorder(x, y, w, h, radius, bodyBg, 1f, borderCol);

        if (headerH > 0.5f && headerH < h) {
            int headBg = Color.mulAlpha(tm.headerBg(), alpha);
            topRoundRect(x, y, w, headerH, radius, headBg);
            line(x + 1f, y + headerH, x + w - 1f, y + headerH, 1f, Color.mulAlpha(t.border, alpha * 1.15f));
        }

        if (ts.neon && neonScale > 0.01f) {
            float waveH = headerH > 0.5f ? Math.min(h, Math.max(headerH * 1.65f, h * 0.55f)) : h;
            neonWaves(x + 1f, y + 1f, w - 2f, waveH - 2f, Math.max(0f, radius - 1f),
                      tm.waveA(), tm.waveB(),
                      ts.neonIntensity * neonScale * alpha,
                      ts.neonWaves, ts.neonSpeed);
            if (ts.neonBorder) {
                neonBorder(x, y, w, h, radius, 1.15f, tm.waveA(), tm.waveB(),
                           Math.min(1f, (0.35f + ts.neonIntensity * 0.85f) * neonScale * alpha),
                           ts.neonSpeed);
            }
        }
    }

    public static void circle(float cx, float cy, float r, int color) {
        roundRect(cx - r, cy - r, r * 2f, r * 2f, r, color);
    }

    public static void circleBorder(float cx, float cy, float r, int fill, float borderW, int borderColor) {
        roundRectBorder(cx - r, cy - r, r * 2f, r * 2f, r, fill, borderW, borderColor);
    }

    public static void line(float x1, float y1, float x2, float y2, float thickness, int color) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float len = (float) Math.hypot(dx, dy);
        if (len < 0.001f) return;
        float nx = -dy / len * (thickness * 0.5f);
        float ny = dx / len * (thickness * 0.5f);

        if (vertCount + 6 >= MAX_VERTS) flush(Shaders.solid());
        put(x1 + nx, y1 + ny, 0, 0, color);
        put(x2 + nx, y2 + ny, 0, 0, color);
        put(x2 - nx, y2 - ny, 0, 0, color);

        put(x1 + nx, y1 + ny, 0, 0, color);
        put(x2 - nx, y2 - ny, 0, 0, color);
        put(x1 - nx, y1 - ny, 0, 0, color);
        flush(Shaders.solid(), BlendMode.NORMAL);
    }

    public static void triangle(float x1, float y1, float x2, float y2, float x3, float y3, int color) {
        if (vertCount + 3 >= MAX_VERTS) flush(Shaders.solid());
        put(x1, y1, 0, 0, color);
        put(x2, y2, 0, 0, color);
        put(x3, y3, 0, 0, color);
        flush(Shaders.solid(), BlendMode.NORMAL);
    }

    public static void arc(float cx, float cy, float radius, float thickness,
                           float startDeg, float sweepDeg, int segments, int color) {
        if (segments < 2 || Math.abs(sweepDeg) < 0.1f) return;
        float rIn = Math.max(0f, radius - thickness * 0.5f);
        float rOut = radius + thickness * 0.5f;
        for (int i = 0; i < segments; i++) {
            float a0 = (float) Math.toRadians(startDeg + sweepDeg * (i / (float) segments));
            float a1 = (float) Math.toRadians(startDeg + sweepDeg * ((i + 1) / (float) segments));
            float c0 = (float) Math.cos(a0), s0 = (float) Math.sin(a0);
            float c1 = (float) Math.cos(a1), s1 = (float) Math.sin(a1);

            if (vertCount + 6 >= MAX_VERTS) flush(Shaders.solid());
            put(cx + c0 * rIn, cy + s0 * rIn, 0, 0, color);
            put(cx + c0 * rOut, cy + s0 * rOut, 0, 0, color);
            put(cx + c1 * rOut, cy + s1 * rOut, 0, 0, color);

            put(cx + c0 * rIn, cy + s0 * rIn, 0, 0, color);
            put(cx + c1 * rOut, cy + s1 * rOut, 0, 0, color);
            put(cx + c1 * rIn, cy + s1 * rIn, 0, 0, color);
        }
        flush(Shaders.solid(), BlendMode.NORMAL);
    }

    /**
     * Renders the user's Aquamarine 4-lobed clover emblem tinted to `color`.
     */
    public static void logo(float x, float y, float size, int color) {
        int tex = ensureLogoTexture();
        if (tex <= 0) {
            circle(x + size * 0.5f, y + size * 0.5f, size * 0.35f, color);
            return;
        }
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex);
        Shader s = Shaders.font();
        s.bind();
        s.setInt("uTex", 0);
        quadUV(x, y, size, size, 0f, 0f, 1f, 1f, color, color, color, color);
        flush(s, BlendMode.NORMAL);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
    }

    private static int ensureLogoTexture() {
        if (logoTexId != -1) return logoTexId;
        logoTexId = 0;
        try (InputStream in = Renderer.class.getResourceAsStream("/assets/aquamarine2/logo.png")) {
            if (in == null) return 0;
            byte[] raw = in.readAllBytes();
            ByteBuffer encoded = BufferUtils.createByteBuffer(raw.length);
            encoded.put(raw).flip();
            IntBuffer w = BufferUtils.createIntBuffer(1);
            IntBuffer h = BufferUtils.createIntBuffer(1);
            IntBuffer comp = BufferUtils.createIntBuffer(1);
            ByteBuffer pixels = STBImage.stbi_load_from_memory(encoded, w, h, comp, 4);
            if (pixels == null) return 0;

            logoTexId = GL11.glGenTextures();
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, logoTexId);
            GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, w.get(0), h.get(0),
                              0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, pixels);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
            STBImage.stbi_image_free(pixels);
        } catch (Throwable ignored) {
            logoTexId = 0;
        }
        return logoTexId;
    }

    // ---- Scissor Stack (nested clipping for scroll views & rolling digit counters) ----

    public static void pushScissor(float x, float y, float w, float h) {
        MinecraftClient mc = MinecraftClient.getInstance();
        double scale = mc.getWindow().getScaleFactor();
        int fbH = mc.getWindow().getFramebufferHeight();

        int sx = (int) Math.floor(x * scale);
        int sy = (int) Math.floor(fbH - (y + h) * scale);
        int sw = Math.max(0, (int) Math.ceil(w * scale));
        int sh = Math.max(0, (int) Math.ceil(h * scale));

        if (!scissorStack.isEmpty()) {
            int[] p = scissorStack.peek();
            int nx1 = Math.max(sx, p[0]);
            int ny1 = Math.max(sy, p[1]);
            int nx2 = Math.min(sx + sw, p[0] + p[2]);
            int ny2 = Math.min(sy + sh, p[1] + p[3]);
            sx = nx1;
            sy = ny1;
            sw = Math.max(0, nx2 - nx1);
            sh = Math.max(0, ny2 - ny1);
        }

        int[] rect = new int[]{sx, sy, sw, sh};
        scissorStack.push(rect);
        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        GL11.glScissor(rect[0], rect[1], rect[2], rect[3]);
    }

    public static void popScissor() {
        if (!scissorStack.isEmpty()) scissorStack.pop();
        if (scissorStack.isEmpty()) {
            GL11.glDisable(GL11.GL_SCISSOR_TEST);
        } else {
            int[] r = scissorStack.peek();
            GL11.glEnable(GL11.GL_SCISSOR_TEST);
            GL11.glScissor(r[0], r[1], r[2], r[3]);
        }
    }

    // Backward-compatible aliases
    public static void scissor(float x, float y, float w, float h) { pushScissor(x, y, w, h); }
    public static void endScissor() { popScissor(); }
}
