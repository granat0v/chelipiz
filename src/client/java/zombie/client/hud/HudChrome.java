package zombie.client.hud;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
import zombie.client.ui.Colors;
import zombie.client.ui.Material;
import zombie.client.ui.Theme;

import java.util.Locale;

/**
 * Clean, airy "Liquid Aura" HUD design system.
 * Balances smooth optical radii (neither harsh 2 px rectangles nor bloated 12 px pills),
 * deep smoked Liquid Glass for effortless daylight contrast, subtle ambient accent washes,
 * luminous orbs, hairline fade dividers and smooth gradient meters.
 */
public final class HudChrome {
    /** Smooth optical corner radius for HUD cards. */
    public static final float R_FRAME = 8f;
    /** Soft inner radius for covers, portraits, focus tiles and buttons. */
    public static final float R_CELL = 5.5f;
    /** Small chip radius for keycaps, level badges and counters. */
    public static final float R_MICRO = 4f;

    public static final float MICRO_SIZE = 6.8f;
    public static final float MICRO_TRACK = 0.2f;
    public static final float TAG_H = 12f;
    public static final float TAG_SIZE = 7.2f;
    public static final float TAG_TRACK = 0.1f;

    private static final float SHADOW_BLUR = 18f;

    private HudChrome() {
    }

    // ------------------------------------------------------------------ surfaces

    /** Primary HUD glass surface with soft contact shadow and optional ambient accent wash. */
    public static void frame(Canvas c, float x, float y, float w, float h) {
        frame(c, x, y, w, h, 0, false);
    }

    public static void frame(Canvas c, float x, float y, float w, float h, int accentColor, boolean unused) {
        float r = Math.min(R_FRAME, Math.min(w, h) * 0.44f);
        Shape box = Shape.rect(x, y, w, h, r);
        plate(c, box, true);
        if (accentColor != 0 && w >= 24f && h >= 14f) {
            // soft ambient accent glow sweeping delicately from the left edge
            c.gradientH(Shape.rect(x, y, Math.min(w, Math.max(48f, w * 0.55f)), h, r),
                    Colors.alpha(accentColor, Theme.DARK ? 0.14f : 0.10f),
                    Colors.alpha(accentColor, 0f));
        }
    }

    /** Arbitrary smooth Liquid Glass surface with smoked contrast backing and delicate rim. */
    public static void plate(Canvas c, Shape shape) {
        plate(c, shape, true);
    }

    public static void plate(Canvas c, Shape shape, boolean edge) {
        c.shadow(shape, SHADOW_BLUR, Colors.alpha(Theme.SHADOW, Theme.DARK ? 0.46f : 0.26f), true);
        Material.hud(c, shape, Theme.PANEL_TINT);
        // subtle smoked backing guarantees crisp readability over bright daylight sky and foliage
        c.fill(shape, Theme.DARK ? 0x4C0D1217 : 0x1EFFFFFF);
        // gentle vertical sheen for depth
        c.gradientV(shape, Theme.DARK ? 0x14FFFFFF : 0x24FFFFFF, 0x00000000);
        HudStyle.lightSweep(c, shape);
        if (edge) {
            c.stroke(shape, 0.75f, Theme.DARK ? 0x28FFFFFF : 0x24000000);
        }
    }

    /** Soft floating surface without accent wash (for secondary nested controls). */
    public static void cellBox(Canvas c, float x, float y, float w, float h, int fill, int border) {
        float r = Math.min(R_CELL, Math.min(w, h) * 0.45f);
        Shape box = Shape.rect(x, y, w, h, r);
        c.fill(box, fill);
        if ((border >>> 24) != 0) {
            c.stroke(box, 0.75f, border);
        }
    }

    /** Delicate glowing vertical pill accent bar (used subtly beside active rows/cards). */
    public static void accentBar(Canvas c, float cx, float cy, float h, float thick, int color) {
        float r = thick * 0.5f;
        Shape s = Shape.rect(cx - r, cy - h * 0.5f, thick, h, r);
        c.shadow(s, 5f, Colors.alpha(color, 0.42f), false);
        c.fill(s, color);
    }

    /** Soft horizontal fade line. */
    public static void softLine(Canvas c, float x, float y, float w, float alpha) {
        if (w <= 4f || alpha <= 0.01f) {
            return;
        }
        int col = Theme.DARK ? Colors.alpha(0xFFFFFFFF, 0.14f * alpha) : Colors.alpha(Theme.TEXT, 0.12f * alpha);
        c.fadeLine(Shape.rect(x, y - 0.4f, w, 0.8f), col);
    }

    /** Subtle dot separator between inline items. */
    public static void dot(Canvas c, float cx, float cy, float alpha) {
        c.circle(cx, cy, 1.15f, Colors.alpha(Theme.TEXT, (Theme.DARK ? 0.28f : 0.22f) * alpha));
    }

    /** Clean luminous status orb. */
    public static void orb(Canvas c, float cx, float cy, float d, int color, float on) {
        float r = d * 0.5f;
        if (on > 0.05f) {
            c.shadow(Shape.rect(cx - r, cy - r, d, d, r), 5.5f, Colors.alpha(color, 0.55f * on), false);
            c.circle(cx, cy, r, Colors.alpha(color, on));
        } else {
            c.circle(cx, cy, r, Theme.DARK ? 0x30FFFFFF : 0x26000000);
        }
    }

    // ------------------------------------------------------------------ headers & text

    /** Calm modern header row: glowing accent icon, clean title and subtle count pill. */
    public static void titleRow(Canvas c, float x, float y, float w, float h, int icon, String title, String meta,
                                boolean mirror) {
        float cy = y + h * 0.5f;
        if (mirror) {
            float ix = x + w - 12f;
            c.shadow(Shape.rect(ix - 5f, cy - 5f, 10f, 10f, 5f), 6f, Colors.alpha(Theme.accent, 0.34f), false);
            c.icon(icon, ix, cy, 9.5f, Theme.accent);
            c.textRight(Fonts.TEXT_BOLD, title, ix - 9f, cy + 0.1f, 8.2f, Theme.TEXT);
            if (meta != null && !meta.isEmpty()) {
                c.text(Fonts.TEXT_BOLD, meta, x + 9f, cy + 0.1f, 7.1f, Colors.alpha(Theme.TEXT_DIM, 0.85f));
            }
        } else {
            float ix = x + 12f;
            c.shadow(Shape.rect(ix - 5f, cy - 5f, 10f, 10f, 5f), 6f, Colors.alpha(Theme.accent, 0.34f), false);
            c.icon(icon, ix, cy, 9.5f, Theme.accent);
            c.text(Fonts.TEXT_BOLD, title, ix + 9f, cy + 0.1f, 8.2f, Theme.TEXT);
            if (meta != null && !meta.isEmpty()) {
                c.textRight(Fonts.TEXT_BOLD, meta, x + w - 9f, cy + 0.1f, 7.1f, Colors.alpha(Theme.TEXT_DIM, 0.85f));
            }
        }
        softLine(c, x + 8f, y + h - 0.5f, w - 16f, 0.85f);
    }

    public static float titleMinWidth(String title, String meta) {
        float mw = meta == null || meta.isEmpty() ? 0f : Fonts.TEXT_BOLD.width(meta, 7.1f) + 14f;
        return 12f + 10f + 9f + Fonts.TEXT_BOLD.width(title, 8.2f) + mw + 10f;
    }

    /** Soft tinted badge chip (level Roman numeral, absorption, etc.). */
    public static float chip(Canvas c, String text, float x, float cy, int bg, int fg) {
        float tw = Fonts.TEXT_BOLD.width(text, 6.8f);
        float w = tw + 7f;
        float h = 10.5f;
        c.rect(x, cy - h * 0.5f, w, h, h * 0.45f, bg);
        c.textCentered(Fonts.TEXT_BOLD, text, x + w * 0.5f, cy + 0.1f, 6.8f, fg);
        return w;
    }

    // ------------------------------------------------------------------ meters & keycaps

    /** Smooth gradient progress bar with optional trailing ghost fill. */
    public static void bar(Canvas c, float x, float y, float w, float h, float value, float trail, int color,
                           boolean fromRight) {
        float r = h * 0.5f;
        c.rect(x, y, w, h, r, Theme.DARK ? 0x24FFFFFF : 0x1A000000);
        float v = Math.max(0f, Math.min(1f, value));
        float tr = Math.max(v, Math.min(1f, trail));
        if (tr > v + 0.002f) {
            float tw = Math.max(h, w * tr);
            c.rect(fromRight ? x + w - tw : x, y, tw, h, r, Colors.alpha(0xFFFFFFFF, 0.34f));
        }
        if (v > 0.002f) {
            float fw = Math.max(h, w * v);
            float fx = fromRight ? x + w - fw : x;
            Shape fill = Shape.rect(fx, y, fw, h, r);
            if (color == Theme.accent) {
                int end = Colors.lerp(Theme.accent, Theme.ACCENT_2, 0.9f);
                c.shadow(fill, 4.5f, Colors.alpha(Theme.accent, 0.32f), false);
                c.gradientH(fill, fromRight ? end : color, fromRight ? color : end);
            } else {
                c.shadow(fill, 4f, Colors.alpha(color, 0.28f), false);
                c.fill(fill, color);
            }
        }
    }

    public static float keycapWidth(String key) {
        return Math.max(15f, Fonts.TEXT_BOLD.width(key, 6.9f) + 9f);
    }

    /** Soft clean keycap badge that glows gently when its module is active. */
    public static float keycap(Canvas c, String key, float x, float cy, float on) {
        float w = keycapWidth(key);
        float h = 12f;
        float top = cy - h * 0.5f;
        Shape cap = Shape.rect(x, top, w, h, R_MICRO);
        int fill = Colors.lerp(Theme.DARK ? 0x1CFFFFFF : 0x14000000, Colors.withAlpha(Theme.accent, 0x36), on);
        int border = Colors.lerp(Theme.DARK ? 0x26FFFFFF : 0x20000000, Colors.withAlpha(Theme.accent, 0x85), on);
        int text = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, on);
        if (on > 0.25f) {
            c.shadow(cap, 4.5f, Colors.alpha(Theme.accent, 0.28f * on), false);
        }
        c.fill(cap, fill);
        c.stroke(cap, 0.75f, border);
        c.textCentered(Fonts.TEXT_BOLD, key, x + w * 0.5f, cy + 0.1f, 6.9f, text);
        return w;
    }

    // ------------------------------------------------------------------ legacy stubs kept minimal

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
