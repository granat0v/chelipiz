package zombie.client.hud;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.Material;
import zombie.client.ui.Theme;

import java.util.Locale;

/**
 * Brand-new "Neon Petal" HUD visual system built from scratch:
 * - Asymmetric diagonal-leaf silhouettes (large opposite corners, tight secondary corners)
 *   instead of generic pills or boxy rectangles.
 * - Deep obsidian-smoked optical glass with layered neon bloom along accent spines.
 * - Split floating header tabs and rounded pill meters with crisp specular highlights.
 */
public final class HudChrome {
    /** Primary corner radius for asymmetric petal cards. */
    public static final float R_FRAME = 10f;
    /** Tight secondary corner radius opposite R_FRAME. */
    public static final float R_CUT = 2.5f;
    /** Inner corner radius for avatars, covers, item wells and buttons. */
    public static final float R_CELL = 6f;
    /** Tiny chip radius for keycaps, badges and counters. */
    public static final float R_MICRO = 4f;

    public static final float MICRO_SIZE = 6.8f;
    public static final float MICRO_TRACK = 0.2f;
    public static final float TAG_H = 12f;
    public static final float TAG_SIZE = 7.2f;
    public static final float TAG_TRACK = 0.1f;

    private static final float SHADOW_BLUR = 20f;

    private HudChrome() {
    }

    // ------------------------------------------------------------------ asymmetric shapes

    /** Signature diagonal-petal silhouette: opposite corners sweeping cleanly. */
    public static Shape petal(float x, float y, float w, float h, float big, float small) {
        float lim = Math.min(w, h) * 0.48f;
        float b = Math.min(big, lim);
        float s = Math.min(small, lim);
        return Shape.rect(x, y, w, h).radii(b, s, b, s);
    }

    /** Mirrored diagonal-petal silhouette (for right-anchored widgets). */
    public static Shape petalR(float x, float y, float w, float h, float big, float small) {
        float lim = Math.min(w, h) * 0.48f;
        float b = Math.min(big, lim);
        float s = Math.min(small, lim);
        return Shape.rect(x, y, w, h).radii(s, b, s, b);
    }

    // ------------------------------------------------------------------ surfaces

    /** Primary HUD obsidian-glass petal card with optional glowing accent spine. */
    public static void frame(Canvas c, float x, float y, float w, float h) {
        frame(c, x, y, w, h, 0, false);
    }

    public static void frame(Canvas c, float x, float y, float w, float h, int accentColor, boolean mirror) {
        Shape box = mirror ? petalR(x, y, w, h, R_FRAME, R_CUT) : petal(x, y, w, h, R_FRAME, R_CUT);
        plate(c, box, true);
        if (accentColor != 0 && w >= 20f && h >= 12f) {
            float sweepW = Math.min(w, Math.max(46f, w * 0.60f));
            Shape sweep = mirror
                    ? petalR(x + w - sweepW, y, sweepW, h, R_FRAME, R_CUT)
                    : petal(x, y, sweepW, h, R_FRAME, R_CUT);
            c.gradientH(sweep,
                    Colors.alpha(accentColor, mirror ? 0f : (Theme.DARK ? 0.18f : 0.12f)),
                    Colors.alpha(accentColor, mirror ? (Theme.DARK ? 0.18f : 0.12f) : 0f));
        }
    }

    /** Deep obsidian optical glass backing with delicate neon-tinted rim. */
    public static void plate(Canvas c, Shape shape) {
        plate(c, shape, true);
    }

    public static void plate(Canvas c, Shape shape, boolean edge) {
        c.shadow(shape, SHADOW_BLUR, Colors.alpha(0xFF000000, Theme.DARK ? 0.54f : 0.24f), true);
        Material.hud(c, shape, Theme.PANEL_TINT);
        // Deep obsidian contrast layer so text glows effortlessly on bright sky and foliage
        c.fill(shape, Theme.DARK ? 0x86070A0F : 0xB8F0F4F8);
        // Subtle glossy diagonal sheen from top
        c.gradientV(shape, Theme.DARK ? 0x18FFFFFF : 0x40FFFFFF, 0x00000000);
        HudStyle.lightSweep(c, shape);
        if (edge) {
            c.stroke(shape, 0.8f, Theme.DARK ? 0x2CFFFFFF : 0x28000000);
        }
    }

    /** Glowing gradient edge bar / spine with analytic gaussian bloom underneath. */
    public static void spine(Canvas c, float cx, float cy, float h, float thick, int c1, int c2) {
        float r = thick * 0.5f;
        Shape bar = Shape.rect(cx - r, cy - h * 0.5f, thick, h, r);
        c.shadow(bar, 10f, Colors.alpha(c1, 0.52f), false);
        c.shadow(bar, 4f, Colors.alpha(c2, 0.36f), false);
        c.gradientV(bar, c1, c2);
    }

    /** Soft nested chip container. */
    public static void cellBox(Canvas c, float x, float y, float w, float h, int fill, int border) {
        Shape box = petal(x, y, w, h, Math.min(R_CELL, h * 0.45f), Math.min(R_CUT, h * 0.2f));
        c.fill(box, fill);
        if ((border >>> 24) != 0) {
            c.stroke(box, 0.75f, border);
        }
    }

    /** Delicate glowing accent pill bar. */
    public static void accentBar(Canvas c, float cx, float cy, float h, float thick, int color) {
        spine(c, cx, cy, h, thick, color, Colors.lerp(color, Theme.ACCENT_2, 0.65f));
    }

    /** Soft horizontal fade divider. */
    public static void softLine(Canvas c, float x, float y, float w, float alpha) {
        if (w <= 4f || alpha <= 0.01f) {
            return;
        }
        int col = Theme.DARK ? Colors.alpha(Theme.accent, 0.26f * alpha) : Colors.alpha(Theme.TEXT, 0.14f * alpha);
        c.fadeLine(Shape.rect(x, y - 0.4f, w, 0.8f), col);
    }

    /** Subtle dot separator. */
    public static void dot(Canvas c, float cx, float cy, float alpha) {
        c.circle(cx, cy, 1.25f, Colors.alpha(Theme.accent, (Theme.DARK ? 0.55f : 0.42f) * alpha));
    }

    /** Clean luminous status orb with bloom halo. */
    public static void orb(Canvas c, float cx, float cy, float d, int color, float on) {
        float r = d * 0.5f;
        if (on > 0.05f) {
            c.shadow(Shape.circle(cx, cy, r), 8f, Colors.alpha(color, 0.65f * on), false);
            c.circle(cx, cy, r, Colors.alpha(color, on));
        } else {
            c.circle(cx, cy, r, Theme.DARK ? 0x38FFFFFF : 0x26000000);
        }
    }

    // ------------------------------------------------------------------ split tab header

    /**
     * Signature floating split header tab: a vivid glowing gradient pill badge anchoring the icon
     * and title, completely distinct from classic in-box titlebars.
     */
    public static void titleRow(Canvas c, float x, float y, float w, float h, int icon, String title, String meta,
                                boolean mirror) {
        float cy = y + h * 0.5f;
        float badgeS = 13f;
        float bx = mirror ? x + w - badgeS - 5f : x + 5f;
        Shape badge = Shape.rect(bx, cy - badgeS * 0.5f, badgeS, badgeS, 4.2f);
        c.shadow(badge, 9f, Colors.alpha(Theme.accent, 0.48f), false);
        c.gradientH(badge, Theme.accent, Colors.lerp(Theme.accent, Theme.ACCENT_2, 0.7f));
        c.icon(icon, bx + badgeS * 0.5f, cy, 7.6f, Theme.ON_ACCENT);

        if (mirror) {
            c.textRight(Fonts.TEXT_BOLD, title, bx - 5.5f, cy + 0.1f, 8.0f, Theme.TEXT);
            if (meta != null && !meta.isEmpty()) {
                chip(c, meta, x + 5f, cy, Colors.alpha(Theme.accent, 0.22f), Colors.lerp(Theme.accent, 0xFFFFFFFF, 0.45f));
            }
        } else {
            c.text(Fonts.TEXT_BOLD, title, bx + badgeS + 5.5f, cy + 0.1f, 8.0f, Theme.TEXT);
            if (meta != null && !meta.isEmpty()) {
                float mw = chipWidth(meta);
                chip(c, meta, x + w - mw - 5f, cy, Colors.alpha(Theme.accent, 0.22f),
                        Colors.lerp(Theme.accent, 0xFFFFFFFF, 0.45f));
            }
        }
    }

    /** Standalone floating tab pill used above list rows. */
    public static float tabWidth(String title, String meta) {
        float mw = meta == null || meta.isEmpty() ? 0f : chipWidth(meta) + 6f;
        return 5f + 13f + 5.5f + Fonts.TEXT_BOLD.width(title, 8.0f) + mw + 6f;
    }

    public static void tab(Canvas c, float x, float y, float w, float h, int icon, String title, String meta,
                           boolean mirror) {
        Shape pill = mirror ? petalR(x, y, w, h, 7f, 2.2f) : petal(x, y, w, h, 7f, 2.2f);
        plate(c, pill, true);
        titleRow(c, x, y, w, h, icon, title, meta, mirror);
    }

    public static float titleMinWidth(String title, String meta) {
        return tabWidth(title, meta);
    }

    public static float chipWidth(String text) {
        return Fonts.TEXT_BOLD.width(text, 6.6f) + 7.5f;
    }

    /** Soft tinted badge chip (counter, Roman numeral, etc.). */
    public static float chip(Canvas c, String text, float x, float cy, int bg, int fg) {
        float w = chipWidth(text);
        float h = 11f;
        Shape s = Shape.rect(x, cy - h * 0.5f, w, h, 3.6f);
        c.fill(s, bg);
        c.textCentered(Fonts.TEXT_BOLD, text, x + w * 0.5f, cy + 0.1f, 6.6f, fg);
        return w;
    }

    // ------------------------------------------------------------------ meters & keycaps

    /** Smooth glowing gradient progress bar with soft bloom underneath and optional damage trail. */
    public static void bar(Canvas c, float x, float y, float w, float h, float value, float trail, int color,
                           boolean fromRight) {
        float r = h * 0.5f;
        c.rect(x, y, w, h, r, Theme.DARK ? 0x36FFFFFF : 0x1E000000);
        float v = Math.max(0f, Math.min(1f, value));
        float tr = Math.max(v, Math.min(1f, trail));
        if (tr > v + 0.002f) {
            float tw = Math.max(h, w * tr);
            c.rect(fromRight ? x + w - tw : x, y, tw, h, r, Colors.alpha(0xFFFFFFFF, 0.40f));
        }
        if (v > 0.002f) {
            float fw = Math.max(h, w * v);
            float fx = fromRight ? x + w - fw : x;
            Shape fill = Shape.rect(fx, y, fw, h, r);
            if (color == Theme.accent) {
                int end = Colors.lerp(Theme.accent, Theme.ACCENT_2, 0.92f);
                c.shadow(fill, 9f, Colors.alpha(Theme.accent, 0.48f), false);
                c.shadow(fill, 3.5f, Colors.alpha(end, 0.34f), false);
                c.gradientH(fill, fromRight ? end : color, fromRight ? color : end);
            } else {
                c.shadow(fill, 8f, Colors.alpha(color, 0.44f), false);
                c.fill(fill, color);
            }
            // glossy top specular streak
            if (h >= 4f && fw > 10f) {
                c.rect(fx + 2f, y + 1f, fw - 4f, Math.min(1.6f, h * 0.25f), 0.8f, Colors.alpha(0xFFFFFFFF, 0.30f));
            }
        }
    }

    public static float keycapWidth(String key) {
        return Math.max(16f, Fonts.TEXT_BOLD.width(key, 6.9f) + 9f);
    }

    /** Crisp petal keycap badge that glows brightly when active. */
    public static float keycap(Canvas c, String key, float x, float cy, float on) {
        float w = keycapWidth(key);
        float h = 13f;
        Shape cap = petal(x, cy - h * 0.5f, w, h, 4.5f, 1.8f);
        int fill = Colors.lerp(Theme.DARK ? 0x24FFFFFF : 0x16000000, Colors.withAlpha(Theme.accent, 0x42), on);
        int border = Colors.lerp(Theme.DARK ? 0x30FFFFFF : 0x22000000, Colors.withAlpha(Theme.accent, 0xB8), on);
        int text = Colors.lerp(Theme.TEXT_DIM, 0xFFFFFFFF, on);
        if (on > 0.2f) {
            c.shadow(cap, 8f, Colors.alpha(Theme.accent, 0.45f * on), false);
        }
        c.fill(cap, fill);
        c.stroke(cap, 0.75f, border);
        c.textCentered(Fonts.TEXT_BOLD, key, x + w * 0.5f, cy + 0.1f, 6.9f, text);
        return w;
    }

    public static String upper(String s) {
        return s == null ? "" : s.toUpperCase(Locale.ROOT);
    }

    public static float micro(Canvas c, String text, float x, float cy, int color) {
        return c.text(Fonts.TEXT_BOLD, text, x, cy, MICRO_SIZE, color);
    }

    public static float microWidth(String text) {
        return Fonts.TEXT_BOLD.width(text, MICRO_SIZE);
    }
}
