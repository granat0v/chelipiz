package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.client.util.Util;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/**
 * Bitmap-atlas font baked at runtime with stb_truetype (LWJGL).
 * Crisp at any size thanks to 4x supersampling, Cyrillic included.
 */
public final class Font {
    private static final int PIXEL_HEIGHT = 64;
    private static final int ATLAS = 2048;
    private static final int PADDING = 4;

    private static final class Glyph {
        int x, y, w, h;
        float xoff, yoff, advance;
    }

    private final Glyph[] glyphs = new Glyph[65536];
    private int textureId;
    private float maxAscent;
    private float maxDescent;
    private float zeroAdvance;
    private boolean loaded;

    public boolean loaded() {
        return loaded;
    }

    public int textureId() {
        return textureId;
    }

    public void load(byte[] ttfBytes) {
        if (loaded || ttfBytes == null || ttfBytes.length == 0) return;
        ByteBuffer data = BufferUtils.createByteBuffer(ttfBytes.length);
        data.put(ttfBytes);
        data.flip();
        STBTTFontinfo info = STBTTFontinfo.create();
        // create() is GC-managed memory: never call free() on it
        if (!STBTruetype.stbtt_InitFont(info, data, 0)) return;
        float scale = STBTruetype.stbtt_ScaleForPixelHeight(info, PIXEL_HEIGHT);

        List<Integer> codepoints = new ArrayList<>();
        for (int cp = 32; cp <= 255; cp++) codepoints.add(cp);
        for (int cp = 1024; cp <= 1279; cp++) codepoints.add(cp);
        for (int cp = 0x2010; cp <= 0x2027; cp++) codepoints.add(cp);
        for (int cp = 0x2190; cp <= 0x21FF; cp++) codepoints.add(cp);
        for (int cp = 0x25A0; cp <= 0x25FF; cp++) codepoints.add(cp);

        int[] asc = new int[1], desc = new int[1], gap = new int[1];
        STBTruetype.stbtt_GetFontVMetrics(info, asc, desc, gap);
        maxAscent = asc[0] * scale;          // pixels above baseline (positive)
        maxDescent = -desc[0] * scale;       // pixels below baseline (positive)

        byte[] atlas = new byte[ATLAS * ATLAS];
        int penX = PADDING, penY = PADDING, rowH = 0;
        int[] advance = new int[1], lsb = new int[1];
        int[] w = new int[1], h = new int[1], xoff = new int[1], yoff = new int[1];

        for (int cp : codepoints) {
            if (STBTruetype.stbtt_FindGlyphIndex(info, cp) == 0) continue;
            STBTruetype.stbtt_GetCodepointHMetrics(info, cp, advance, lsb);
            Glyph g = new Glyph();
            g.advance = advance[0] * scale;
            w[0] = 0; h[0] = 0; xoff[0] = 0; yoff[0] = 0;
            ByteBuffer bmp = STBTruetype.stbtt_GetCodepointBitmap(info, scale, scale, cp, w, h, xoff, yoff);
            int gw = bmp != null ? w[0] : 0, gh = bmp != null ? h[0] : 0;
            if (gw > 0 && gh > 0) {
                if (penX + gw + PADDING > ATLAS) {
                    penX = PADDING;
                    penY += rowH + PADDING;
                    rowH = 0;
                }
                if (penY + gh + PADDING > ATLAS) {
                    STBTruetype.stbtt_FreeBitmap(bmp);
                    continue;
                }
                for (int row = 0; row < gh; row++) {
                    int src = row * gw;
                    int dst = (penY + row) * ATLAS + penX;
                    for (int col = 0; col < gw; col++) atlas[dst + col] = bmp.get(src + col);
                }
                g.x = penX;
                g.y = penY;
                g.w = gw;
                g.h = gh;
                g.xoff = xoff[0];
                g.yoff = yoff[0];             // negative = above baseline (stb convention)
                penX += gw + PADDING;
                rowH = Math.max(rowH, gh);
            }
            if (bmp != null) STBTruetype.stbtt_FreeBitmap(bmp);
            glyphs[cp] = g;                   // whitespace keeps its advance with an empty quad
        }
        Glyph zero = glyphs['0'];
        zeroAdvance = zero != null ? zero.advance : 0;

        ByteBuffer rgba = BufferUtils.createByteBuffer(ATLAS * ATLAS * 4);
        for (int i = 0; i < ATLAS * ATLAS; i++) {
            rgba.put((byte) 255);
            rgba.put((byte) 255);
            rgba.put((byte) 255);
            rgba.put(atlas[i]);
        }
        rgba.flip();
        textureId = Render2D.createTexture(rgba, ATLAS, ATLAS);
        loaded = true;
    }

    private Glyph glyph(char c) {
        Glyph g = glyphs[c];
        if (g == null) g = glyphs['?'];
        return g;
    }

    public float measure(String text, float size) {
        return measure(text, size, false);
    }

    public float measure(String text, float size, boolean tabular) {
        if (text == null || text.isEmpty()) return 0f;
        float s = size / PIXEL_HEIGHT;
        float w = 0f;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            Glyph g = glyph(c);
            if (g == null) continue;
            if (tabular && c >= '0' && c <= '9' && zeroAdvance > 0) w += zeroAdvance * s;
            else w += g.advance * s;
        }
        return w;
    }

    public float height(float size) {
        float s = size / PIXEL_HEIGHT;
        return (maxAscent + maxDescent) * s;
    }

    public void draw(String text, float x, float y, float size, int color) {
        draw(text, x, y, size, color, false, false);
    }

    public void draw(String text, float x, float y, float size, int color, boolean bold) {
        draw(text, x, y, size, color, bold, false);
    }

    public void draw(String text, float x, float y, float size, int color, boolean bold, boolean tabular) {
        if (!loaded || text == null || text.isEmpty()) return;
        float s = size / PIXEL_HEIGHT;
        float baseline = y + maxAscent * s;
        int passes = bold ? 2 : 1;
        float boldOff = size * 0.045f;
        for (int pass = 0; pass < passes; pass++) {
            float penX = x + (pass == 0 ? 0f : boldOff);
            // batch all glyphs of this string into one draw call
            float[] verts = new float[text.length() * 6 * 8];
            int vi = 0;
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                Glyph g = glyph(c);
                if (g == null) continue;
                float adv = (tabular && c >= '0' && c <= '9' && zeroAdvance > 0) ? zeroAdvance : g.advance;
                if (g.w > 0 && g.h > 0) {
                    float gx = penX + g.xoff * s;
                    float gy = baseline + g.yoff * s;
                    float gw = g.w * s;
                    float gh = g.h * s;
                    float u0 = (float) g.x / ATLAS;
                    float u1 = (float) (g.x + g.w) / ATLAS;
                    // v0 = bottom vertex, v1 = top vertex (texture row 0 = atlas top)
                    float v0 = (float) (g.y + g.h) / ATLAS;
                    float v1 = (float) g.y / ATLAS;
                    int col = color;
                    float r = Util.red(col) / 255f, gg = Util.green(col) / 255f, b = Util.blue(col) / 255f;
                    float a = Util.alphaF(col) * Render2D.globalAlpha();
                    float x0 = (gx / Render2D.screenW()) * 2f - 1f;
                    float x1 = ((gx + gw) / Render2D.screenW()) * 2f - 1f;
                    float y0 = 1f - ((gy + gh) / Render2D.screenH()) * 2f;
                    float y1 = 1f - (gy / Render2D.screenH()) * 2f;
                    float[] quad = new float[]{
                            x0, y0, u0, v0, r, gg, b, a,
                            x1, y0, u1, v0, r, gg, b, a,
                            x0, y1, u0, v1, r, gg, b, a,
                            x1, y0, u1, v0, r, gg, b, a,
                            x1, y1, u1, v1, r, gg, b, a,
                            x0, y1, u0, v1, r, gg, b, a,
                    };
                    System.arraycopy(quad, 0, verts, vi, quad.length);
                    vi += quad.length;
                }
                penX += adv * s;
            }
            if (vi > 0) {
                float[] trimmed = new float[vi];
                System.arraycopy(verts, 0, trimmed, 0, vi);
                org.lwjgl.opengl.GL13.glActiveTexture(org.lwjgl.opengl.GL13.GL_TEXTURE0);
                org.lwjgl.opengl.GL11.glBindTexture(org.lwjgl.opengl.GL11.GL_TEXTURE_2D, textureId);
                Render2D.drawRaw(trimmed, vi / 8, Render2D.textureProgram());
                org.lwjgl.opengl.GL11.glBindTexture(org.lwjgl.opengl.GL11.GL_TEXTURE_2D, 0);
            }
        }
    }

    public void drawCentered(String text, float cx, float y, float size, int color) {
        drawCentered(text, cx, y, size, color, false);
    }

    public void drawCentered(String text, float cx, float y, float size, int color, boolean bold) {
        draw(text, cx - measure(text, size) * 0.5f, y, size, color, bold, false);
    }

    public void drawRight(String text, float rightX, float y, float size, int color) {
        draw(text, rightX - measure(text, size), y, size, color, false, false);
    }
}
