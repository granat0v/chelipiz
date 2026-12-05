package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.client.theme.ClientTheme;
import aquamarine.aquamarine2.client.theme.VisualStyleSettings;
import aquamarine.aquamarine2.client.util.ColorUtil;
import aquamarine.aquamarine2.mixin.client.GlTextureAccessor;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.util.Window;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL12C;
import org.lwjgl.opengl.GL13C;
import org.lwjgl.opengl.GL14C;
import org.lwjgl.opengl.GL15C;
import org.lwjgl.opengl.GL20C;
import org.lwjgl.opengl.GL21C;
import org.lwjgl.opengl.GL30C;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Custom OpenGL 3.3 Core batched GPU UI renderer for Aquamarine (Minecraft 1.21.11).
 * Zero dependency on vanilla DrawContext; supports Dual-Kawase frosted blur, analytical SDF rounded shapes,
 * Gaussian error-function soft shadows with translucent interior cutout, calligraphic neon wave headers,
 * and oversampled HiDPI STBTruetype fonts.
 */
public final class RenderEngine implements AutoCloseable {
    public static final RenderEngine INSTANCE = new RenderEngine();

    private static final int MAX_QUADS = 4096;
    private static final int SDF_STRIDE_FLOATS = 22;
    private static final int TEX_STRIDE_FLOATS = 10;   // pos(2) + uv(2) + col(4) + extra(2)

    private enum BatchMode {
        NONE, SDF, TEX
    }

    private record ScissorRect(float x, float y, float w, float h) {}

    private boolean initialized = false;

    private GlShader sdfShader;
    private GlShader texShader;
    private GlShader waveShader;

    private final BlurProcessor blurProcessor = new BlurProcessor();
    private final FontManager fontManager = new FontManager();
    private final SpriteAtlas spriteAtlas = new SpriteAtlas();

    private int targetFbo = 0;
    private int sdfVao = 0, sdfVbo = 0, sharedEbo = 0;
    private int texVao = 0, texVbo = 0;
    private int waveVao = 0, waveVbo = 0;

    private FloatBuffer sdfBuffer;
    private FloatBuffer texBuffer;
    private FloatBuffer waveBuffer;

    private BatchMode activeBatch = BatchMode.NONE;
    private int currentTexId = 0;
    private int batchQuadCount = 0;

    private float screenW = 1.0f;
    private float screenH = 1.0f;
    private int fbW = 1;
    private int fbH = 1;
    private float pixelRatio = 1.0f;
    private int blurredWorldTexId = 0;
    private final long startNano = System.nanoTime();
    private long lastFrameNano = System.nanoTime();
    private float timeSeconds = 0.0f;
    private float deltaSeconds = 1.0f / 60.0f;

    private final Deque<ScissorRect> scissorStack = new ArrayDeque<>();

    // Saved OpenGL state snapshot
    private int prevReadFbo, prevDrawFbo, prevProgram, prevVao, prevArrayBuf, prevElemBuf;
    private int prevPixelUnpackBuf, prevUnpackAlign, prevUnpackRowLen, prevUnpackSkipPixels, prevUnpackSkipRows;
    private int prevActiveTex, prevTex0, prevTex1, prevSampler0, prevSampler1;
    private final int[] prevViewport = new int[4];
    private final int[] prevScissorBox = new int[4];
    private boolean prevBlend, prevScissor, prevDepth, prevCull, prevDepthMask;
    private int prevSrcRgb, prevDstRgb, prevSrcAlpha, prevDstAlpha;
    private final boolean[] prevColorMask = new boolean[4];

    private RenderEngine() {
    }

    public FontManager fonts() {
        return fontManager;
    }

    public SpriteAtlas sprites() {
        return spriteAtlas;
    }

    public float screenWidth() {
        return screenW;
    }

    public float screenHeight() {
        return screenH;
    }

    public float pixelRatio() {
        return pixelRatio;
    }

    public float timeSeconds() {
        return timeSeconds;
    }

    public float deltaSeconds() {
        return deltaSeconds;
    }

    private void initIfNeeded() {
        if (initialized) {
            return;
        }
        sdfShader = new GlShader("/assets/aquamarine2/shaders/ui_sdf.vsh", "/assets/aquamarine2/shaders/ui_sdf.fsh");
        texShader = new GlShader("/assets/aquamarine2/shaders/tex_quad.vsh", "/assets/aquamarine2/shaders/tex_quad.fsh");
        waveShader = new GlShader("/assets/aquamarine2/shaders/wave_header.vsh", "/assets/aquamarine2/shaders/wave_header.fsh");

        blurProcessor.initIfNeeded();
        spriteAtlas.initIfNeeded();

        targetFbo = GL30C.glGenFramebuffers();

        // SDF VAO, VBO & Shared Quad Index Buffer (0,1,2, 2,3,0)
        // Bind sdfVao BEFORE binding GL_ELEMENT_ARRAY_BUFFER so OpenGL 3.3 Core Profile never sees VAO 0
        sdfBuffer = MemoryUtil.memAllocFloat(MAX_QUADS * 4 * SDF_STRIDE_FLOATS);
        sdfVao = GL30C.glGenVertexArrays();
        sdfVbo = GL15C.glGenBuffers();
        sharedEbo = GL15C.glGenBuffers();

        GL30C.glBindVertexArray(sdfVao);
        GL15C.glBindBuffer(GL15C.GL_ARRAY_BUFFER, sdfVbo);
        GL15C.glBufferData(GL15C.GL_ARRAY_BUFFER, (long) sdfBuffer.capacity() * Float.BYTES, GL15C.GL_STREAM_DRAW);

        IntBuffer indices = MemoryUtil.memAllocInt(MAX_QUADS * 6);
        for (int i = 0; i < MAX_QUADS; i++) {
            int base = i * 4;
            indices.put(base).put(base + 1).put(base + 2)
                   .put(base + 2).put(base + 3).put(base);
        }
        indices.flip();
        GL15C.glBindBuffer(GL15C.GL_ELEMENT_ARRAY_BUFFER, sharedEbo);
        GL15C.glBufferData(GL15C.GL_ELEMENT_ARRAY_BUFFER, indices, GL15C.GL_STATIC_DRAW);
        MemoryUtil.memFree(indices);

        int sdfBytes = SDF_STRIDE_FLOATS * Float.BYTES;
        GL20C.glEnableVertexAttribArray(0);
        GL20C.glVertexAttribPointer(0, 2, GL11C.GL_FLOAT, false, sdfBytes, 0L);
        GL20C.glEnableVertexAttribArray(1);
        GL20C.glVertexAttribPointer(1, 2, GL11C.GL_FLOAT, false, sdfBytes, 2L * Float.BYTES);
        GL20C.glEnableVertexAttribArray(2);
        GL20C.glVertexAttribPointer(2, 2, GL11C.GL_FLOAT, false, sdfBytes, 4L * Float.BYTES);
        GL20C.glEnableVertexAttribArray(3);
        GL20C.glVertexAttribPointer(3, 4, GL11C.GL_FLOAT, false, sdfBytes, 6L * Float.BYTES);
        GL20C.glEnableVertexAttribArray(4);
        GL20C.glVertexAttribPointer(4, 4, GL11C.GL_FLOAT, false, sdfBytes, 10L * Float.BYTES);
        GL20C.glEnableVertexAttribArray(5);
        GL20C.glVertexAttribPointer(5, 4, GL11C.GL_FLOAT, false, sdfBytes, 14L * Float.BYTES);
        GL20C.glEnableVertexAttribArray(6);
        GL20C.glVertexAttribPointer(6, 4, GL11C.GL_FLOAT, false, sdfBytes, 18L * Float.BYTES);

        // TEX VAO & VBO
        texBuffer = MemoryUtil.memAllocFloat(MAX_QUADS * 4 * TEX_STRIDE_FLOATS);
        texVao = GL30C.glGenVertexArrays();
        texVbo = GL15C.glGenBuffers();
        GL30C.glBindVertexArray(texVao);
        GL15C.glBindBuffer(GL15C.GL_ARRAY_BUFFER, texVbo);
        GL15C.glBufferData(GL15C.GL_ARRAY_BUFFER, (long) texBuffer.capacity() * Float.BYTES, GL15C.GL_STREAM_DRAW);
        GL15C.glBindBuffer(GL15C.GL_ELEMENT_ARRAY_BUFFER, sharedEbo);

        int texBytes = TEX_STRIDE_FLOATS * Float.BYTES;
        GL20C.glEnableVertexAttribArray(0);
        GL20C.glVertexAttribPointer(0, 2, GL11C.GL_FLOAT, false, texBytes, 0L);
        GL20C.glEnableVertexAttribArray(1);
        GL20C.glVertexAttribPointer(1, 2, GL11C.GL_FLOAT, false, texBytes, 2L * Float.BYTES);
        GL20C.glEnableVertexAttribArray(2);
        GL20C.glVertexAttribPointer(2, 4, GL11C.GL_FLOAT, false, texBytes, 4L * Float.BYTES);
        GL20C.glEnableVertexAttribArray(3);
        GL20C.glVertexAttribPointer(3, 2, GL11C.GL_FLOAT, false, texBytes, 8L * Float.BYTES);

        // Wave Header single-quad VAO & VBO
        waveBuffer = MemoryUtil.memAllocFloat(4 * 4);
        waveVao = GL30C.glGenVertexArrays();
        waveVbo = GL15C.glGenBuffers();
        GL30C.glBindVertexArray(waveVao);
        GL15C.glBindBuffer(GL15C.GL_ARRAY_BUFFER, waveVbo);
        GL15C.glBufferData(GL15C.GL_ARRAY_BUFFER, (long) waveBuffer.capacity() * Float.BYTES, GL15C.GL_STREAM_DRAW);
        GL15C.glBindBuffer(GL15C.GL_ELEMENT_ARRAY_BUFFER, sharedEbo);
        GL20C.glEnableVertexAttribArray(0);
        GL20C.glVertexAttribPointer(0, 2, GL11C.GL_FLOAT, false, 4 * Float.BYTES, 0L);
        GL20C.glEnableVertexAttribArray(1);
        GL20C.glVertexAttribPointer(1, 2, GL11C.GL_FLOAT, false, 4 * Float.BYTES, 2L * Float.BYTES);

        GL30C.glBindVertexArray(0);
        GL15C.glBindBuffer(GL15C.GL_ARRAY_BUFFER, 0);

        initialized = true;
    }

    public boolean beginFrame(boolean needBlur, float blurRadius) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.getWindow() == null) {
            return false;
        }
        Framebuffer mcFb = mc.getFramebuffer();
        if (mcFb == null) {
            return false;
        }
        GpuTexture colorAttachment = mcFb.getColorAttachment();
        if (!(colorAttachment instanceof GlTexture glTex)) {
            return false;
        }
        int mainColorTexId = ((GlTextureAccessor) glTex).aquamarine$getGlId();
        if (mainColorTexId <= 0) {
            return false;
        }

        Window win = mc.getWindow();
        fbW = win.getFramebufferWidth();
        fbH = win.getFramebufferHeight();
        screenW = Math.max(1.0f, win.getScaledWidth());
        screenH = Math.max(1.0f, win.getScaledHeight());
        if (fbW <= 1 || fbH <= 1) {
            return false;
        }
        pixelRatio = fbH / screenH;
        long nowNano = System.nanoTime();
        deltaSeconds = Math.max(0.0005f, Math.min(0.1f, (nowNano - lastFrameNano) * 1.0e-9f));
        lastFrameNano = nowNano;
        timeSeconds = (nowNano - startNano) * 1.0e-9f;

        saveGlState();

        // Ensure Blaze3D 1.21.11 PBO / pixel-store unpack state cannot corrupt our glTexImage2D uploads
        GL15C.glBindBuffer(GL21C.GL_PIXEL_UNPACK_BUFFER, 0);
        GL11C.glPixelStorei(GL12C.GL_UNPACK_ROW_LENGTH, 0);
        GL11C.glPixelStorei(GL12C.GL_UNPACK_SKIP_PIXELS, 0);
        GL11C.glPixelStorei(GL12C.GL_UNPACK_SKIP_ROWS, 0);

        initIfNeeded();

        // Ensure OpenGL 3.3 sampler objects do not override our GL_LINEAR texture parameters
        GL33C.glBindSampler(0, 0);
        GL33C.glBindSampler(1, 0);

        fontManager.updateScale(pixelRatio);

        // Execute multi-pass Dual-Kawase blur reading mainColorTexId BEFORE attaching mainColorTexId as draw target
        if (needBlur && blurRadius > 0.1f) {
            blurredWorldTexId = blurProcessor.process(mainColorTexId, fbW, fbH, blurRadius);
        } else {
            blurredWorldTexId = mainColorTexId;
        }

        // Bind our draw FBO pointing directly at Minecraft's mainColorTexId
        GL30C.glBindFramebuffer(GL30C.GL_FRAMEBUFFER, targetFbo);
        GL30C.glFramebufferTexture2D(GL30C.GL_FRAMEBUFFER, GL30C.GL_COLOR_ATTACHMENT0, GL11C.GL_TEXTURE_2D, mainColorTexId, 0);

        GL11C.glViewport(0, 0, fbW, fbH);
        GL11C.glDisable(GL11C.GL_DEPTH_TEST);
        GL11C.glDepthMask(false);
        GL11C.glDisable(GL11C.GL_CULL_FACE);
        GL11C.glDisable(GL11C.GL_SCISSOR_TEST);
        GL11C.glColorMask(true, true, true, true);

        GL11C.glEnable(GL11C.GL_BLEND);
        GL14C.glBlendFuncSeparate(
                GL11C.GL_SRC_ALPHA, GL11C.GL_ONE_MINUS_SRC_ALPHA,
                GL11C.GL_ONE, GL11C.GL_ONE_MINUS_SRC_ALPHA
        );

        scissorStack.clear();
        activeBatch = BatchMode.NONE;
        batchQuadCount = 0;
        currentTexId = 0;
        return true;
    }

    public void endFrame() {
        flush();
        while (!scissorStack.isEmpty()) {
            scissorStack.pop();
        }
        // Detach texture from our lightweight FBO cleanly before restoring state
        GL30C.glBindFramebuffer(GL30C.GL_FRAMEBUFFER, targetFbo);
        GL30C.glFramebufferTexture2D(GL30C.GL_FRAMEBUFFER, GL30C.GL_COLOR_ATTACHMENT0, GL11C.GL_TEXTURE_2D, 0, 0);
        restoreGlState();
    }

    private void saveGlState() {
        prevReadFbo = GL11C.glGetInteger(GL30C.GL_READ_FRAMEBUFFER_BINDING);
        prevDrawFbo = GL11C.glGetInteger(GL30C.GL_DRAW_FRAMEBUFFER_BINDING);
        prevProgram = GL11C.glGetInteger(GL20C.GL_CURRENT_PROGRAM);
        prevVao = GL11C.glGetInteger(GL30C.GL_VERTEX_ARRAY_BINDING);
        prevArrayBuf = GL11C.glGetInteger(GL15C.GL_ARRAY_BUFFER_BINDING);
        prevElemBuf = prevVao != 0 ? GL11C.glGetInteger(GL15C.GL_ELEMENT_ARRAY_BUFFER_BINDING) : 0;
        prevPixelUnpackBuf = GL11C.glGetInteger(GL21C.GL_PIXEL_UNPACK_BUFFER_BINDING);
        prevUnpackAlign = GL11C.glGetInteger(GL11C.GL_UNPACK_ALIGNMENT);
        prevUnpackRowLen = GL11C.glGetInteger(GL12C.GL_UNPACK_ROW_LENGTH);
        prevUnpackSkipPixels = GL11C.glGetInteger(GL12C.GL_UNPACK_SKIP_PIXELS);
        prevUnpackSkipRows = GL11C.glGetInteger(GL12C.GL_UNPACK_SKIP_ROWS);
        prevActiveTex = GL11C.glGetInteger(GL13C.GL_ACTIVE_TEXTURE);

        GL13C.glActiveTexture(GL13C.GL_TEXTURE0);
        prevTex0 = GL11C.glGetInteger(GL11C.GL_TEXTURE_BINDING_2D);
        prevSampler0 = GL11C.glGetInteger(GL33C.GL_SAMPLER_BINDING);

        GL13C.glActiveTexture(GL13C.GL_TEXTURE1);
        prevTex1 = GL11C.glGetInteger(GL11C.GL_TEXTURE_BINDING_2D);
        prevSampler1 = GL11C.glGetInteger(GL33C.GL_SAMPLER_BINDING);

        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer ib = stack.mallocInt(4);
            GL11C.glGetIntegerv(GL11C.GL_VIEWPORT, ib);
            for (int i = 0; i < 4; i++) prevViewport[i] = ib.get(i);

            ib.clear();
            GL11C.glGetIntegerv(GL11C.GL_SCISSOR_BOX, ib);
            for (int i = 0; i < 4; i++) prevScissorBox[i] = ib.get(i);

            ByteBuffer cm = stack.malloc(4);
            GL11C.glGetBooleanv(GL11C.GL_COLOR_WRITEMASK, cm);
            for (int i = 0; i < 4; i++) prevColorMask[i] = cm.get(i) != 0;
        }

        prevBlend = GL11C.glIsEnabled(GL11C.GL_BLEND);
        prevScissor = GL11C.glIsEnabled(GL11C.GL_SCISSOR_TEST);
        prevDepth = GL11C.glIsEnabled(GL11C.GL_DEPTH_TEST);
        prevCull = GL11C.glIsEnabled(GL11C.GL_CULL_FACE);
        prevDepthMask = GL11C.glGetBoolean(GL11C.GL_DEPTH_WRITEMASK);

        prevSrcRgb = GL11C.glGetInteger(GL14C.GL_BLEND_SRC_RGB);
        prevDstRgb = GL11C.glGetInteger(GL14C.GL_BLEND_DST_RGB);
        prevSrcAlpha = GL11C.glGetInteger(GL14C.GL_BLEND_SRC_ALPHA);
        prevDstAlpha = GL11C.glGetInteger(GL14C.GL_BLEND_DST_ALPHA);
    }

    private void restoreGlState() {
        GL33C.glBindSampler(0, prevSampler0);
        GL33C.glBindSampler(1, prevSampler1);

        GlStateManager._activeTexture(GL13C.GL_TEXTURE1);
        GlStateManager._bindTexture(prevTex1);
        GlStateManager._activeTexture(GL13C.GL_TEXTURE0);
        GlStateManager._bindTexture(prevTex0);
        GlStateManager._activeTexture(prevActiveTex);

        GlStateManager._glBindVertexArray(prevVao);
        GlStateManager._glBindBuffer(GL15C.GL_ARRAY_BUFFER, prevArrayBuf);
        if (prevVao != 0) {
            GlStateManager._glBindBuffer(GL15C.GL_ELEMENT_ARRAY_BUFFER, prevElemBuf);
        }
        GlStateManager._glBindBuffer(GL21C.GL_PIXEL_UNPACK_BUFFER, prevPixelUnpackBuf);
        GlStateManager._pixelStore(GL11C.GL_UNPACK_ALIGNMENT, prevUnpackAlign);
        GlStateManager._pixelStore(GL12C.GL_UNPACK_ROW_LENGTH, prevUnpackRowLen);
        GlStateManager._pixelStore(GL12C.GL_UNPACK_SKIP_PIXELS, prevUnpackSkipPixels);
        GlStateManager._pixelStore(GL12C.GL_UNPACK_SKIP_ROWS, prevUnpackSkipRows);
        GlStateManager._glUseProgram(prevProgram);

        GlStateManager._glBindFramebuffer(GL30C.GL_READ_FRAMEBUFFER, prevReadFbo);
        GlStateManager._glBindFramebuffer(GL30C.GL_DRAW_FRAMEBUFFER, prevDrawFbo);
        GL30C.glBindFramebuffer(GL30C.GL_READ_FRAMEBUFFER, prevReadFbo);
        GL30C.glBindFramebuffer(GL30C.GL_DRAW_FRAMEBUFFER, prevDrawFbo);

        GlStateManager._viewport(prevViewport[0], prevViewport[1], prevViewport[2], prevViewport[3]);
        GlStateManager._scissorBox(prevScissorBox[0], prevScissorBox[1], prevScissorBox[2], prevScissorBox[3]);
        if (prevScissor) {
            GL11C.glEnable(GL11C.GL_SCISSOR_TEST);
        } else {
            GL11C.glDisable(GL11C.GL_SCISSOR_TEST);
        }

        GlStateManager._colorMask(prevColorMask[0], prevColorMask[1], prevColorMask[2], prevColorMask[3]);
        GlStateManager._depthMask(prevDepthMask);
        if (prevDepth) GL11C.glEnable(GL11C.GL_DEPTH_TEST); else GL11C.glDisable(GL11C.GL_DEPTH_TEST);
        if (prevCull) GL11C.glEnable(GL11C.GL_CULL_FACE); else GL11C.glDisable(GL11C.GL_CULL_FACE);
        if (prevBlend) GL11C.glEnable(GL11C.GL_BLEND); else GL11C.glDisable(GL11C.GL_BLEND);
        GlStateManager._blendFuncSeparate(prevSrcRgb, prevDstRgb, prevSrcAlpha, prevDstAlpha);
    }

    public void flush() {
        if (batchQuadCount == 0 || activeBatch == BatchMode.NONE) {
            activeBatch = BatchMode.NONE;
            batchQuadCount = 0;
            return;
        }

        if (activeBatch == BatchMode.SDF) {
            sdfBuffer.flip();
            sdfShader.bind();
            sdfShader.setVec2("uScreenSize", screenW, screenH);
            sdfShader.setFloat("uPixelRatio", pixelRatio);
            sdfShader.setInt("uBlurTex", 0);

            GL13C.glActiveTexture(GL13C.GL_TEXTURE0);
            GL11C.glBindTexture(GL11C.GL_TEXTURE_2D, blurredWorldTexId);

            GL30C.glBindVertexArray(sdfVao);
            GL15C.glBindBuffer(GL15C.GL_ARRAY_BUFFER, sdfVbo);
            GL15C.glBufferSubData(GL15C.GL_ARRAY_BUFFER, 0L, sdfBuffer);
            GL11C.glDrawElements(GL11C.GL_TRIANGLES, batchQuadCount * 6, GL11C.GL_UNSIGNED_INT, 0L);
            sdfBuffer.clear();
        } else if (activeBatch == BatchMode.TEX) {
            texBuffer.flip();
            texShader.bind();
            texShader.setVec2("uScreenSize", screenW, screenH);
            texShader.setInt("uTex", 0);

            GL13C.glActiveTexture(GL13C.GL_TEXTURE0);
            GL11C.glBindTexture(GL11C.GL_TEXTURE_2D, currentTexId);

            GL30C.glBindVertexArray(texVao);
            GL15C.glBindBuffer(GL15C.GL_ARRAY_BUFFER, texVbo);
            GL15C.glBufferSubData(GL15C.GL_ARRAY_BUFFER, 0L, texBuffer);
            GL11C.glDrawElements(GL11C.GL_TRIANGLES, batchQuadCount * 6, GL11C.GL_UNSIGNED_INT, 0L);
            texBuffer.clear();
        }

        batchQuadCount = 0;
        activeBatch = BatchMode.NONE;
    }

    private void ensureSdfBatch() {
        if (activeBatch != BatchMode.SDF || batchQuadCount >= MAX_QUADS - 1) {
            flush();
            activeBatch = BatchMode.SDF;
            sdfBuffer.clear();
        }
    }

    private void ensureTexBatch(int texId) {
        if (activeBatch != BatchMode.TEX || currentTexId != texId || batchQuadCount >= MAX_QUADS - 1) {
            flush();
            activeBatch = BatchMode.TEX;
            currentTexId = texId;
            texBuffer.clear();
        }
    }

    // ==================== SCISSOR STACK ====================

    public void pushScissor(float x, float y, float w, float h) {
        flush();
        ScissorRect next = new ScissorRect(x, y, Math.max(0.0f, w), Math.max(0.0f, h));
        if (!scissorStack.isEmpty()) {
            ScissorRect cur = scissorStack.peek();
            float nx0 = Math.max(cur.x, next.x);
            float ny0 = Math.max(cur.y, next.y);
            float nx1 = Math.min(cur.x + cur.w, next.x + next.w);
            float ny1 = Math.min(cur.y + cur.h, next.y + next.h);
            next = new ScissorRect(nx0, ny0, Math.max(0.0f, nx1 - nx0), Math.max(0.0f, ny1 - ny0));
        }
        scissorStack.push(next);
        applyScissor(next);
    }

    public void popScissor() {
        flush();
        if (!scissorStack.isEmpty()) {
            scissorStack.pop();
        }
        if (scissorStack.isEmpty()) {
            GL11C.glDisable(GL11C.GL_SCISSOR_TEST);
        } else {
            applyScissor(scissorStack.peek());
        }
    }

    private void applyScissor(ScissorRect r) {
        int sx = Math.round(r.x * pixelRatio);
        int sy = Math.round((screenH - (r.y + r.h)) * pixelRatio);
        int sw = Math.max(0, Math.round(r.w * pixelRatio));
        int sh = Math.max(0, Math.round(r.h * pixelRatio));
        GL11C.glEnable(GL11C.GL_SCISSOR_TEST);
        GL11C.glScissor(sx, sy, sw, sh);
    }

    // ==================== SDF PRIMITIVES ====================

    private void putSdfVert(
            float px, float py, float lx, float ly,
            float rw, float rh,
            float rTL, float rTR, float rBR, float rBL,
            float c1r, float c1g, float c1b, float c1a,
            float c2r, float c2g, float c2b, float c2a,
            float p0, float p1, float p2, float p3
    ) {
        sdfBuffer.put(px).put(py)
                 .put(lx).put(ly)
                 .put(rw).put(rh)
                 .put(rTL).put(rTR).put(rBR).put(rBL)
                 .put(c1r).put(c1g).put(c1b).put(c1a)
                 .put(c2r).put(c2g).put(c2b).put(c2a)
                 .put(p0).put(p1).put(p2).put(p3);
    }

    private void emitSdfQuad(
            float qx0, float qy0, float qx1, float qy1,
            float lx0, float ly0, float lx1, float ly1,
            float rw, float rh,
            float rTL, float rTR, float rBR, float rBL,
            float c1r, float c1g, float c1b, float c1a,
            float c2r, float c2g, float c2b, float c2a,
            float p0, float p1, float p2, float p3
    ) {
        ensureSdfBatch();
        putSdfVert(qx0, qy0, lx0, ly0, rw, rh, rTL, rTR, rBR, rBL, c1r, c1g, c1b, c1a, c2r, c2g, c2b, c2a, p0, p1, p2, p3);
        putSdfVert(qx1, qy0, lx1, ly0, rw, rh, rTL, rTR, rBR, rBL, c1r, c1g, c1b, c1a, c2r, c2g, c2b, c2a, p0, p1, p2, p3);
        putSdfVert(qx1, qy1, lx1, ly1, rw, rh, rTL, rTR, rBR, rBL, c1r, c1g, c1b, c1a, c2r, c2g, c2b, c2a, p0, p1, p2, p3);
        putSdfVert(qx0, qy1, lx0, ly1, rw, rh, rTL, rTR, rBR, rBL, c1r, c1g, c1b, c1a, c2r, c2g, c2b, c2a, p0, p1, p2, p3);
        batchQuadCount++;
    }

    public void drawRoundedRect(float x, float y, float w, float h, float radius, int fillColor) {
        drawRoundedRectRadii(x, y, w, h, radius, radius, radius, radius, fillColor, 0, 0.0f);
    }

    public void drawRoundedRectBorder(float x, float y, float w, float h, float radius, int fillColor, int borderColor, float borderWidth) {
        drawRoundedRectRadii(x, y, w, h, radius, radius, radius, radius, fillColor, borderColor, borderWidth);
    }

    public void drawRoundedRectRadii(
            float x, float y, float w, float h,
            float rTL, float rTR, float rBR, float rBL,
            int fillColor, int borderColor, float borderWidth
    ) {
        if (w <= 0.0f || h <= 0.0f) return;
        float pad = 1.0f;
        emitSdfQuad(
                x - pad, y - pad, x + w + pad, y + h + pad,
                -pad, -pad, w + pad, h + pad,
                w, h,
                rTL, rTR, rBR, rBL,
                ColorUtil.redF(fillColor), ColorUtil.greenF(fillColor), ColorUtil.blueF(fillColor), ColorUtil.alphaF(fillColor),
                ColorUtil.redF(borderColor), ColorUtil.greenF(borderColor), ColorUtil.blueF(borderColor), ColorUtil.alphaF(borderColor),
                0.0f, borderWidth, 0.0f, 0.0f
        );
    }

    public void drawFrostedRect(
            float x, float y, float w, float h,
            float rTL, float rTR, float rBR, float rBL,
            int glassTintColor, int borderColor, float borderWidth, boolean blurActive, float topSheen
    ) {
        if (w <= 0.0f || h <= 0.0f) return;
        if (!blurActive) {
            drawRoundedRectRadii(x, y, w, h, rTL, rTR, rBR, rBL, glassTintColor, borderColor, borderWidth);
            return;
        }
        float pad = 1.0f;
        emitSdfQuad(
                x - pad, y - pad, x + w + pad, y + h + pad,
                -pad, -pad, w + pad, h + pad,
                w, h,
                rTL, rTR, rBR, rBL,
                ColorUtil.redF(glassTintColor), ColorUtil.greenF(glassTintColor), ColorUtil.blueF(glassTintColor), ColorUtil.alphaF(glassTintColor),
                ColorUtil.redF(borderColor), ColorUtil.greenF(borderColor), ColorUtil.blueF(borderColor), ColorUtil.alphaF(borderColor),
                1.0f, borderWidth, 0.96f, topSheen
        );
    }

    /**
     * Analytical Gaussian error-function soft drop shadow.
     * Expands quad generously by blur*1.8 + spread + offsetY so it NEVER clips boxy edges,
     * and cuts out the translucent panel interior when cutoutInterior is true so frosted glass stays crystal-clear.
     */
    public void drawSoftShadow(
            float x, float y, float w, float h,
            float rTL, float rTR, float rBR, float rBL,
            float blurRadius, float spread, float offsetY,
            int shadowColor, boolean cutoutInterior
    ) {
        if (w <= 0.0f || h <= 0.0f || ColorUtil.alpha(shadowColor) <= 1 || blurRadius <= 0.2f) {
            return;
        }
        float padX = blurRadius * 1.75f + Math.max(0.0f, spread) + 4.0f;
        float padTop = blurRadius * 1.75f + Math.max(0.0f, spread) + Math.max(0.0f, -offsetY) + 4.0f;
        float padBot = blurRadius * 1.75f + Math.max(0.0f, spread) + Math.max(0.0f, offsetY) + 4.0f;

        emitSdfQuad(
                x - padX, y - padTop, x + w + padX, y + h + padBot,
                -padX, -padTop, w + padX, h + padBot,
                w, h,
                rTL, rTR, rBR, rBL,
                ColorUtil.redF(shadowColor), ColorUtil.greenF(shadowColor), ColorUtil.blueF(shadowColor), ColorUtil.alphaF(shadowColor),
                offsetY, 0.0f, 0.0f, 0.0f,
                2.0f, blurRadius, spread, cutoutInterior ? 1.0f : 0.0f
        );
    }

    /**
     * Renders the signature toned header with live GLSL unfilled neon wave filaments.
     */
    public void drawWaveHeader(
            float x, float y, float w, float h,
            float rTL, float rTR, float rBR, float rBL,
            int headerTintColor, int accent1, int accent2,
            float intensity, float speed, int strands, float harmonics, float shimmer, float seed
    ) {
        if (w <= 0.0f || h <= 0.0f) return;
        flush();

        waveBuffer.clear();
        waveBuffer.put(x).put(y).put(0.0f).put(0.0f);
        waveBuffer.put(x + w).put(y).put(1.0f).put(0.0f);
        waveBuffer.put(x + w).put(y + h).put(1.0f).put(1.0f);
        waveBuffer.put(x).put(y + h).put(0.0f).put(1.0f);
        waveBuffer.flip();

        waveShader.bind();
        waveShader.setVec2("uScreenSize", screenW, screenH);
        waveShader.setVec2("uRectSize", w, h);
        waveShader.setVec4("uRadii", rTL, rTR, rBR, rBL);
        waveShader.setVec4("uHeaderTint",
                ColorUtil.redF(headerTintColor), ColorUtil.greenF(headerTintColor),
                ColorUtil.blueF(headerTintColor), ColorUtil.alphaF(headerTintColor));
        waveShader.setVec4("uAccent1",
                ColorUtil.redF(accent1), ColorUtil.greenF(accent1),
                ColorUtil.blueF(accent1), 1.0f);
        waveShader.setVec4("uAccent2",
                ColorUtil.redF(accent2), ColorUtil.greenF(accent2),
                ColorUtil.blueF(accent2), 1.0f);
        waveShader.setFloat("uTime", timeSeconds);
        waveShader.setFloat("uPixelRatio", pixelRatio);
        waveShader.setFloat("uIntensity", intensity);
        waveShader.setFloat("uSpeed", speed);
        waveShader.setFloat("uStrands", strands);
        waveShader.setFloat("uHarmonics", harmonics);
        waveShader.setFloat("uShimmer", shimmer);
        waveShader.setFloat("uSeed", seed);

        GL30C.glBindVertexArray(waveVao);
        GL15C.glBindBuffer(GL15C.GL_ARRAY_BUFFER, waveVbo);
        GL15C.glBufferSubData(GL15C.GL_ARRAY_BUFFER, 0L, waveBuffer);
        GL11C.glDrawElements(GL11C.GL_TRIANGLES, 6, GL11C.GL_UNSIGNED_INT, 0L);
    }

    /**
     * Unified helper for Aquamarine's signature panel aesthetic:
     * 1) Analytical soft drop shadow with interior cutout
     * 2) Frosted blurred glass body (no grain/noise)
     * 3) Slightly deeper-toned header strip with live GLSL neon waves (no fill)
     * 4) Crisp 1px perimeter hairline
     */
    public void drawStyledPanel(
            float x, float y, float w, float h,
            float headerHeight, float radius,
            ClientTheme theme, VisualStyleSettings style,
            boolean enableHeaderWaves, float waveIntensityScale, float waveSeed
    ) {
        if (style.shadowEnabled) {
            drawSoftShadow(
                    x, y, w, h,
                    radius, radius, radius, radius,
                    style.shadowBlur, style.shadowSpread, style.shadowOffsetY,
                    style.resolveShadowColor(theme),
                    true
            );
        }

        int glassCol = ColorUtil.withAlphaF(theme.surfaceBase(), style.glassOpacity);
        int borderCol = ColorUtil.withAlphaF(
                theme.isLight() ? ColorUtil.rgb(15, 23, 32) : ColorUtil.rgb(255, 255, 255),
                style.borderOpacity
        );

        drawFrostedRect(
                x, y, w, h,
                radius, radius, radius, radius,
                glassCol, 0, 0.0f,
                style.blurEnabled, theme.isLight() ? 0.03f : 0.014f
        );

        if (headerHeight > 0.5f) {
            float headerAlpha = Math.min(0.88f, style.headerToneExtra + (theme.isLight() ? 0.24f : 0.22f));
            int headerTint = ColorUtil.withAlphaF(theme.headerTone(), headerAlpha);
            float bottomR = headerHeight >= h - 0.5f ? radius : 0.0f;

            if (enableHeaderWaves && style.wavesEnabled) {
                drawWaveHeader(
                        x, y, w, Math.min(headerHeight, h),
                        radius, radius, bottomR, bottomR,
                        headerTint, theme.accent1(), theme.accent2(),
                        style.waveIntensity * waveIntensityScale,
                        style.waveSpeed,
                        style.waveStrands,
                        style.waveHarmonics,
                        style.waveShimmer,
                        waveSeed
                );
            } else {
                drawRoundedRectRadii(
                        x, y, w, Math.min(headerHeight, h),
                        radius, radius, bottomR, bottomR,
                        headerTint, 0, 0.0f
                );
                if (headerHeight < h - 1.0f) {
                    drawRoundedRect(x + 1.0f, y + headerHeight - 0.75f, w - 2.0f, 0.75f, 0.0f, borderCol);
                }
            }
        }

        // Crisp continuous 1px perimeter hairline over panel + header
        drawRoundedRectRadii(
                x, y, w, h,
                radius, radius, radius, radius,
                0x00000000, borderCol, 1.0f
        );
    }

    /**
     * Radial halo + luminous rim glow specifically for the circular icon buttons in the bottom dock.
     */
    public void drawCircleGlow(float cx, float cy, float radius, float glowReach, int glowColor, int rimColor, float rimStrength) {
        if (glowReach <= 0.5f || (ColorUtil.alpha(glowColor) <= 1 && ColorUtil.alpha(rimColor) <= 1)) {
            return;
        }
        float fullHalf = radius + glowReach + 2.0f;
        float size = radius * 2.0f;
        emitSdfQuad(
                cx - fullHalf, cy - fullHalf, cx + fullHalf, cy + fullHalf,
                radius - fullHalf, radius - fullHalf, radius + fullHalf, radius + fullHalf,
                size, size,
                radius, radius, radius, radius,
                ColorUtil.redF(glowColor), ColorUtil.greenF(glowColor), ColorUtil.blueF(glowColor), ColorUtil.alphaF(glowColor),
                ColorUtil.redF(rimColor), ColorUtil.greenF(rimColor), ColorUtil.blueF(rimColor), ColorUtil.alphaF(rimColor),
                3.0f, radius, glowReach, rimStrength
        );
    }

    public void drawCircle(float cx, float cy, float radius, int fillColor) {
        drawCircleRing(cx, cy, radius, fillColor, 0, 0.0f);
    }

    public void drawCircleRing(float cx, float cy, float radius, int fillColor, int ringColor, float ringWidth) {
        if (radius <= 0.0f) return;
        float pad = 1.0f;
        float size = radius * 2.0f;
        emitSdfQuad(
                cx - radius - pad, cy - radius - pad, cx + radius + pad, cy + radius + pad,
                -pad, -pad, size + pad, size + pad,
                size, size,
                radius, radius, radius, radius,
                ColorUtil.redF(fillColor), ColorUtil.greenF(fillColor), ColorUtil.blueF(fillColor), ColorUtil.alphaF(fillColor),
                ColorUtil.redF(ringColor), ColorUtil.greenF(ringColor), ColorUtil.blueF(ringColor), ColorUtil.alphaF(ringColor),
                4.0f, ringWidth, 0.0f, 0.0f
        );
    }

    /**
     * Draws the 6-dot right-triangle corner resize grip in the bottom-right corner of ClickGUI.
     */
    public void drawTriangularResizeGrip(float rightX, float bottomY, int baseColor, int activeColor, float hoverProgress) {
        float spacing = 4.5f;
        float baseOffset = 7.5f;
        int col = ColorUtil.lerp(baseColor, activeColor, hoverProgress);
        float dotR = 1.15f + 0.25f * hoverProgress;

        for (int row = 0; row < 3; row++) {
            for (int c = 2 - row; c < 3; c++) {
                float dx = rightX - baseOffset - (2 - c) * spacing;
                float dy = bottomY - baseOffset - (2 - row) * spacing;
                drawCircle(dx, dy, dotR, col);
            }
        }
    }

    // ==================== TEXTURED / ICON / FONT / PICKER PRIMITIVES ====================

    private void emitTexQuad(
            int texId,
            float x0, float y0, float x1, float y1,
            float u0, float v0, float u1, float v1,
            int argbColor, float mode, float param
    ) {
        ensureTexBatch(texId);
        float r = ColorUtil.redF(argbColor);
        float g = ColorUtil.greenF(argbColor);
        float b = ColorUtil.blueF(argbColor);
        float a = ColorUtil.alphaF(argbColor);

        texBuffer.put(x0).put(y0).put(u0).put(v0).put(r).put(g).put(b).put(a).put(mode).put(param);
        texBuffer.put(x1).put(y0).put(u1).put(v0).put(r).put(g).put(b).put(a).put(mode).put(param);
        texBuffer.put(x1).put(y1).put(u1).put(v1).put(r).put(g).put(b).put(a).put(mode).put(param);
        texBuffer.put(x0).put(y1).put(u0).put(v1).put(r).put(g).put(b).put(a).put(mode).put(param);
        batchQuadCount++;
    }

    public void drawLogo(float x, float y, float size, int tintColor) {
        int tex = spriteAtlas.logoTextureId();
        if (tex <= 0 || size <= 0.0f) return;
        emitTexQuad(tex, x, y, x + size, y + size, 0.0f, 0.0f, 1.0f, 1.0f, tintColor, 1.0f, 0.0f);
    }

    public void drawIcon(SpriteAtlas.Icon icon, float x, float y, float size, int tintColor) {
        int tex = spriteAtlas.iconsTextureId();
        if (tex <= 0 || icon == null || size <= 0.0f) return;
        emitTexQuad(
                tex,
                x, y, x + size, y + size,
                spriteAtlas.u0(icon), spriteAtlas.v0(icon),
                spriteAtlas.u1(icon), spriteAtlas.v1(icon),
                tintColor, 1.0f, 0.0f
        );
    }

    public void drawHsbField(float x, float y, float w, float h, float hue01, float alpha01) {
        emitTexQuad(spriteAtlas.logoTextureId(), x, y, x + w, y + h, 0.0f, 0.0f, 1.0f, 1.0f,
                ColorUtil.withAlphaF(0xFFFFFFFF, alpha01), 2.0f, hue01);
    }

    public void drawHueBar(float x, float y, float w, float h, float alpha01) {
        emitTexQuad(spriteAtlas.logoTextureId(), x, y, x + w, y + h, 0.0f, 0.0f, 1.0f, 1.0f,
                ColorUtil.withAlphaF(0xFFFFFFFF, alpha01), 3.0f, 0.0f);
    }

    public void drawAlphaBar(float x, float y, float w, float h, int rgbColor, float panelAlpha) {
        emitTexQuad(spriteAtlas.logoTextureId(), x, y, x + w, y + h, 0.0f, 0.0f, 1.0f, 1.0f,
                ColorUtil.withAlphaF(rgbColor, panelAlpha), 4.0f, 0.0f);
    }

    public float drawText(FontAtlas font, String text, float x, float y, float size, int color) {
        if (font == null || text == null || text.isEmpty() || ColorUtil.alpha(color) <= 1) {
            return 0.0f;
        }
        int tex = font.textureId();
        if (tex <= 0) {
            return 0.0f;
        }
        float effectiveSize = Math.max(8.0f, size + fontManager.getSizeOffset());
        float scale = font.scaleForSize(effectiveSize);
        float penX = x;
        float baselineY = y + font.ascent(effectiveSize);

        int len = text.length();
        for (int i = 0; i < len; ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            FontAtlas.Glyph g = font.glyph(cp);
            if (g == null) {
                continue;
            }
            if (cp != ' ' && cp != '\t') {
                float gx0 = penX + g.xOff0() * scale;
                float gy0 = baselineY + g.yOff0() * scale;
                float gx1 = penX + g.xOff1() * scale;
                float gy1 = baselineY + g.yOff1() * scale;
                emitTexQuad(tex, gx0, gy0, gx1, gy1, g.u0(), g.v0(), g.u1(), g.v1(), color, 0.0f, 0.90f);
            }
            penX += g.xAdvance() * scale;
        }
        return penX - x;
    }

    public float measureText(FontAtlas font, String text, float size) {
        if (font == null || text == null || text.isEmpty()) {
            return 0.0f;
        }
        return font.measureWidth(text, Math.max(8.0f, size + fontManager.getSizeOffset()));
    }

    public float fontHeight(FontAtlas font, float size) {
        if (font == null) return size;
        return font.lineHeight(Math.max(8.0f, size + fontManager.getSizeOffset()));
    }

    public void drawCenteredText(FontAtlas font, String text, float centerX, float y, float size, int color) {
        float w = measureText(font, text, size);
        drawText(font, text, centerX - w * 0.5f, y, size, color);
    }

    public void drawRightText(FontAtlas font, String text, float rightX, float y, float size, int color) {
        float w = measureText(font, text, size);
        drawText(font, text, rightX - w, y, size, color);
    }

    public float drawTruncatedText(FontAtlas font, String text, float x, float y, float size, float maxWidth, int color) {
        if (font == null || text == null || text.isEmpty()) return 0.0f;
        float effectiveSize = Math.max(8.0f, size + fontManager.getSizeOffset());
        String clipped = font.ellipsize(text, effectiveSize, maxWidth);
        return drawText(font, clipped, x, y, size, color);
    }

    @Override
    public void close() {
        if (targetFbo != 0) GL30C.glDeleteFramebuffers(targetFbo);
        if (sdfVao != 0) GL30C.glDeleteVertexArrays(sdfVao);
        if (sdfVbo != 0) GL15C.glDeleteBuffers(sdfVbo);
        if (texVao != 0) GL30C.glDeleteVertexArrays(texVao);
        if (texVbo != 0) GL15C.glDeleteBuffers(texVbo);
        if (waveVao != 0) GL30C.glDeleteVertexArrays(waveVao);
        if (waveVbo != 0) GL15C.glDeleteBuffers(waveVbo);
        if (sharedEbo != 0) GL15C.glDeleteBuffers(sharedEbo);

        if (sdfBuffer != null) MemoryUtil.memFree(sdfBuffer);
        if (texBuffer != null) MemoryUtil.memFree(texBuffer);
        if (waveBuffer != null) MemoryUtil.memFree(waveBuffer);

        if (sdfShader != null) sdfShader.close();
        if (texShader != null) texShader.close();
        if (waveShader != null) waveShader.close();

        blurProcessor.close();
        fontManager.close();
        spriteAtlas.close();
        initialized = false;
    }
}
