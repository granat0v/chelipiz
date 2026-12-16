package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.List;

/**
 * The word "Aquamarine" written by hand with a pen: angular strokes, every corner in the letter kept, the
 * whole word leaning as if the page were tilted. On the loading screen the pen writes it quickly, stroke by
 * stroke. The letters are polylines in a small metric box; the pen pressure is faked by the stroke width.
 */
final class Handwriting {
    /** One polyline of a letter in a box of height 14 (baseline at y = 14); {@code letter} is its index in {@link #ADVANCES}. */
    private record Stroke(float[] xy, float width, int letter) {
        /** A single point (a dot above the i): nothing to trace, just a nib touch. */
        boolean dot() {
            return xy.length == 4 && xy[0] == xy[2] && xy[1] == xy[3];
        }
    }

    private static final List<Stroke> LETTERS = new ArrayList<>();
    private static final float[] ADVANCES = new float[10];
    private static boolean built;

    private Handwriting() {
    }

    /**
     * Draws the word centred at {@code (cx, cy)}, {@code size} pixels tall, at the given slant.
     * {@code progress} 0..1 writes it stroke by stroke.
     */
    static void paint(Canvas c, float cx, float cy, float size, float slant, float progress, int argb) {
        build();
        float k = size / 14f;
        float[] offset = new float[ADVANCES.length];
        float total = 0f;
        for (int i = 0; i < ADVANCES.length; i++) {
            offset[i] = total;
            total += ADVANCES[i];
        }
        float width = total * k;
        float x0 = cx - width * 0.5f - slant * size * 0.28f;
        // the letterforms are drawn with y growing down: the box runs from its top to the baseline at y = 14
        float base = cy + size * 0.5f;
        float top = base - size;
        // how much of the whole word is written
        int strokes = 0;
        for (Stroke s : LETTERS) {
            strokes += s.xy.length / 2 - 1;
        }
        int written = (int) Math.ceil(Easing.clamp01(progress) * strokes);
        int seen = 0;
        for (Stroke s : LETTERS) {
            float x = x0 + offset[s.letter()] * k;
            float[] p = s.xy;
            int segs = p.length / 2 - 1;
            for (int i = 0; i < segs; i++) {
                if (seen >= written) {
                    return;
                }
                seen++;
                float seg = Math.min(1f, written - seen + 1f);
                float ay = top + p[i * 2 + 1] * k;
                float by = top + p[i * 2 + 3] * k;
                float ax = shear(x + p[i * 2] * k, ay, base, slant);
                float bx = shear(x + p[i * 2 + 2] * k, by, base, slant);
                bx = Easing.lerp(ax, bx, seg);
                by = Easing.lerp(ay, by, seg);
                // pressure: thicker on the down strokes
                float dx = Math.abs(bx - ax);
                float dy = Math.abs(by - ay);
                float thick = s.width() * (0.72f + 0.38f * dy / Math.max(1f, dx + dy));
                if (s.dot()) {
                    // the dot over the i: one round touch of the nib
                    c.circle(ax, ay, s.width() * k * 0.62f, argb);
                } else {
                    c.line(ax, ay, bx, by, thick * k, argb);
                    // a wet nib leaves a small dot at the corner
                    if (i > 0 && seg >= 1f) {
                        c.circle(ax, ay, thick * k * 0.34f, argb);
                    }
                }
            }
        }
    }

    /** The italic shear of the whole word: the higher above the baseline, the further it leans. */
    private static float shear(float x, float y, float base, float slant) {
        return x + (base - y) * slant * 0.22f;
    }

    static float width(float size) {
        build();
        float total = 0f;
        for (float a : ADVANCES) {
            total += a;
        }
        return total * size / 14f;
    }

    // ------------------------------------------------------------------ the letterforms

    private static void build() {
        if (built) {
            return;
        }
        built = true;
        // A
        LETTERS.add(new Stroke(new float[]{0, 14, 4.2f, 0, 8.4f, 14}, 1.25f, 0));
        LETTERS.add(new Stroke(new float[]{1.6f, 8.6f, 6.8f, 8.6f}, 1.05f, 0));
        LETTERS.add(new Stroke(new float[]{8.4f, 14, 10.4f, 14}, 1.1f, 0));
        ADVANCES[0] = 10.6f;
        // q
        LETTERS.add(new Stroke(new float[]{0, 7, 1.2f, 2.2f, 3.8f, 0.6f, 5.8f, 2.4f, 6f, 5.2f, 5.6f, 6.6f}, 1.15f, 1));
        LETTERS.add(new Stroke(new float[]{6f, 5.2f, 6f, 12.6f, 4.2f, 16.4f}, 1.2f, 1));
        ADVANCES[1] = 7.4f;
        // u
        LETTERS.add(new Stroke(new float[]{0, 3, 0, 9.4f, 1.8f, 12.4f, 4.2f, 12.6f, 5.4f, 9.8f, 5.4f, 3}, 1.15f, 2));
        LETTERS.add(new Stroke(new float[]{5.4f, 5.4f, 5.4f, 14}, 1.15f, 2));
        ADVANCES[2] = 6.8f;
        // a
        LETTERS.add(new Stroke(new float[]{0, 4, 2.2f, 2.2f, 4.6f, 3.2f, 5.2f, 6f, 4.6f, 8.8f, 2.2f, 9.6f, 0.2f, 8.4f}, 1.15f, 3));
        LETTERS.add(new Stroke(new float[]{5.2f, 6f, 5.2f, 14}, 1.15f, 3));
        ADVANCES[3] = 6.6f;
        // m
        LETTERS.add(new Stroke(new float[]{0, 14, 0, 3, 1.2f, 0.8f, 3f, 1.2f, 3.6f, 4f, 3.6f, 14}, 1.15f, 4));
        LETTERS.add(new Stroke(new float[]{3.6f, 4f, 4.8f, 1f, 6.6f, 1.2f, 7.2f, 4f, 7.2f, 14}, 1.15f, 4));
        ADVANCES[4] = 8.6f;
        // a
        LETTERS.add(new Stroke(new float[]{0, 4, 2.2f, 2.2f, 4.6f, 3.2f, 5.2f, 6f, 4.6f, 8.8f, 2.2f, 9.6f, 0.2f, 8.4f}, 1.15f, 5));
        LETTERS.add(new Stroke(new float[]{5.2f, 6f, 5.2f, 14}, 1.15f, 5));
        ADVANCES[5] = 6.6f;
        // r
        LETTERS.add(new Stroke(new float[]{0, 14, 0, 3}, 1.2f, 6));
        LETTERS.add(new Stroke(new float[]{0, 5.6f, 1.4f, 2.6f, 3.4f, 2f, 5.2f, 3.4f}, 1.1f, 6));
        ADVANCES[6] = 6.2f;
        // i
        LETTERS.add(new Stroke(new float[]{0, 3, 0, 14}, 1.2f, 7));
        LETTERS.add(new Stroke(new float[]{0.2f, -1.2f, 0.2f, -1.2f}, 1.4f, 7));
        ADVANCES[7] = 2.2f;
        // n
        LETTERS.add(new Stroke(new float[]{0, 14, 0, 3, 1.4f, 0.8f, 3.6f, 1.2f, 4.4f, 4f, 4.4f, 14}, 1.15f, 8));
        ADVANCES[8] = 5.8f;
        // e
        LETTERS.add(new Stroke(new float[]{0.4f, 6.6f, 5f, 5.8f, 5.2f, 3.2f, 3f, 1.8f, 0.8f, 3f, 0.2f, 6.2f, 1.2f, 9.2f, 3.6f, 10.4f, 5.6f, 9f}, 1.15f, 9));
        ADVANCES[9] = 7f;
    }
}
