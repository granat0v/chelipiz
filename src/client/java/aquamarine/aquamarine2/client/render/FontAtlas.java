package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.Aquamarine2;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL12C;
import org.lwjgl.opengl.GL30C;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTTPackContext;
import org.lwjgl.stb.STBTTPackedchar;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

/**
 * Native STBTruetype 2x2-oversampled HiDPI glyph atlas supporting full Latin + Russian Cyrillic + UI symbols.
 * Bakes glyphs at the exact physical framebuffer pixel scale for razor-sharp rendering at any GUI scale.
 */
public final class FontAtlas implements AutoCloseable {
    public record Glyph(
            float u0, float v0, float u1, float v1,
            float xOff0, float yOff0, float xOff1, float yOff1,
            float xAdvance
    ) {}

    private static final int[][] UNICODE_RANGES = {
            {0x0020, 0x00DF}, // Basic Latin + Latin-1 Supplement (0x0020..0x00FE, includes °, ·, «, »)
            {0x0400, 0x0100}, // Full Cyrillic block (U+0400..U+04FF, includes А-Я, а-я, Ё, ё)
            {0x2010, 0x0030}, // General Punctuation (–, —, ‘, ’, “, ”, •, …, ‹, ›)
            {0x2190, 0x0060}, // Arrows (←, ↑, →, ↓, ↔)
            {0x2200, 0x0070}  // Mathematical symbols (×, ±, ≈, ≠, ≤, ≥)
    };

    private final String resourcePath;
    private ByteBuffer ttfBytes;
    private STBTTFontinfo fontInfo;

    private int textureId = 0;
    private float bakedPixelScale = -1.0f;
    private float baseRefSize = 18.0f;
    private float ascentGui = 14.0f;
    private float lineHeightGui = 18.0f;

    private final Int2ObjectOpenHashMap<Glyph> glyphMap = new Int2ObjectOpenHashMap<>(512);
    private Glyph fallbackGlyph;

    public FontAtlas(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    private void loadFontDataIfNeeded() {
        if (ttfBytes != null) {
            return;
        }
        try (InputStream in = FontAtlas.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalStateException("Missing font resource: " + resourcePath);
            }
            byte[] bytes = in.readAllBytes();
            ttfBytes = MemoryUtil.memAlloc(bytes.length);
            ttfBytes.put(bytes).flip();

            fontInfo = STBTTFontinfo.malloc();
            if (!STBTruetype.stbtt_InitFont(fontInfo, ttfBytes)) {
                throw new IllegalStateException("Failed to initialize TTF font: " + resourcePath);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed loading font: " + resourcePath, e);
        }
    }

    public void ensureBaked(float pixelRatio) {
        float clampedScale = Math.max(1.0f, Math.min(4.5f, Math.round(pixelRatio * 4.0f) / 4.0f));
        if (textureId != 0 && Math.abs(clampedScale - bakedPixelScale) < 0.05f) {
            return;
        }
        loadFontDataIfNeeded();
        rebuildAtlas(clampedScale);
    }

    private void rebuildAtlas(float pixelRatio) {
        if (textureId != 0) {
            GL11C.glDeleteTextures(textureId);
            textureId = 0;
        }
        glyphMap.clear();
        bakedPixelScale = pixelRatio;

        // Bake at high reference size (22 GUI px * physical pixelRatio) so all UI sizes (10..24px) are ultra-sharp
        baseRefSize = 22.0f;
        float bakePixelHeight = baseRefSize * pixelRatio;

        int atlasW = pixelRatio > 2.2f ? 2048 : 1024;
        int atlasH = pixelRatio > 2.2f ? 2048 : 1024;

        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer pAscent = stack.mallocInt(1);
            IntBuffer pDescent = stack.mallocInt(1);
            IntBuffer pLineGap = stack.mallocInt(1);
            STBTruetype.stbtt_GetFontVMetrics(fontInfo, pAscent, pDescent, pLineGap);
            float fontScale = STBTruetype.stbtt_ScaleForPixelHeight(fontInfo, bakePixelHeight);
            ascentGui = (pAscent.get(0) * fontScale) / pixelRatio;
            lineHeightGui = ((pAscent.get(0) - pDescent.get(0) + pLineGap.get(0)) * fontScale) / pixelRatio;
        }

        ByteBuffer bitmap = MemoryUtil.memCalloc(atlasW * atlasH);
        STBTTPackContext spc = STBTTPackContext.malloc();
        try {
            if (!STBTruetype.stbtt_PackBegin(spc, bitmap, atlasW, atlasH, 0, 2, 0L)) {
                Aquamarine2.LOGGER.error("stbtt_PackBegin failed for {}", resourcePath);
                return;
            }
            STBTruetype.stbtt_PackSetOversampling(spc, 2, 2);

            float invW = 1.0f / atlasW;
            float invH = 1.0f / atlasH;
            float invRatio = 1.0f / pixelRatio;

            for (int[] range : UNICODE_RANGES) {
                int firstCp = range[0];
                int count = range[1];
                STBTTPackedchar.Buffer charBuf = STBTTPackedchar.calloc(count);
                try {
                    STBTruetype.stbtt_PackFontRange(spc, ttfBytes, 0, bakePixelHeight, firstCp, charBuf);
                    for (int i = 0; i < count; i++) {
                        STBTTPackedchar pc = charBuf.get(i);
                        float xadv = pc.xadvance() * invRatio;
                        if (xadv <= 0.0001f && pc.x0() == pc.x1()) {
                            continue;
                        }
                        Glyph g = new Glyph(
                                pc.x0() * invW,
                                pc.y0() * invH,
                                pc.x1() * invW,
                                pc.y1() * invH,
                                pc.xoff() * invRatio,
                                pc.yoff() * invRatio,
                                pc.xoff2() * invRatio,
                                pc.yoff2() * invRatio,
                                xadv
                        );
                        glyphMap.put(firstCp + i, g);
                    }
                } finally {
                    charBuf.free();
                }
            }
            STBTruetype.stbtt_PackEnd(spc);

            fallbackGlyph = glyphMap.getOrDefault((int) '?', glyphMap.get((int) ' '));

            textureId = GL11C.glGenTextures();
            GL11C.glBindTexture(GL11C.GL_TEXTURE_2D, textureId);
            GL11C.glPixelStorei(GL11C.GL_UNPACK_ALIGNMENT, 1);
            GL11C.glTexImage2D(GL11C.GL_TEXTURE_2D, 0, GL30C.GL_R8, atlasW, atlasH, 0, GL11C.GL_RED, GL11C.GL_UNSIGNED_BYTE, bitmap);
            GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_MIN_FILTER, GL11C.GL_LINEAR);
            GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_MAG_FILTER, GL11C.GL_LINEAR);
            GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_WRAP_S, GL12C.GL_CLAMP_TO_EDGE);
            GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_WRAP_T, GL12C.GL_CLAMP_TO_EDGE);
            GL11C.glPixelStorei(GL11C.GL_UNPACK_ALIGNMENT, 4);
        } finally {
            spc.free();
            MemoryUtil.memFree(bitmap);
        }
    }

    public int textureId() {
        return textureId;
    }

    public float scaleForSize(float targetGuiSize) {
        return targetGuiSize / baseRefSize;
    }

    public float ascent(float targetGuiSize) {
        return ascentGui * scaleForSize(targetGuiSize);
    }

    public float lineHeight(float targetGuiSize) {
        return lineHeightGui * scaleForSize(targetGuiSize);
    }

    public Glyph glyph(int codepoint) {
        Glyph g = glyphMap.get(codepoint);
        return g != null ? g : fallbackGlyph;
    }

    public float measureWidth(String text, float size) {
        if (text == null || text.isEmpty()) {
            return 0.0f;
        }
        float scale = scaleForSize(size);
        float w = 0.0f;
        int len = text.length();
        for (int i = 0; i < len; ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            Glyph g = glyph(cp);
            if (g != null) {
                w += g.xAdvance() * scale;
            }
        }
        return w;
    }

    public String ellipsize(String text, float size, float maxWidth) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        if (measureWidth(text, size) <= maxWidth) {
            return text;
        }
        String dots = "…";
        float dotsW = measureWidth(dots, size);
        if (dotsW >= maxWidth) {
            return "";
        }
        float scale = scaleForSize(size);
        float acc = 0.0f;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            Glyph g = glyph(cp);
            float adv = g != null ? g.xAdvance() * scale : 0.0f;
            if (acc + adv + dotsW > maxWidth) {
                break;
            }
            acc += adv;
            sb.appendCodePoint(cp);
            i += Character.charCount(cp);
        }
        return sb.append(dots).toString();
    }

    @Override
    public void close() {
        if (textureId != 0) {
            GL11C.glDeleteTextures(textureId);
            textureId = 0;
        }
        if (fontInfo != null) {
            fontInfo.free();
            fontInfo = null;
        }
        if (ttfBytes != null) {
            MemoryUtil.memFree(ttfBytes);
            ttfBytes = null;
        }
    }
}
