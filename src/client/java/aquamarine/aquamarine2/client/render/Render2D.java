package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.client.util.Util;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL21;
import org.lwjgl.opengl.GL30;
import org.lwjgl.stb.STBImage;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/**
 * Custom core-profile OpenGL 2D renderer (VAO/VBO + GLSL, no fixed function).
 * All coordinates are in scaled GUI space (y down), like DrawContext.
 */
public final class Render2D {
    private Render2D() {
    }

    private static final String VERTEX = """
            #version 150
            in vec2 inPos;
            in vec2 inUV;
            in vec4 inColor;
            uniform vec2 uScreen;
            out vec2 vUV;
            out vec4 vColor;
            out vec2 vGuiPos;
            void main() {
                vUV = inUV;
                vColor = inColor;
                vGuiPos = vec2((inPos.x + 1.0) * 0.5 * uScreen.x, (1.0 - inPos.y) * 0.5 * uScreen.y);
                gl_Position = vec4(inPos, 0.0, 1.0);
            }
            """;

    private static final String FRAG_COLOR = """
            #version 150
            in vec2 vUV;
            in vec4 vColor;
            in vec2 vGuiPos;
            out vec4 fragColor;
            void main() { fragColor = vColor; }
            """;

    private static final String FRAG_TEXTURE = """
            #version 150
            uniform sampler2D uTex;
            in vec2 vUV;
            in vec4 vColor;
            in vec2 vGuiPos;
            out vec4 fragColor;
            void main() { fragColor = texture(uTex, vUV) * vColor; }
            """;

    private static final String SDF = """
            float sdRoundBox(vec2 p, vec2 b, float r) {
                vec2 q = abs(p) - b + r;
                return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
            }
            """;

    private static final String FRAG_ROUNDED = """
            #version 150
            uniform vec4 uRect;
            uniform float uRadius;
            uniform vec4 uColor;
            uniform float uSoft;
            in vec2 vUV;
            in vec4 vColor;
            in vec2 vGuiPos;
            out vec4 fragColor;
            """ + SDF + """
            void main() {
                vec2 center = uRect.xy + uRect.zw * 0.5;
                float d = sdRoundBox(vGuiPos - center, uRect.zw * 0.5, uRadius);
                float a = 1.0 - smoothstep(-uSoft, uSoft, d);
                fragColor = vec4(uColor.rgb, uColor.a * a);
            }
            """;

    private static final String FRAG_ROUNDED_OUTLINE = """
            #version 150
            uniform vec4 uRect;
            uniform float uRadius;
            uniform vec4 uColor;
            uniform float uSoft;
            uniform float uWidth;
            in vec2 vUV;
            in vec4 vColor;
            in vec2 vGuiPos;
            out vec4 fragColor;
            """ + SDF + """
            void main() {
                vec2 center = uRect.xy + uRect.zw * 0.5;
                float d = sdRoundBox(vGuiPos - center, uRect.zw * 0.5, uRadius);
                float a = 1.0 - smoothstep(-uSoft, uSoft, abs(d) - uWidth * 0.5);
                fragColor = vec4(uColor.rgb, uColor.a * a);
            }
            """;

    private static final String FRAG_BLUR = """
            #version 150
            uniform sampler2D uTex;
            uniform vec2 uOffset;
            in vec2 vUV;
            in vec4 vColor;
            in vec2 vGuiPos;
            out vec4 fragColor;
            void main() {
                vec3 col = texture(uTex, vUV).rgb * 4.0;
                col += texture(uTex, vUV + uOffset).rgb;
                col += texture(uTex, vUV - uOffset).rgb;
                col += texture(uTex, vUV + vec2(uOffset.x, -uOffset.y)).rgb;
                col += texture(uTex, vUV + vec2(-uOffset.x, uOffset.y)).rgb;
                col += texture(uTex, vUV + uOffset * 2.0).rgb;
                col += texture(uTex, vUV - uOffset * 2.0).rgb;
                col += texture(uTex, vUV + vec2(uOffset.x * 2.0, -uOffset.y * 2.0)).rgb;
                col += texture(uTex, vUV + vec2(-uOffset.x * 2.0, uOffset.y * 2.0)).rgb;
                col += texture(uTex, vUV + uOffset * 3.0).rgb;
                col += texture(uTex, vUV - uOffset * 3.0).rgb;
                col += texture(uTex, vUV + vec2(uOffset.x * 3.0, -uOffset.y * 3.0)).rgb;
                col += texture(uTex, vUV + vec2(-uOffset.x * 3.0, uOffset.y * 3.0)).rgb;
                fragColor = vec4(col / 16.0, 1.0);
            }
            """;

    private static final String FRAG_COMPOSITE = """
            #version 150
            uniform sampler2D uTex;
            uniform vec4 uRect;
            uniform float uRadius;
            uniform float uAlpha;
            in vec2 vUV;
            in vec4 vColor;
            in vec2 vGuiPos;
            out vec4 fragColor;
            """ + SDF + """
            void main() {
                vec2 center = uRect.xy + uRect.zw * 0.5;
                float d = sdRoundBox(vGuiPos - center, uRect.zw * 0.5, uRadius);
                float mask = 1.0 - smoothstep(-1.0, 1.0, d);
                vec3 col = texture(uTex, vUV).rgb;
                fragColor = vec4(col, mask * uAlpha);
            }
            """;

    private static ShaderProgram colorProg;
    private static ShaderProgram textureProg;
    private static ShaderProgram roundedProg;
    private static ShaderProgram roundedOutlineProg;
    private static ShaderProgram blurProg;
    private static ShaderProgram compositeProg;

    private static int vao;
    private static int vbo;
    private static boolean initialized;

    private static int screenW = 1;
    private static int screenH = 1;
    private static int fbW = 1;
    private static int fbH = 1;
    private static float scaleFactor = 1f;
    private static float globalAlpha = 1f;
    private static boolean additive;

    // saved GL state (restored exactly so Minecraft's GlStateManager cache stays valid)
    private static boolean savedBlend;
    private static boolean savedDepth;
    private static boolean savedCull;
    private static boolean savedScissor;
    private static boolean savedDepthMask;
    private static int savedSrcRgb, savedDstRgb, savedSrcAlpha, savedDstAlpha;
    private static int savedEqRgb, savedEqAlpha;
    private static int savedProgram;
    private static int savedVao;
    private static int savedArrayBuffer;
    private static int savedActiveTexture;
    private static int savedTexture0;
    private static int savedDrawFbo;
    private static int savedReadFbo;
    private static final boolean[] savedColorMask = new boolean[4];
    private static final int[] savedViewport = new int[4];
    private static final int[] savedScissorBox = new int[4];

    // render target: our own FBO with Minecraft's main color texture attached
    private static int targetFbo;
    private static int targetTex;
    private static int drawTarget;

    public static void init() {
        if (initialized) return;
        colorProg = new ShaderProgram(VERTEX, FRAG_COLOR);
        textureProg = new ShaderProgram(VERTEX, FRAG_TEXTURE);
        roundedProg = new ShaderProgram(VERTEX, FRAG_ROUNDED);
        roundedOutlineProg = new ShaderProgram(VERTEX, FRAG_ROUNDED_OUTLINE);
        blurProg = new ShaderProgram(VERTEX, FRAG_BLUR);
        compositeProg = new ShaderProgram(VERTEX, FRAG_COMPOSITE);
        vao = GL30.glGenVertexArrays();
        vbo = GL15.glGenBuffers();
        GL30.glBindVertexArray(vao);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vbo);
        GL20.glEnableVertexAttribArray(0);
        GL20.glEnableVertexAttribArray(1);
        GL20.glEnableVertexAttribArray(2);
        GL20.glVertexAttribPointer(0, 2, GL11.GL_FLOAT, false, 32, 0L);
        GL20.glVertexAttribPointer(1, 2, GL11.GL_FLOAT, false, 32, 8L);
        GL20.glVertexAttribPointer(2, 4, GL11.GL_FLOAT, false, 32, 16L);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
        GL30.glBindVertexArray(0);
        initialized = true;
    }

    /** Framebuffer every Aquamarine draw goes into (Minecraft's main color buffer). */
    public static int targetFbo() {
        return drawTarget;
    }

    private static int resolveTarget(int fallback) {
        try {
            net.minecraft.client.gl.Framebuffer mainFb = net.minecraft.client.MinecraftClient.getInstance().getFramebuffer();
            if (mainFb == null) return fallback;
            com.mojang.blaze3d.textures.GpuTexture color = mainFb.getColorAttachment();
            if (!(color instanceof net.minecraft.client.texture.GlTexture gl)) return fallback;
            int tex = gl.getGlId();
            if (tex <= 0) return fallback;
            if (targetFbo == 0) targetFbo = GL30.glGenFramebuffers();
            if (tex != targetTex) {
                GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, targetFbo);
                GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, tex, 0);
                if (GL30.glCheckFramebufferStatus(GL30.GL_FRAMEBUFFER) != GL30.GL_FRAMEBUFFER_COMPLETE) {
                    targetTex = 0;
                    return fallback;
                }
                targetTex = tex;
            }
            fbW = Math.max(1, mainFb.textureWidth);
            fbH = Math.max(1, mainFb.textureHeight);
            return targetFbo;
        } catch (Throwable t) {
            return fallback;
        }
    }

    public static void begin(int scaledW, int scaledH, int framebufferW, int framebufferH, float guiScale) {
        // 1) snapshot everything we touch
        savedBlend = GL11.glIsEnabled(GL11.GL_BLEND);
        savedDepth = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        savedCull = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        savedScissor = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
        savedDepthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
        savedSrcRgb = GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB);
        savedDstRgb = GL11.glGetInteger(GL14.GL_BLEND_DST_RGB);
        savedSrcAlpha = GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA);
        savedDstAlpha = GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA);
        savedEqRgb = GL11.glGetInteger(GL20.GL_BLEND_EQUATION_RGB);
        savedEqAlpha = GL11.glGetInteger(GL20.GL_BLEND_EQUATION_ALPHA);
        savedProgram = GL11.glGetInteger(GL20.GL_CURRENT_PROGRAM);
        savedVao = GL11.glGetInteger(GL30.GL_VERTEX_ARRAY_BINDING);
        savedArrayBuffer = GL11.glGetInteger(GL15.GL_ARRAY_BUFFER_BINDING);
        savedActiveTexture = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        savedTexture0 = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
        savedDrawFbo = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
        savedReadFbo = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
        ByteBuffer cm = BufferUtils.createByteBuffer(4);
        GL11.glGetBooleanv(GL11.GL_COLOR_WRITEMASK, cm);
        for (int i = 0; i < 4; i++) savedColorMask[i] = cm.get(i) != 0;
        IntBuffer vp = BufferUtils.createIntBuffer(4);
        GL11.glGetIntegerv(GL11.GL_VIEWPORT, vp);
        for (int i = 0; i < 4; i++) savedViewport[i] = vp.get(i);
        IntBuffer sb = BufferUtils.createIntBuffer(4);
        GL11.glGetIntegerv(GL11.GL_SCISSOR_BOX, sb);
        for (int i = 0; i < 4; i++) savedScissorBox[i] = sb.get(i);

        // 2) lazy init (after snapshot so init's binds don't pollute it)
        init();

        screenW = Math.max(1, scaledW);
        screenH = Math.max(1, scaledH);
        fbW = Math.max(1, framebufferW);
        fbH = Math.max(1, framebufferH);
        scaleFactor = guiScale;
        globalAlpha = 1f;
        additive = false;

        // 3) our state
        drawTarget = resolveTarget(savedDrawFbo);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, drawTarget);
        GL11.glViewport(0, 0, fbW, fbH);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDepthMask(false);
        GL11.glDisable(GL11.GL_CULL_FACE);
        GL11.glDisable(GL11.GL_SCISSOR_TEST);
        GL11.glColorMask(true, true, true, true);
        GL11.glEnable(GL11.GL_BLEND);
        GL14.glBlendEquation(GL14.GL_FUNC_ADD);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL30.glBindVertexArray(vao);
    }

    public static void end() {
        GL30.glBindVertexArray(savedVao);
        GL20.glUseProgram(savedProgram);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, savedArrayBuffer);
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, savedTexture0);
        GL13.glActiveTexture(savedActiveTexture);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, savedDrawFbo);
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, savedReadFbo);
        GL11.glViewport(savedViewport[0], savedViewport[1], savedViewport[2], savedViewport[3]);
        setEnabled(GL11.GL_BLEND, savedBlend);
        setEnabled(GL11.GL_DEPTH_TEST, savedDepth);
        setEnabled(GL11.GL_CULL_FACE, savedCull);
        setEnabled(GL11.GL_SCISSOR_TEST, savedScissor);
        GL11.glDepthMask(savedDepthMask);
        GL11.glColorMask(savedColorMask[0], savedColorMask[1], savedColorMask[2], savedColorMask[3]);
        GL20.glBlendEquationSeparate(savedEqRgb, savedEqAlpha);
        GL14.glBlendFuncSeparate(savedSrcRgb, savedDstRgb, savedSrcAlpha, savedDstAlpha);
        GL11.glScissor(savedScissorBox[0], savedScissorBox[1], savedScissorBox[2], savedScissorBox[3]);
        additive = false;
        globalAlpha = 1f;
    }

    private static void setEnabled(int cap, boolean on) {
        if (on) GL11.glEnable(cap); else GL11.glDisable(cap);
    }

    public static void setGlobalAlpha(float a) {
        globalAlpha = Util.clamp(a, 0f, 1f);
    }

    public static void setAdditive(boolean on) {
        if (on == additive) return;
        additive = on;
        if (on) GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE);
        else GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
    }

    public static void scissor(float x, float y, float w, float h) {
        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        int sx = (int) (x * scaleFactor);
        int sw = Math.max(0, (int) (w * scaleFactor));
        int sh = Math.max(0, (int) (h * scaleFactor));
        int sy = fbH - (int) ((y + h) * scaleFactor);
        GL11.glScissor(sx, sy, sw, sh);
    }

    public static void clearScissor() {
        GL11.glDisable(GL11.GL_SCISSOR_TEST);
    }

    public static int screenW() { return screenW; }
    public static int screenH() { return screenH; }
    public static int fbW() { return fbW; }
    public static int fbH() { return fbH; }
    public static float scaleFactor() { return scaleFactor; }

    public static ShaderProgram blurProgram() { return blurProg; }
    public static ShaderProgram compositeProgram() { return compositeProg; }
    public static ShaderProgram textureProgram() { return textureProg; }
    public static float globalAlpha() { return globalAlpha; }

    // ---------- vertex helpers ----------

    private static float ndcX(float x) { return (x / screenW) * 2f - 1f; }
    private static float ndcY(float y) { return 1f - (y / screenH) * 2f; }

    private static int applyAlpha(int color) {
        if (globalAlpha >= 0.999f) return color;
        int a = (int) (Util.alphaF(color) * globalAlpha * 255f);
        return Util.withAlpha(color, a);
    }

    /** Uploads interleaved vertices (pos/uv/color, NDC) and draws them. */
    public static void drawRaw(float[] verts, int vertexCount, ShaderProgram prog) {
        if (vertexCount <= 0) return;
        prog.bind();
        prog.uniform2f("uScreen", screenW, screenH);
        FloatBuffer buf = BufferUtils.createFloatBuffer(verts.length);
        buf.put(verts);
        buf.flip();
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vbo);
        GL15.glBufferData(GL15.GL_ARRAY_BUFFER, buf, GL15.GL_DYNAMIC_DRAW);
        GL20.glDrawArrays(GL11.GL_TRIANGLES, 0, vertexCount);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
    }

    /** Fullscreen NDC quad (for blur passes). */
    public static void quadNdc(float x0, float y0, float x1, float y1,
                               float u0, float v0, float u1, float v1, int color, ShaderProgram prog) {
        float r = Util.red(color) / 255f, g = Util.green(color) / 255f, b = Util.blue(color) / 255f, a = Util.alphaF(color);
        float[] v = new float[]{
                x0, y0, u0, v0, r, g, b, a,
                x1, y0, u1, v0, r, g, b, a,
                x0, y1, u0, v1, r, g, b, a,
                x1, y0, u1, v0, r, g, b, a,
                x1, y1, u1, v1, r, g, b, a,
                x0, y1, u0, v1, r, g, b, a,
        };
        drawRaw(v, 6, prog);
    }

    private static void quad(float x, float y, float w, float h,
                             float u0, float v0, float u1, float v1, int color, ShaderProgram prog) {
        quadNdc(ndcX(x), ndcY(y + h), ndcX(x + w), ndcY(y), u0, v0, u1, v1, applyAlpha(color), prog);
    }

    // ---------- primitives ----------

    public static void rect(float x, float y, float w, float h, int color) {
        if (w <= 0 || h <= 0) return;
        quad(x, y, w, h, 0, 0, 0, 0, color, colorProg);
    }

    public static void roundedRect(float x, float y, float w, float h, float radius, int color) {
        if (w <= 0 || h <= 0) return;
        float r = Math.min(radius, Math.min(w, h) * 0.5f);
        float[] v = quadVerts(x, y, w, h, applyAlpha(color));
        roundedProg.bind();
        roundedProg.uniform2f("uScreen", screenW, screenH);
        roundedProg.uniform4f("uRect", x, y, w, h);
        roundedProg.uniform1f("uRadius", r);
        roundedProg.uniform1f("uSoft", 1.0f);
        drawVerts(v, 6);
    }

    public static void roundedOutline(float x, float y, float w, float h, float radius, float width, int color) {
        if (w <= 0 || h <= 0) return;
        float r = Math.min(radius, Math.min(w, h) * 0.5f);
        float[] v = quadVerts(x, y, w, h, applyAlpha(color));
        roundedOutlineProg.bind();
        roundedOutlineProg.uniform2f("uScreen", screenW, screenH);
        roundedOutlineProg.uniform4f("uRect", x, y, w, h);
        roundedOutlineProg.uniform1f("uRadius", r);
        roundedOutlineProg.uniform1f("uSoft", 1.0f);
        roundedOutlineProg.uniform1f("uWidth", width);
        drawVerts(v, 6);
    }

    private static float[] quadVerts(float x, float y, float w, float h, int color) {
        float x0 = ndcX(x), x1 = ndcX(x + w);
        float y0 = ndcY(y + h), y1 = ndcY(y);
        float r = Util.red(color) / 255f, g = Util.green(color) / 255f, b = Util.blue(color) / 255f, a = Util.alphaF(color);
        return new float[]{
                x0, y0, 0, 0, r, g, b, a,
                x1, y0, 0, 0, r, g, b, a,
                x0, y1, 0, 0, r, g, b, a,
                x1, y0, 0, 0, r, g, b, a,
                x1, y1, 0, 0, r, g, b, a,
                x0, y1, 0, 0, r, g, b, a,
        };
    }

    private static void drawVerts(float[] verts, int count) {
        FloatBuffer buf = BufferUtils.createFloatBuffer(verts.length);
        buf.put(verts);
        buf.flip();
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vbo);
        GL15.glBufferData(GL15.GL_ARRAY_BUFFER, buf, GL15.GL_DYNAMIC_DRAW);
        GL20.glDrawArrays(GL11.GL_TRIANGLES, 0, count);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
    }

    public static void circle(float cx, float cy, float radius, int color) {
        if (radius <= 0) return;
        int segments = 40;
        float[] v = new float[(segments + 2) * 8];
        int i = 0;
        int c = applyAlpha(color);
        float r = Util.red(c) / 255f, g = Util.green(c) / 255f, b = Util.blue(c) / 255f, a = Util.alphaF(c);
        float cxN = ndcX(cx), cyN = ndcY(cy);
        float rx = (radius / screenW) * 2f;
        float ry = (radius / screenH) * 2f;
        v[i++] = cxN; v[i++] = cyN; v[i++] = 0; v[i++] = 0; v[i++] = r; v[i++] = g; v[i++] = b; v[i++] = a;
        for (int s = 0; s <= segments; s++) {
            double ang = (s / (double) segments) * Math.PI * 2.0;
            v[i++] = cxN + (float) (Math.cos(ang) * rx);
            v[i++] = cyN + (float) (Math.sin(ang) * ry);
            v[i++] = 0; v[i++] = 0; v[i++] = r; v[i++] = g; v[i++] = b; v[i++] = a;
        }
        colorProg.bind();
        colorProg.uniform2f("uScreen", screenW, screenH);
        drawVerts(v, segments + 2);
    }

    public static void line(float x1, float y1, float x2, float y2, float width, int color) {
        float dx = x2 - x1, dy = y2 - y1;
        float len = (float) Math.sqrt(dx * dx + dy * dy);
        if (len < 0.001f) return;
        float nx = -dy / len * width * 0.5f;
        float ny = dx / len * width * 0.5f;
        int c = applyAlpha(color);
        float r = Util.red(c) / 255f, g = Util.green(c) / 255f, b = Util.blue(c) / 255f, a = Util.alphaF(c);
        float[] v = new float[]{
                ndcX(x1 + nx), ndcY(y1 + ny), 0, 0, r, g, b, a,
                ndcX(x2 + nx), ndcY(y2 + ny), 0, 0, r, g, b, a,
                ndcX(x1 - nx), ndcY(y1 - ny), 0, 0, r, g, b, a,
                ndcX(x2 + nx), ndcY(y2 + ny), 0, 0, r, g, b, a,
                ndcX(x2 - nx), ndcY(y2 - ny), 0, 0, r, g, b, a,
                ndcX(x1 - nx), ndcY(y1 - ny), 0, 0, r, g, b, a,
        };
        colorProg.bind();
        colorProg.uniform2f("uScreen", screenW, screenH);
        drawVerts(v, 6);
    }

    public static void triangle(float x1, float y1, float x2, float y2, float x3, float y3, int color) {
        int c = applyAlpha(color);
        float r = Util.red(c) / 255f, g = Util.green(c) / 255f, b = Util.blue(c) / 255f, a = Util.alphaF(c);
        float[] v = new float[]{
                ndcX(x1), ndcY(y1), 0, 0, r, g, b, a,
                ndcX(x2), ndcY(y2), 0, 0, r, g, b, a,
                ndcX(x3), ndcY(y3), 0, 0, r, g, b, a,
        };
        colorProg.bind();
        colorProg.uniform2f("uScreen", screenW, screenH);
        drawVerts(v, 3);
    }

    /** Polyline (for neon waves). Drawn as connected quads. */
    public static void polyline(float[] points, float width, int color) {
        if (points.length < 4) return;
        int n = points.length / 2;
        float[] v = new float[(n - 1) * 6 * 8];
        int c = applyAlpha(color);
        float r = Util.red(c) / 255f, g = Util.green(c) / 255f, b = Util.blue(c) / 255f, a = Util.alphaF(c);
        int i = 0;
        for (int s = 0; s < n - 1; s++) {
            float x1 = points[s * 2], y1 = points[s * 2 + 1];
            float x2 = points[s * 2 + 2], y2 = points[s * 2 + 3];
            float dx = x2 - x1, dy = y2 - y1;
            float len = (float) Math.sqrt(dx * dx + dy * dy);
            if (len < 0.001f) continue;
            float nx = -dy / len * width * 0.5f;
            float ny = dx / len * width * 0.5f;
            float[] quad = new float[]{
                    ndcX(x1 + nx), ndcY(y1 + ny), 0, 0, r, g, b, a,
                    ndcX(x2 + nx), ndcY(y2 + ny), 0, 0, r, g, b, a,
                    ndcX(x1 - nx), ndcY(y1 - ny), 0, 0, r, g, b, a,
                    ndcX(x2 + nx), ndcY(y2 + ny), 0, 0, r, g, b, a,
                    ndcX(x2 - nx), ndcY(y2 - ny), 0, 0, r, g, b, a,
                    ndcX(x1 - nx), ndcY(y1 - ny), 0, 0, r, g, b, a,
            };
            System.arraycopy(quad, 0, v, i, quad.length);
            i += quad.length;
        }
        if (i == 0) return;
        colorProg.bind();
        colorProg.uniform2f("uScreen", screenW, screenH);
        drawVerts(v, i / 8);
    }

    /** Animated neon wave line (no fill): two additive passes for a soft glow. */
    public static void neonWave(float x, float y, float w, float amp, float speed, float time, int color, float alpha) {
        if (w <= 0) return;
        int n = Math.max(8, (int) (w / 6f));
        float[] pts = new float[n * 2];
        for (int i = 0; i < n; i++) {
            float t = i / (float) (n - 1);
            float px = x + t * w;
            float py = y + (float) Math.sin(t * Math.PI * 2.0 * 1.5 + time * speed) * amp
                    + (float) Math.sin(t * Math.PI * 2.0 * 3.0 + time * speed * 1.7) * amp * 0.35f;
            pts[i * 2] = px;
            pts[i * 2 + 1] = py;
        }
        setAdditive(true);
        polyline(pts, 5f, Util.alpha(color, alpha * 0.10f));
        polyline(pts, 2.5f, Util.alpha(color, alpha * 0.22f));
        polyline(pts, 1.2f, Util.alpha(color, alpha * 0.85f));
        setAdditive(false);
    }

    // ---------- textures ----------

    public static void textured(float x, float y, float w, float h, int textureId, int color) {
        // v is flipped: texture row 0 (first uploaded) is the image top.
        textured(x, y, w, h, textureId, 0f, 1f, 1f, 0f, color);
    }

    public static void textured(float x, float y, float w, float h, int textureId,
                                float u0, float v0, float u1, float v1, int color) {
        if (w <= 0 || h <= 0 || textureId <= 0) return;
        textureProg.bind();
        textureProg.uniform2f("uScreen", screenW, screenH);
        textureProg.uniform1i("uTex", 0);
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureId);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        quad(x, y, w, h, u0, v0, u1, v1, color, textureProg);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
    }

    public static int createTexture(ByteBuffer rgba, int w, int h) {
        int tex = GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex);
        int prevAlign = GL11.glGetInteger(GL11.GL_UNPACK_ALIGNMENT);
        int prevRowLen = GL11.glGetInteger(GL11.GL_UNPACK_ROW_LENGTH);
        int prevSkipRows = GL11.glGetInteger(GL11.GL_UNPACK_SKIP_ROWS);
        int prevSkipPix = GL11.glGetInteger(GL11.GL_UNPACK_SKIP_PIXELS);
        int prevUnpackBuf = GL11.glGetInteger(GL21.GL_PIXEL_UNPACK_BUFFER_BINDING);
        GL15.glBindBuffer(GL21.GL_PIXEL_UNPACK_BUFFER, 0);
        GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, 1);
        GL11.glPixelStorei(GL11.GL_UNPACK_ROW_LENGTH, 0);
        GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_ROWS, 0);
        GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_PIXELS, 0);
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, w, h, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, rgba);
        GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, prevAlign);
        GL11.glPixelStorei(GL11.GL_UNPACK_ROW_LENGTH, prevRowLen);
        GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_ROWS, prevSkipRows);
        GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_PIXELS, prevSkipPix);
        GL15.glBindBuffer(GL21.GL_PIXEL_UNPACK_BUFFER, prevUnpackBuf);
        // mipmaps: glyphs/logos are baked large and drawn small -> stays crisp, no shimmer
        GL30.glGenerateMipmap(GL11.GL_TEXTURE_2D);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL12.GL_TEXTURE_MAX_LEVEL, 4);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR_MIPMAP_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
        return tex;
    }

    /** Loads a PNG from memory and uploads it as an RGBA texture. Returns 0 on failure. */
    public static int createTextureFromPng(byte[] bytes) {
        ByteBuffer in = BufferUtils.createByteBuffer(bytes.length);
        in.put(bytes);
        in.flip();
        IntBuffer w = BufferUtils.createIntBuffer(1);
        IntBuffer h = BufferUtils.createIntBuffer(1);
        IntBuffer comp = BufferUtils.createIntBuffer(1);
        ByteBuffer pixels = STBImage.stbi_load_from_memory(in, w, h, comp, 4);
        if (pixels == null) return 0;
        int tex = createTexture(pixels, w.get(0), h.get(0));
        STBImage.stbi_image_free(pixels);
        return tex;
    }

    public static void deleteTexture(int tex) {
        if (tex > 0) GL11.glDeleteTextures(tex);
    }
}
