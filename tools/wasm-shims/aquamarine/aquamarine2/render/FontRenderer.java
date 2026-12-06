package aquamarine.aquamarine2.render;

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

    private static Object loadFont(String file) {
        throw new UnsupportedOperationException("wasm-shim");
    }

    private static Face rasterise(Object base, boolean proportional) {
        throw new UnsupportedOperationException("wasm-shim");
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
