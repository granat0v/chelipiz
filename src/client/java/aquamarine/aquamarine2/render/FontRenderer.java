package aquamarine.aquamarine2.render;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

import org.lwjgl.opengl.GL11;

/**
 * Built-in text renderer: rasterises the bundled Inter / JetBrainsMono TTFs
 * into an atlas with java.awt and draws glyph quads through the shape batch.
 * The bundled latin subset lacks a few symbols (← → ─ ✓ ⚠) — the text helpers
 * never use them.
 */
public final class FontRenderer {
    public enum Weight {
        REGULAR(400, "Inter-Regular.ttf"), MEDIUM(500, "Inter-Medium.ttf"), SEMI(600, "Inter-SemiBold.ttf");
        Weight(int weight, String file) {}
    }

    public enum Mono {
        REGULAR(400, "JetBrainsMono-Regular.ttf"), MEDIUM(500, "JetBrainsMono-Medium.ttf"), SEMI(600, "JetBrainsMono-SemiBold.ttf");
        Mono(int weight, String file) {}
    }

    private static final int ATLAS = 1024;
    private static final int GLYPH_PX = 64;   // rasterised height
    private static final int FIRST = 32, LAST = 126;

    /** One rasterised weight. */
    public static final class Face {
        public int texture;
        public final float[] u = new float[LAST + 1];
        public final float[] v = new float[LAST + 1];
        public final float[] u2 = new float[LAST + 1];
        public final float[] v2 = new float[LAST + 1];
        public final float[] adv = new float[LAST + 1];   // advance at GLYPH_PX
        public final float[] hgt = new float[LAST + 1];   // glyph height at GLYPH_PX
        public final float lineHeight;                    // at GLYPH_PX
        Face(float lineHeight) { this.lineHeight = lineHeight; }
    }

    private final Face[] weightFaces = new Face[Weight.values().length];
    private final Face[] monoFaces = new Face[Mono.values().length];
    private boolean built;

    public boolean isBuilt() { return built; }

    public synchronized void build() {
        if (built) return;
        for (Weight w : Weight.values()) {
            weightFaces[w.ordinal()] = rasterise(loadFont(fileOf(w.name())), true);
        }
        for (Mono m : Mono.values()) {
            monoFaces[m.ordinal()] = rasterise(loadFont(fileOfMono(m.name())), false);
        }
        built = true;
    }

    private static String fileOf(String weight) {
        return switch (weight) {
            case "MEDIUM" -> "Inter-Medium.ttf";
            case "SEMI" -> "Inter-SemiBold.ttf";
            default -> "Inter-Regular.ttf";
        };
    }

    private static String fileOfMono(String weight) {
        return switch (weight) {
            case "MEDIUM" -> "JetBrainsMono-Medium.ttf";
            case "SEMI" -> "JetBrainsMono-SemiBold.ttf";
            default -> "JetBrainsMono-Regular.ttf";
        };
    }

    private static Font loadFont(String file) {
        String path = "assets/aquamarine2/fonts/" + file;
        try (InputStream in = FontRenderer.class.getClassLoader().getResourceAsStream(path)) {
            if (in == null) throw new IllegalStateException("missing font: " + path);
            return Font.createFont(Font.TRUETYPE_FONT, in);
        } catch (IOException | FontFormatException e) {
            throw new IllegalStateException(e);
        }
    }

    private Face rasterise(Font base, boolean proportional) {
        Font font = base.deriveFont((float) GLYPH_PX);
        BufferedImage img = new BufferedImage(ATLAS, ATLAS, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        g.setFont(font);
        g.setColor(Color.WHITE);

        java.awt.FontMetrics fm = g.getFontMetrics();
        Face face = new Face(fm.getHeight());

        int x = 1, y = 1, rowH = 0;
        for (int c = FIRST; c <= LAST; c++) {
            String s = String.valueOf((char) c);
            int w = fm.charWidth(c);
            if (w <= 0) w = fm.charWidth(' ');
            if (x + w + 1 >= ATLAS) {
                x = 1;
                y += rowH + 1;
                rowH = 0;
            }
            int gh = fm.getAscent() + fm.getDescent();
            g.drawString(s, x, y + fm.getAscent());
            face.u[c] = x / (float) ATLAS;
            face.v[c] = y / (float) ATLAS;
            face.u2[c] = (x + w) / (float) ATLAS;
            face.v2[c] = (y + gh) / (float) ATLAS;
            face.adv[c] = w;
            face.hgt[c] = gh;
            x += w + 1;
            rowH = Math.max(rowH, gh);
        }
        g.dispose();

        int tex = GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_REPEAT);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_REPEAT);
        int[] px = img.getRGB(0, 0, ATLAS, ATLAS, null, 0, ATLAS);
        ByteBuffer buf = org.lwjgl.BufferUtils.createByteBuffer(px.length * 4);
        for (int p : px) {
            buf.put((byte) ((p >> 16) & 0xFF));
            buf.put((byte) ((p >> 8) & 0xFF));
            buf.put((byte) (p & 0xFF));
            buf.put((byte) ((p >> 24) & 0xFF));
        }
        buf.flip();
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, ATLAS, ATLAS, 0,
                GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buf);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
        face.texture = tex;
        return face;
    }

    public Face face(Weight w) { ensure(); return weightFaces[w.ordinal()]; }
    public Face face(Mono m) { ensure(); return monoFaces[m.ordinal()]; }

    private void ensure() {
        if (!built) build();
    }

    /** Width of the string when drawn at {@code size} px (size = glyph height). */
    public float width(String text, float size, Weight w) {
        return width(text, size, face(w));
    }

    public float widthMono(String text, float size, Mono m) {
        return width(text, size, face(m));
    }

    private float width(String text, float size, Face f) {
        float scale = size / GLYPH_PX;
        float total = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c > LAST || c < FIRST) c = ' ';
            total += f.adv[c] * scale;
        }
        return total;
    }

    public float lineHeight(float size, Weight w) {
        ensure();
        return face(w).lineHeight * (size / GLYPH_PX);
    }

    /** Draw text (baseline top-left). Returns end x. */
    public float draw(ShapeBatch batch, String text, float x, float y, float size, int argb, Weight w) {
        return draw(batch, text, x, y, size, argb, face(w));
    }

    public float drawMono(ShapeBatch batch, String text, float x, float y, float size, int argb, Mono m) {
        return draw(batch, text, x, y, size, argb, face(m));
    }

    private float draw(ShapeBatch batch, String text, float x, float y, float size, int argb, Face f) {
        ensure();
        float scale = size / GLYPH_PX;
        float penX = x;
        batch.texture(f.texture);
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c > LAST || c < FIRST) c = ' ';
            float w = f.adv[c] * scale;
            float h = f.hgt[c] * scale;
            if (c != ' ') {
                float top = y + (size - h) * 0.5f;
                batch.texturedRect(penX, top, w, h, f.u[c], f.v[c], f.u2[c], f.v2[c], argb);
            }
            penX += w;
        }
        return penX;
    }
}
