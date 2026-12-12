package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.anim.Easing;

/**
 * The Aquamarine emblem of the fourth reference: a glossy black four-lobed flower with a star-shaped hole
 * in the middle, brushed just enough to catch the moon. It hovers over the crest of the hill, bobbing gently.
 * Built from four round lobes on the diagonals - the gaps between them are the star - each with its own rim
 * light and a long soft specular streak.
 */
final class Emblem {
    private static float clock;

    private Emblem() {
    }

    /**
     * Draws the emblem centred at {@code (cx, cy)} with the given radius, at the given visibility.
     * {@code t} is the garden clock, used for the bobbing and the shimmer.
     */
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

        float lobe = r * 0.58f;
        float d = r * 0.55f;
        for (int i = 0; i < 4; i++) {
            double a = Math.PI * 0.25 + i * Math.PI * 0.5;
            float lx = cx + (float) Math.cos(a) * d;
            float ly = cy + (float) Math.sin(a) * d;
            // body of the lobe: near-black with a cool cast, a shade lighter at the top
            c.fill(Shape.circle(lx, ly, lobe), 0xFF0A0D15);
            c.fill(Shape.circle(lx - lobe * 0.10f, ly - lobe * 0.16f, lobe * 0.82f), 0xFF141A26);
            // rim light along the upper-left edge of the lobe
            float start = (float) (a + Math.PI * 0.92);
            c.arc(lx, ly, lobe * 0.96f, start, start + 1.5f, lobe * 0.055f, 0x84C7D6F2);
            c.arc(lx, ly, lobe * 0.96f, start + (float) Math.PI, start + (float) Math.PI + 0.85f, lobe * 0.05f, 0x2E7F9CD2);
            // a long brushed specular
            float sx = lx - lobe * 0.34f;
            float sy = ly - lobe * 0.42f;
            c.line(sx, sy, sx + lobe * 0.62f, sy + lobe * 0.5f, lobe * 0.085f,
                    ((int) (64 + 28 * Math.sin(t * 0.8f + i)) << 24) | 0xDCE6FF);
        }
        // the star between the lobes stays open: only a whisper of glass on its edges
        float s = r * 0.30f;
        starHint(c, cx, cy, s, 0x18354B72);
        starHint(c, cx, cy, s * 0.86f, 0x0E25375C);

        // the sparkle that travels over the metal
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

    /** The four-point star of the hole, drawn as a faint outline glow. */
    private static void starHint(Canvas c, float cx, float cy, float s, int argb) {
        for (int i = 0; i < 4; i++) {
            double a = i * Math.PI * 0.5;
            float ex = cx + (float) Math.cos(a) * s;
            float ey = cy + (float) Math.sin(a) * s;
            c.line(cx, cy, ex, ey, s * 0.34f, argb);
        }
    }
}
