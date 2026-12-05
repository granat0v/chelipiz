package aquamarine.aquamarine2.client.render;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.stb.STBTTBakedChar;
import org.lwjgl.stb.STBTruetype;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/**
 * Supersampled OpenGL font renderer backed by LWJGL STBTruetype.
 * Bakes ASCII (32..126) and Cyrillic (0x0400..0x045F) at 36px into a 1024x1024 RGBA8 atlas,
 * normalized so scale = 1.0f produces crisp ~9.5 GUI-px typography with strict tabular digit advance.
 */
public class FontRenderer {
    private static final int ATLAS_W = 1024;
    private static final int ATLAS_H = 1024;
    private static final int HALF_H = 512;
    private static final int ASCII_FIRST = 32;
    private static final int ASCII_COUNT = 95;
    private static final int CYR_FIRST = 0x0400;
    private static final int CYR_COUNT = 96;

    private final int texId;
    private final float bakePx;
    private final float logicalPx;
    private final STBTTBakedChar.Buffer asciiChars;
    private final STBTTBakedChar.Buffer cyrChars;
    private final float maxDigitAdvance;
    private final float ascentPx;

    public FontRenderer(String resourcePath, float logicalPx) {
        this.logicalPx = logicalPx;
        this.bakePx = 36f;

        byte[] bytes = loadBytes(resourcePath);
        ByteBuffer ttf = BufferUtils.createByteBuffer(bytes.length);
        ttf.put(bytes).flip();

        ByteBuffer alphaTop = BufferUtils.createByteBuffer(ATLAS_W * HALF_H);
        asciiChars = STBTTBakedChar.malloc(ASCII_COUNT);
        STBTruetype.stbtt_BakeFontBitmap(ttf, bakePx, alphaTop, ATLAS_W, HALF_H, ASCII_FIRST, asciiChars);

        ttf.rewind();
        ByteBuffer alphaBot = BufferUtils.createByteBuffer(ATLAS_W * HALF_H);
        cyrChars = STBTTBakedChar.malloc(CYR_COUNT);
        STBTruetype.stbtt_BakeFontBitmap(ttf, bakePx, alphaBot, ATLAS_W, HALF_H, CYR_FIRST, cyrChars);

        // Expand into a single 1024x1024 RGBA8 texture (white RGB + glyph coverage alpha)
        ByteBuffer rgba = BufferUtils.createByteBuffer(ATLAS_W * ATLAS_H * 4);
        int halfPixels = ATLAS_W * HALF_H;
        for (int i = 0; i < halfPixels; i++) {
            byte a = alphaTop.get(i);
            rgba.put((byte) 0xFF).put((byte) 0xFF).put((byte) 0xFF).put(a);
        }
        for (int i = 0; i < halfPixels; i++) {
            byte a = alphaBot.get(i);
            rgba.put((byte) 0xFF).put((byte) 0xFF).put((byte) 0xFF).put(a);
        }
        rgba.flip();

        texId = GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, texId);
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, ATLAS_W, ATLAS_H,
                          0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, rgba);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);

        float maxAdv = 0f;
        for (char d = '0'; d <= '9'; d++) {
            STBTTBakedChar bc = asciiChars.get(d - ASCII_FIRST);
            if (bc.xadvance() > maxAdv) maxAdv = bc.xadvance();
        }
        this.maxDigitAdvance = maxAdv > 0f ? maxAdv : bakePx * 0.56f;
        this.ascentPx = bakePx * 0.78f;
    }

    private static byte[] loadBytes(String path) {
        try (InputStream in = FontRenderer.class.getResourceAsStream(path)) {
            if (in != null) return in.readAllBytes();
        } catch (IOException ignored) {}
        throw new IllegalStateException("Missing bundled font resource: " + path);
    }

    private float unitScale(float scale) {
        return (logicalPx / bakePx) * scale;
    }

    private STBTTBakedChar lookup(char c) {
        if (c >= ASCII_FIRST && c < ASCII_FIRST + ASCII_COUNT) {
            return asciiChars.get(c - ASCII_FIRST);
        }
        if (c >= CYR_FIRST && c < CYR_FIRST + CYR_COUNT) {
            return cyrChars.get(c - CYR_FIRST);
        }
        return null;
    }

    private boolean isCyrillic(char c) {
        return c >= CYR_FIRST && c < CYR_FIRST + CYR_COUNT;
    }

    public float digitAdvance(float scale) {
        return maxDigitAdvance * unitScale(scale);
    }

    public float width(String text, float scale) {
        if (text == null || text.isEmpty()) return 0f;
        float k = unitScale(scale);
        float w = 0f;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '\u00A7' && i + 1 < text.length()) { i++; continue; }
            if (c >= '0' && c <= '9') {
                w += maxDigitAdvance * k;
                continue;
            }
            STBTTBakedChar bc = lookup(c);
            if (bc != null) {
                w += bc.xadvance() * k;
            } else {
                w += maxDigitAdvance * 0.75f * k;
            }
        }
        return w;
    }

    public float height(float scale) {
        return logicalPx * 1.12f * scale;
    }

    public void draw(String text, float x, float y, float scale, int color) {
        if (text == null || text.isEmpty()) return;
        float k = unitScale(scale);
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, texId);

        Shader s = Shaders.font();
        s.bind();
        s.setInt("uTex", 0);

        float cx = x;
        float baseline = y + ascentPx * k;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '\u00A7' && i + 1 < text.length()) { i++; continue; }

            STBTTBakedChar bc = lookup(c);
            if (bc == null) {
                cx += maxDigitAdvance * 0.75f * k;
                continue;
            }

            boolean isDigit = (c >= '0' && c <= '9');
            float advance = (isDigit ? maxDigitAdvance : bc.xadvance()) * k;
            float charCenterShift = isDigit ? (maxDigitAdvance - bc.xadvance()) * 0.5f * k : 0f;

            float gw = (bc.x1() - bc.x0()) * k;
            float gh = (bc.y1() - bc.y0()) * k;
            float gx = cx + bc.xoff() * k + charCenterShift;
            float gy = baseline + bc.yoff() * k;

            float vOff = isCyrillic(c) ? 0.5f : 0f;
            float u0 = bc.x0() / (float) ATLAS_W;
            float v0 = (bc.y0() / (float) ATLAS_H) + vOff;
            float u1 = bc.x1() / (float) ATLAS_W;
            float v1 = (bc.y1() / (float) ATLAS_H) + vOff;

            if (gw > 0.01f && gh > 0.01f) {
                Renderer.quadUV(gx, gy, gw, gh, u0, v0, u1, v1, color, color, color, color);
            }
            cx += advance;
        }
        Renderer.flush(s);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
    }

    public void drawCentered(String text, float cx, float y, float scale, int color) {
        draw(text, cx - width(text, scale) * 0.5f, y, scale, color);
    }

    public String trimToWidth(String text, float maxWidth, float scale) {
        if (text == null || width(text, scale) <= maxWidth) return text == null ? "" : text;
        String dots = "..";
        float dotsW = width(dots, scale);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            sb.append(text.charAt(i));
            if (width(sb.toString(), scale) + dotsW > maxWidth) {
                if (sb.length() > 1) sb.setLength(sb.length() - 1);
                return sb + dots;
            }
        }
        return text;
    }
}
