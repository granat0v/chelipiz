package aquamarine.aquamarine2.client.font;

import aquamarine.aquamarine2.client.render.MeshBuilderAq;
import aquamarine.aquamarine2.client.render.TextureAq;
import com.mojang.blaze3d.textures.TextureFormat;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTTPackContext;
import org.lwjgl.stb.STBTTPackedchar;
import org.lwjgl.stb.STBTTPackRange;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

/**
 * One rasterized glyph atlas built with stb_truetype (same proven approach
 * as modern clients). A single channel (R8) texture with linear filtering.
 */
public final class FontAq {
    public static final int ATLAS_SMALL = 1024;
    public static final int ATLAS_LARGE = 2048;

    private final TextureAq texture;
    private final CharData[] chars = new CharData[Character.MAX_VALUE + 1];
    private final int pixelSize;
    private final float scale;
    private final float ascent;
    private final int bucketSize;

    private record CharData(float x0, float y0, float x1, float y1,
                            float u0, float v0, float u1, float v1, float advance) {
    }

    public FontAq(ByteBuffer ttf, int pixelSize, int bucketSize) {
        this.pixelSize = pixelSize;
        this.bucketSize = bucketSize;
        int atlasSize = bucketSize <= 16 ? ATLAS_SMALL : ATLAS_LARGE;

        STBTTFontinfo info = STBTTFontinfo.create();
        if (!STBTruetype.stbtt_InitFont(info, ttf)) {
            throw new IllegalStateException("Failed to initialize font");
        }

        ByteBuffer bitmap = BufferUtils.createByteBuffer(atlasSize * atlasSize);

        STBTTPackedchar.Buffer basicLatin = STBTTPackedchar.create(95);
        STBTTPackedchar.Buffer latinSup = STBTTPackedchar.create(96);
        STBTTPackedchar.Buffer punctuation = STBTTPackedchar.create(16);
        STBTTPackedchar.Buffer cyrillic = STBTTPackedchar.create(256);
        STBTTPackedchar.Buffer greek = STBTTPackedchar.create(48);

        STBTTPackContext packContext = STBTTPackContext.create();
        STBTruetype.stbtt_PackBegin(packContext, bitmap, atlasSize, atlasSize, 0, 1);

        STBTTPackRange.Buffer ranges = STBTTPackRange.create(5);
        ranges.put(STBTTPackRange.create().set(pixelSize, 32, null, 95, basicLatin, (byte) 1, (byte) 1));
        ranges.put(STBTTPackRange.create().set(pixelSize, 160, null, 96, latinSup, (byte) 1, (byte) 1));
        ranges.put(STBTTPackRange.create().set(pixelSize, 8192, null, 16, punctuation, (byte) 1, (byte) 1));
        ranges.put(STBTTPackRange.create().set(pixelSize, 1024, null, 256, cyrillic, (byte) 1, (byte) 1));
        ranges.put(STBTTPackRange.create().set(pixelSize, 880, null, 48, greek, (byte) 1, (byte) 1));
        ranges.flip();

        STBTruetype.stbtt_PackFontRanges(packContext, ttf, 0, ranges);
        STBTruetype.stbtt_PackEnd(packContext);

        texture = new TextureAq("Aquamarine font atlas", atlasSize, atlasSize, TextureFormat.RED8);
        texture.upload(bitmap);

        scale = STBTruetype.stbtt_ScaleForPixelHeight(info, pixelSize);

        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer ascentBuf = stack.mallocInt(1);
            STBTruetype.stbtt_GetFontVMetrics(info, ascentBuf, null, null);
            this.ascent = ascentBuf.get(0);
        }

        float ipw = 1f / atlasSize;
        float iph = 1f / atlasSize;

        collect(basicLatin, 32, ipw, iph);
        collect(latinSup, 160, ipw, iph);
        collect(punctuation, 8192, ipw, iph);
        collect(cyrillic, 1024, ipw, iph);
        collect(greek, 880, ipw, iph);
    }

    private void collect(STBTTPackedchar.Buffer buffer, int offset, float ipw, float iph) {
        for (int i = 0; i < buffer.capacity(); i++) {
            STBTTPackedchar pc = buffer.get(i);
            chars[i + offset] = new CharData(
                pc.xoff(), pc.yoff(), pc.xoff2(), pc.yoff2(),
                pc.x0() * ipw, pc.y0() * iph, pc.x1() * ipw, pc.y1() * iph,
                pc.xadvance());
        }
    }

    public boolean hasGlyph(int codePoint) {
        return codePoint < chars.length && chars[codePoint] != null;
    }

    public double width(String text, int length, double renderScale) {
        double w = 0;
        for (int i = 0; i < length; i++) {
            CharData c = resolve(text.charAt(i));
            if (c != null) w += c.advance * renderScale;
        }
        return w;
    }

    public double height(double renderScale) {
        return pixelSize * renderScale;
    }

    /** Baseline offset from the top of the line box. */
    public double baseline(double renderScale) {
        return ascent * scale * renderScale;
    }

    private CharData resolve(char c) {
        CharData d = chars[c];
        if (d != null) return d;
        if (c >= 'А' && c <= 'я' || c == 'ё' || c == 'Ё') {
            // Cyrillic not present in this subset — handled by the caller via fallback font
            return null;
        }
        return chars[' '];
    }

    /**
     * Appends glyph quads for {@code text}. Returns the end X position.
     * {@code fallback} may be null; used for glyphs missing in this atlas.
     */
    public double draw(MeshBuilderAq mesh, String text, double x, double y,
                       double renderScale, int argb, FontAq fallback) {
        double baseline = y + baseline(renderScale);

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            CharData c = chars[ch];

            if (c == null && fallback != null && fallback.hasGlyph(ch)) {
                x = fallback.drawSingle(mesh, ch, x, baseline, renderScale, argb);
                continue;
            }

            if (c == null) c = chars[' '];
            if (c == null) continue;

            x = emit(mesh, c, x, baseline, renderScale, argb);
        }
        return x;
    }

    private double drawSingle(MeshBuilderAq mesh, char ch, double x, double baseline,
                              double renderScale, int argb) {
        CharData c = chars[ch];
        if (c == null) return x;
        return emit(mesh, c, x, baseline, renderScale, argb);
    }

    private double emit(MeshBuilderAq mesh, CharData c, double x, double baseline,
                        double renderScale, int argb) {
        double x0 = x + c.x0 * renderScale;
        double y0 = baseline + c.y0 * renderScale;
        double x1 = x + c.x1 * renderScale;
        double y1 = baseline + c.y1 * renderScale;

        if (c.x1 > c.x0 && c.y1 > c.y0) {
            mesh.ensureQuadCapacity();
            int i1 = mesh.pos(x0, y0).uv(c.u0, c.v0).color(argb).next();
            int i2 = mesh.pos(x0, y1).uv(c.u0, c.v1).color(argb).next();
            int i3 = mesh.pos(x1, y1).uv(c.u1, c.v1).color(argb).next();
            int i4 = mesh.pos(x1, y0).uv(c.u1, c.v0).color(argb).next();
            mesh.quad(i1, i2, i3, i4);
        }

        return x + c.advance * renderScale;
    }

    public TextureAq getTexture() {
        return texture;
    }

    public int getPixelSize() {
        return pixelSize;
    }

    public int getBucketSize() {
        return bucketSize;
    }

    public void close() {
        texture.close();
    }
}
