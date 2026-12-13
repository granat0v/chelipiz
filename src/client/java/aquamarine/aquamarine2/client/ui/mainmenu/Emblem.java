package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.ui.Colors;

/**
 * The Aquamarine emblem of the fourth reference: a thick glossy black quatrefoil plate with a five-pointed
 * star-shaped hole in the middle, tilted in space and levitating gently. The plate is one solid piece (its
 * four wide lobes share the same near-black body so the joints vanish), with a silver rim along the top face,
 * an extruded side wall that catches vertical streaks of light, a brushed sheen across the upper-right lobe
 * and a shimmer that travels over the metal.
 */
final class Emblem {
    private static float clock;

    private Emblem() {
    }

    /** Paints the emblem levitating at {@code (cx, cy)} with the given radius. */
    static void paint(Canvas c, float cx, float cy, float radius, float alpha, float t) {
        clock = t;
        float bob = (float) Math.sin(t * 0.9f) * radius * 0.055f
                + (float) Math.sin(t * 1.7f + 1.2f) * radius * 0.02f;
        cy += bob;
        float breathe = 1f + 0.012f * (float) Math.sin(t * 1.25f + 0.6f);
        float r = radius * breathe;

        c.pushAlpha(alpha);
        // the faint halo the gloss throws into the night
        c.shadow(Shape.circle(cx, cy, r * 0.95f), r * 1.1f, 0x223D63B8, false);

        float lobe = r * 0.585f;
        float d = r * 0.545f;
        float core = r * 0.52f;
        float ex = r * 0.055f;      // the extrusion offset
        float ey = r * 0.105f;

        // 1. the side wall: the plate again, pushed down-right, one shade from the night
        plate(c, cx + ex, cy + ey, lobe, d, core, 0xFF090D18);
        // glossy vertical streaks catching light along the wall
        for (int i = 0; i < 10; i++) {
            float a = 0.25f + i * 0.62f;
            float rr = r * (0.68f + 0.16f * (i % 3));
            float x = cx + ex + (float) Math.cos(a) * rr;
            float y = cy + ey + (float) Math.sin(a) * rr * 0.9f;
            if (y > cy) {
                c.line(x, y - r * 0.10f, x + r * 0.012f, y + r * 0.02f, r * 0.028f,
                        ((int) (60 + 26 * Math.sin(t * 0.7f + i)) << 24) | 0x46536E);
            }
        }

        // 2. the silver rim of the top face: the plate a touch larger, then the dark body over it
        plate(c, cx, cy, lobe * 1.017f, d, core * 1.017f, 0xFFB9C7DE);
        plate(c, cx, cy, lobe, d, core, 0xFF0B0F1B);

        // 3. the brushed sheen: light pools on the upper-right lobe, a dim steel sheen on the lower-left
        c.shadow(Shape.circle(cx + (float) (Math.cos(Math.PI * 0.25) * d), cy - d * 0.9f, lobe * 0.72f),
                r * 0.55f, 0x6497AECD, false);
        c.shadow(Shape.circle(cx - d * 0.8f, cy + d * 0.75f, lobe * 0.6f),
                r * 0.5f, 0x302E4A72, false);

        // 4. the star hole: a thin bright rim, then the night sky looking through
        float s = r * 0.56f;
        star(c, cx, cy, s * 1.045f, 0xFF9FB2D0);
        star(c, cx, cy, s, 0xFF0E1B33);
        // the inner lip of the hole catches a little light at the top
        c.arc(cx, cy, s * 0.52f, 3.6f, 5.2f, s * 0.06f, 0x2E6B84B6);

        // 5. brushed scratches across the face
        for (int i = 0; i < 12; i++) {
            float a = 0.4f + i * 0.77f;
            float rr = r * (0.30f + 0.42f * ((i * 37 % 11) / 11f));
            float x = cx + (float) Math.cos(a) * rr;
            float y = cy + (float) Math.sin(a) * rr * 0.85f;
            c.line(x, y, x + r * 0.14f, y + r * 0.05f, r * 0.008f, 0x223A4A66);
        }

        // 6. the shimmer traveling over the metal
        float shimmer = (float) ((t * 0.14) % 1.0);
        float ang = (float) (Math.PI * 0.25 + shimmer * Math.PI * 2);
        float px = cx + (float) Math.cos(ang) * d;
        float py = cy + (float) Math.sin(ang) * d;
        float glint = Math.max(0f, (float) Math.sin(shimmer * Math.PI));
        if (glint > 0.02f) {
            c.shadow(Shape.circle(px, py, r * 0.1f), r * 0.32f, Colors.withAlpha(0xBFD4FF, (int) (90 * glint)), false);
            c.circle(px, py, r * 0.035f, ((int) (200 * glint) << 24) | 0xEAF2FF);
        }
        c.popAlpha();
    }

    /** The quatrefoil plate: four wide lobes on the diagonals and the fill between them. */
    private static void plate(Canvas c, float cx, float cy, float lobe, float d, float core, int argb) {
        for (int i = 0; i < 4; i++) {
            double a = Math.PI * 0.25 + i * Math.PI * 0.5;
            float lx = cx + (float) Math.cos(a) * d;
            float ly = cy + (float) Math.sin(a) * d;
            c.fill(Shape.circle(lx, ly, lobe), argb);
        }
        c.fill(Shape.circle(cx, cy, core), argb);
    }

    /** A rounded five-point star: five slim capsules from the centre with round tips. */
    private static void star(Canvas c, float cx, float cy, float s, int argb) {
        double rot = -Math.PI / 2;
        for (int i = 0; i < 5; i++) {
            double a = rot + i * Math.PI * 2 / 5;
            float tx = cx + (float) Math.cos(a) * s * 0.98f;
            float ty = cy + (float) Math.sin(a) * s * 0.98f;
            c.line(cx, cy, tx, ty, s * 0.52f, argb);
            c.circle(tx, ty, s * 0.27f, argb);
        }
        c.circle(cx, cy, s * 0.34f, argb);
    }
}
