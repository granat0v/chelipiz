package zombie.client.hud;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.Material;
import zombie.client.ui.Theme;

/**
 * Shared visual language for every HUD element: clean, airy iOS-style Liquid Glass surfaces
 * paired with fading hairline dividers, crisp typography and a signature glowing accent notch.
 * Each element has one cohesive layout (no nested card-inside-card boxes or view switching).
 */
public final class HudStyle {
    /** Unified card corner radius. */
    public static final float R_CARD = 12f;
    /** Corner radius for nested wells (portrait, album art, selected hotbar tile). */
    public static final float R_INNER = 8f;
    /** Corner radius for compact pieces (off-hand companion, small badges). */
    public static final float R_PIECE = 9f;
    /** Standard inset inside cards. */
    public static final float INSET = 5f;

    /** Type scale. */
    public static final float T_TITLE = 8.5f;
    public static final float T_BODY = 8.5f;
    public static final float T_SMALL = 7f;
    /** Standard row height inside list cards. */
    public static final float ROW = 16.5f;
    public static final float ICON = 10f;

    private static final float SHADOW_BLUR = 18f;

    private HudStyle() {
    }

    // ------------------------------------------------------------------ surfaces

    /** Unified glass surface: deep soft contact shadow, liquid glass material, sheen and delicate edge. */
    public static void card(Canvas c, Shape shape) {
        card(c, shape, true);
    }

    public static void card(Canvas c, Shape shape, boolean edge) {
        shadow(c, shape);
        material(c, shape);
        sheen(c, shape);
        if (edge) {
            edge(c, shape);
        }
    }

    /** Soft floating shadow under a glass pane so it separates cleanly from bright skies and dark caves. */
    public static void shadow(Canvas c, Shape shape) {
        c.shadow(shape, SHADOW_BLUR, Colors.alpha(Theme.SHADOW, Theme.DARK ? 0.50f : 0.34f), true);
    }

    /** Glass/blur material without shadow or sheen (for merged bodies or clipped sweeps). */
    public static void material(Canvas c, Shape shape) {
        Material.hud(c, shape, Theme.PANEL_TINT);
    }

    /** Gentle top specular wash and optional periodic diagonal light sweep. */
    public static void sheen(Canvas c, Shape shape) {
        if (!Material.hudGlass() && Theme.DARK) {
            c.gradientV(shape, 0x0CFFFFFF, 0x00FFFFFF);
        }
        lightSweep(c, shape);
    }

    /** Slow diagonal band of light travelling across HUD surfaces in screen order. */
    public static void lightSweep(Canvas c, Shape shape) {
        zombie.client.module.impl.HudModule hud = zombie.client.module.impl.HudModule.get();
        if (hud == null || hud.sweep.is("Выкл")) {
            return;
        }
        float period = Math.max(4f, hud.sweepEvery.getFloat());
        float travel = 3.2f;
        double now = System.nanoTime() / 1.0e9;
        float delay = (shape.x() + shape.y()) / 1500f * 0.9f;
        float local = (float) ((now - delay) % period);
        if (local < 0f) {
            local += period;
        }
        if (local > travel) {
            return;
        }
        float u = local / travel;
        float eased = u * u * (3f - 2f * u);
        float pos = -0.3f + 1.6f * eased;
        int light = hud.sweep.is("Яркий") ? 0x28FFFFFF : 0x16FFFFFF;
        c.sweep(shape, Theme.DARK ? light : (light & 0xFF000000) | 0xFFFFFF, pos);
    }

    /** Crisp hairline rim for non-glass fallback; in glass mode the Fresnel rim shader handles it. */
    public static void edge(Canvas c, Shape shape) {
        if (!Material.hudGlass()) {
            c.stroke(shape, 1f, Theme.HAIRLINE);
        }
    }

    /** Ultra-light recessed wash for portraits, artwork wells and subtle highlights inside glass. */
    public static void inner(Canvas c, Shape shape) {
        int col = Theme.DARK ? 0x14FFFFFF : 0x12000000;
        c.fill(shape, col);
        c.stroke(shape, 0.75f, Colors.alpha(Theme.TEXT, Theme.DARK ? 0.09f : 0.08f));
    }

    /** Tinted inner highlight driven by an active state (0..1). */
    public static void innerLit(Canvas c, Shape shape, float t) {
        if (t <= 0.004f) {
            inner(c, shape);
            return;
        }
        int base = Theme.DARK ? 0x14FFFFFF : 0x12000000;
        int lit = Colors.withAlpha(Theme.accent, 0x34);
        c.fill(shape, Colors.lerp(base, lit, t));
        c.stroke(shape, 0.8f, Colors.lerp(Colors.alpha(Theme.TEXT, 0.08f), Colors.alpha(Theme.accent, 0.45f), t));
    }

    /** Recessed darker well (album art background). */
    public static void well(Canvas c, Shape shape) {
        c.fill(shape, Colors.alpha(Theme.WELL, Theme.DARK ? 0.75f : 0.6f));
    }

    // ------------------------------------------------------------------ signature accents

    /**
     * Signature glowing vertical accent notch linking headers, active binds, toggles and alerts
     * into one recognizable HUD family.
     */
    public static void notch(Canvas c, float x, float cy, float h, int color, float t) {
        if (t <= 0.01f || h <= 0.5f) {
            return;
        }
        float bh = h * (0.45f + 0.55f * t);
        Shape bar = Shape.rect(x - 1f, cy - bh * 0.5f, 2f, bh, 1f);
        c.shadow(bar, 5f, Colors.alpha(color, 0.45f * t), false);
        if (color == Theme.accent) {
            c.gradientV(bar, Colors.alpha(color, t), Colors.alpha(Theme.ACCENT_2, t));
        } else {
            c.fill(bar, Colors.alpha(color, t));
        }
    }

    /** Soft accent dot with subtle glow (used on status rows and alerts). */
    public static void glowDot(Canvas c, float cx, float cy, float radius, int color, float t) {
        if (t <= 0.01f) {
            return;
        }
        Shape dot = Shape.circle(cx, cy, radius);
        c.shadow(dot, 4.5f, Colors.alpha(color, 0.5f * t), false);
        c.fill(dot, Colors.alpha(color, t));
    }

    /** Backward-compatible active row tick mapped to the signature glowing notch. */
    public static void tick(Canvas c, float x, float cy, float t) {
        notch(c, x, cy, 8f, Theme.accent, t);
    }

    /** Thin horizontal hairline divider fading smoothly at both ends. */
    public static void divider(Canvas c, float x, float y, float w, float a) {
        if (a <= 0.01f || w <= 1f) {
            return;
        }
        int col = Theme.DARK ? Colors.alpha(0xFFFFFFFF, 0.16f * a) : Colors.alpha(Theme.TEXT, 0.14f * a);
        c.fadeLine(Shape.rect(x, y - 0.5f, w, 0.9f), col);
    }

    /** Thin vertical hairline separator fading toward top and bottom. */
    public static void dividerV(Canvas c, float x, float y, float h, float a) {
        if (a <= 0.01f || h <= 1f) {
            return;
        }
        int col = Theme.DARK ? Colors.alpha(0xFFFFFFFF, 0.15f * a) : Colors.alpha(Theme.TEXT, 0.13f * a);
        c.rect(x - 0.45f, y, 0.9f, h, 0.45f, col);
    }

    // ------------------------------------------------------------------ small parts

    /** Minimalist glassy keycap pill lit toward the accent when active. Returns its width. */
    public static float keycap(Canvas c, String key, float x, float cy, float on) {
        float size = 7.2f;
        float w = keycapWidth(key);
        float h = 11.5f;
        int fill = Colors.lerp(Theme.DARK ? 0x16FFFFFF : 0x14000000, Colors.withAlpha(Theme.accent, 0x3A), on);
        int border = Colors.lerp(Theme.DARK ? 0x26FFFFFF : 0x22000000, Colors.withAlpha(Theme.accent, 0x80), on);
        int text = Colors.lerp(Theme.TEXT_DIM, Theme.accent, on);
        Shape s = Shape.rect(x, cy - h * 0.5f, w, h, h * 0.46f);
        if (on > 0.25f) {
            c.shadow(s, 4f, Colors.alpha(Theme.accent, 0.25f * on), false);
        }
        c.fill(s, fill);
        c.stroke(s, 0.75f, border);
        c.textCentered(Fonts.TEXT_BOLD, key, x + w * 0.5f, cy, size, text);
        return w;
    }

    public static float keycapWidth(String key) {
        return Math.max(12.5f, Fonts.TEXT_BOLD.width(key, 7.2f) + 8.5f);
    }

    /**
     * Smooth progress meter with subtle track, trailing ghost bar and glowing gradient fill.
     * Grows from the right edge when {@code fromRight} is true.
     */
    public static void meter(Canvas c, float x, float y, float w, float h, float value, float trail, int color,
                             boolean fromRight) {
        float r = h * 0.5f;
        c.rect(x, y, w, h, r, Theme.DARK ? 0x22FFFFFF : 0x1A000000);
        if (trail > value + 0.002f) {
            float tw = Math.max(h, w * Math.min(1f, trail));
            c.rect(fromRight ? x + w - tw : x, y, tw, h, r, Colors.alpha(0xFFFFFFFF, 0.30f));
        }
        if (value > 0.002f) {
            float fw = Math.max(h, w * Math.min(1f, value));
            float fx = fromRight ? x + w - fw : x;
            Shape fill = Shape.rect(fx, y, fw, h, r);
            if (color == Theme.accent) {
                int end = Colors.lerp(Theme.accent, Theme.ACCENT_2, 0.85f);
                c.shadow(fill, 4.5f, Colors.alpha(Theme.accent, 0.32f), false);
                c.gradientH(fill, fromRight ? end : color, fromRight ? color : end);
            } else {
                c.shadow(fill, 4f, Colors.alpha(color, 0.28f), false);
                c.fill(fill, color);
            }
        }
    }

    /** Value colour by how worrying it is: 0 calm (text), 1 alarming (warn). */
    public static int severity(float t) {
        return Colors.lerp(Theme.TEXT, Theme.WARN, Math.max(0f, Math.min(1f, t)));
    }

    static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }
}
