package zombie.client.hud;

import zombie.client.module.impl.HudModule;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.Material;
import zombie.client.ui.Theme;

import java.util.Locale;

/**
 * "Stealth Wave" HUD visual system (concept #30 + macOS liquid wave notches):
 * - Quiet, low-noise smoked matte glass (default 56% density) with layered soft ambient shadows.
 * - Dynamic concave macOS-style notch fillets hugging only the top screen regions that contain
 *   elements, leaving empty sky completely untouched.
 * - Live customization driven by {@link HudModule} (radius, density, blur, hairline rim, shadow
 *   depth/softness, wave ear radius, accent edge mode, optional faint haze).
 */
public final class HudChrome {
    /** Default corner radius constants kept for external callers (HudEditor, HudStyle). */
    public static final float R_FRAME = 7f;
    public static final float R_CUT = 3f;
    public static final float R_CELL = 5f;
    public static final float R_MICRO = 3.5f;

    public static final float MICRO_SIZE = 6.6f;
    public static final float MICRO_TRACK = 0.2f;
    public static final float TAG_H = 11f;
    public static final float TAG_SIZE = 7.0f;
    public static final float TAG_TRACK = 0.1f;

    private HudChrome() {
    }

    // ------------------------------------------------------------------ live settings

    private static HudModule cfg() {
        return HudModule.get();
    }

    /** Active corner radius respecting both the shape preset and fine slider. */
    public static float radius() {
        HudModule m = cfg();
        if (m == null) {
            return R_FRAME;
        }
        float r = m.cornerRadius.getFloat();
        return switch (m.shapeStyle.get()) {
            case HudModule.SHAPE_PILL -> Math.max(r, 10f);
            case HudModule.SHAPE_SHARP -> Math.min(r, 4f);
            case HudModule.SHAPE_FLAT -> Math.min(r, 1.5f);
            default -> r;
        };
    }

    public static float cellRadius() {
        return Math.max(1f, Math.min(R_CELL + 2f, radius() * 0.72f));
    }

    /** Smoked matte fill density (0..0.92). Default 0.60 matches clean Stealth Matte. */
    public static float stealthAlpha() {
        HudModule m = cfg();
        return m == null ? 0.60f : Math.max(0f, Math.min(0.94f, m.bgOpacity.getFloat() / 100f));
    }

    public static float borderOpacity() {
        HudModule m = cfg();
        return m == null ? 0.07f : Math.max(0f, Math.min(0.45f, m.borderAlpha.getFloat() / 100f));
    }

    public static boolean blurEnabled() {
        HudModule m = cfg();
        return m == null || m.glassBlur.enabled();
    }

    public static boolean shadowsEnabled() {
        HudModule m = cfg();
        return m == null || m.shadows.enabled();
    }

    public static float shadowAlpha() {
        HudModule m = cfg();
        return m == null ? 0.26f : m.shadowStrength.getFloat() / 100f;
    }

    public static float shadowBlur() {
        HudModule m = cfg();
        return m == null ? 18f : m.shadowBlur.getFloat();
    }

    public static float waveEarRadius() {
        HudModule m = cfg();
        return m == null ? 9f : m.waveRadius.getFloat();
    }

    public static boolean waveTop() {
        HudModule m = cfg();
        return m == null || m.isTopWave();
    }

    public static boolean stripTop() {
        HudModule m = cfg();
        return m != null && m.isTopStrip();
    }

    public static boolean hugTopEdge() {
        HudModule m = cfg();
        return m != null && m.hugTop.enabled() && !m.topStyle.is(HudModule.TOP_ISLANDS);
    }

    public static boolean accentThin() {
        HudModule m = cfg();
        return m != null && m.accentEdge.is(HudModule.ACCENT_THIN);
    }

    public static boolean accentGlow() {
        HudModule m = cfg();
        return m != null && m.accentEdge.is(HudModule.ACCENT_GLOW);
    }

    public static boolean accentNone() {
        HudModule m = cfg();
        return m == null || m.accentEdge.is(HudModule.ACCENT_NONE);
    }

    public static boolean hazeEnabled() {
        HudModule m = cfg();
        return m != null && m.tintGlow.enabled();
    }

    // ------------------------------------------------------------------ clean shapes

    /** Uniform rounded stealth card silhouette (also keeps petal/petalR signatures for safety). */
    public static Shape cardShape(float x, float y, float w, float h) {
        float lim = Math.min(w, h) * 0.48f;
        return Shape.rect(x, y, w, h, Math.min(radius(), lim));
    }

    public static Shape petal(float x, float y, float w, float h, float big, float small) {
        return cardShape(x, y, w, h);
    }

    public static Shape petalR(float x, float y, float w, float h, float big, float small) {
        return cardShape(x, y, w, h);
    }

    /**
     * macOS-style Dynamic Wave Notch shape: drops cleanly out of the top screen edge with concave
     * circular fillets ("ears") on both sides.
     *
     * @param topReach distance from local {@code y} upward to the top screen edge (usually 6..12)
     */
    public static Shape notchShape(float x, float y, float w, float h, float topReach, float bottomR, float earR) {
        float safeTop = Math.max(0f, topReach);
        float edgeY = y - safeTop;
        float br = Math.min(bottomR, Math.min(w * 0.48f, h * 0.85f));
        float er = Math.max(2f, earR);
        // Body extends 2px above the screen edge; the shoulder's bottom sits EXACTLY on y_screen=0
        // so roundUnion paints crisp, full concave macOS wave fillets curving out of the top bezel.
        return Shape.rect(x, edgeY - 2f, w, h + safeTop + 2f)
                .radii(0f, 0f, br, br)
                .fillet(x - er - 4f, edgeY - 6f, w + (er + 4f) * 2f, 6f, 0f, er);
    }

    // ------------------------------------------------------------------ surfaces

    /** Standard floating Stealth Matte panel with layered soft shadow and subtle rim. */
    public static void frame(Canvas c, float x, float y, float w, float h) {
        frame(c, x, y, w, h, 0, false);
    }

    public static void frame(Canvas c, float x, float y, float w, float h, int accentColor, boolean mirror) {
        Shape box = cardShape(x, y, w, h);
        plate(c, box, true);
        drawAccentWash(c, box, accentColor, mirror);
    }

    /**
     * Top-edge element surface honoring the live {@code Стиль верха} setting:
     * - {@code Волна macOS}: smooth concave notch flowing straight out of y = 0
     * - {@code Островки}: soft floating Stealth Matte card
     * - {@code Полоса}: crisp flat top strip with subtle bottom hairline
     */
    public static void wave(Canvas c, float x, float y, float w, float h, float topReach, int accentColor, boolean mirror) {
        if (waveTop()) {
            float br = Math.max(5f, Math.min(12f, radius() + 2f));
            float er = waveEarRadius();
            Shape notch = notchShape(x, y, w, h, topReach, br, er);
            plate(c, notch, true);
            if (accentColor != 0 && !accentNone()) {
                float bw = Math.min(w - 20f, Math.max(18f, w * 0.44f));
                float bx = x + (w - bw) * 0.5f;
                Shape line = Shape.rect(bx, y + h - 1.2f, bw, 1.2f, 0.6f);
                if (accentGlow()) {
                    c.shadow(line, 9f, Colors.alpha(accentColor, 0.52f), false);
                }
                c.fadeLine(line, Colors.alpha(Colors.lerp(accentColor, Theme.ACCENT_2, 0.35f), 0.62f));
            }
            return;
        }
        if (stripTop()) {
            Shape strip = Shape.rect(x, y - topReach, w, h + topReach).radii(0f, 0f, 3f, 3f);
            plate(c, strip, false);
            float ba = borderOpacity();
            if (ba > 0.005f) {
                c.rect(x, y + h - 0.8f, w, 0.8f, 0f,
                        Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, ba * 1.4f));
            }
            drawAccentWash(c, strip, accentColor, mirror);
            return;
        }
        frame(c, x, y, w, h, accentColor, mirror);
    }

    /** Deep smoked Stealth Matte glass backing with soft dual-layer shadow and quiet hairline rim. */
    public static void plate(Canvas c, Shape shape) {
        plate(c, shape, true);
    }

    public static void plate(Canvas c, Shape shape, boolean edge) {
        if (shadowsEnabled()) {
            float sa = shadowAlpha();
            float sb = shadowBlur();
            // Single clean, airy elevation shadow — no muddy dark soot halo
            c.shadow(shape, sb, Colors.alpha(0xFF000000, sa * (Theme.DARK ? 0.85f : 0.40f)), true);
        }
        float d = stealthAlpha();
        if (blurEnabled() && d > 0.02f) {
            Material.hud(c, shape, Theme.PANEL_TINT);
        }
        if (d > 0.01f) {
            int base = Theme.DARK ? Colors.alpha(0xFF0A0C10, d) : Colors.alpha(0xFFF3F5F8, Math.min(0.92f, d + 0.16f));
            c.fill(shape, base);
            c.gradientV(shape, Theme.DARK ? Colors.alpha(0xFFFFFFFF, 0.035f * d) : 0x26FFFFFF, 0x00000000);
        }
        if (hazeEnabled()) {
            c.gradientH(shape, Colors.alpha(Theme.accent, 0.05f), Colors.alpha(Theme.ACCENT_2, 0.05f));
        }
        HudStyle.lightSweep(c, shape);
        if (edge) {
            float ba = borderOpacity();
            if (ba > 0.005f) {
                c.stroke(shape, 0.6f, Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, ba));
            }
        }
    }

    private static void drawAccentWash(Canvas c, Shape box, int accentColor, boolean mirror) {
        if (accentColor == 0 || accentNone()) {
            return;
        }
        if (accentGlow()) {
            float sweepW = Math.min(box.width(), Math.max(36f, box.width() * 0.48f));
            Shape sweep = Shape.rect(mirror ? box.x() + box.width() - sweepW : box.x(), box.y(), sweepW, box.height(),
                    Math.min(radius(), box.height() * 0.48f));
            c.gradientH(sweep,
                    Colors.alpha(accentColor, mirror ? 0f : 0.12f),
                    Colors.alpha(accentColor, mirror ? 0.12f : 0f));
        }
    }

    /** Delicate vertical accent spine bar (respects global accent edge setting). */
    public static void spine(Canvas c, float cx, float cy, float h, float thick, int c1, int c2) {
        if (accentNone() || h <= 1f) {
            return;
        }
        float w = Math.min(thick, 1.5f);
        float r = w * 0.5f;
        Shape bar = Shape.rect(cx - r, cy - h * 0.5f, w, h, r);
        c.gradientV(bar, c1, c2);
    }

    /** Soft nested chip container. */
    public static void cellBox(Canvas c, float x, float y, float w, float h, int fill, int border) {
        Shape box = Shape.rect(x, y, w, h, Math.min(cellRadius(), h * 0.45f));
        c.fill(box, fill);
        if ((border >>> 24) != 0) {
            c.stroke(box, 0.65f, border);
        }
    }

    public static void accentBar(Canvas c, float cx, float cy, float h, float thick, int color) {
        spine(c, cx, cy, h, thick, color, Colors.lerp(color, Theme.ACCENT_2, 0.65f));
    }

    /** Soft horizontal fade divider. */
    public static void softLine(Canvas c, float x, float y, float w, float alpha) {
        if (w <= 4f || alpha <= 0.01f) {
            return;
        }
        int col = Theme.DARK ? Colors.alpha(0xFFFFFFFF, 0.14f * alpha) : Colors.alpha(Theme.TEXT, 0.12f * alpha);
        c.fadeLine(Shape.rect(x, y - 0.35f, w, 0.7f), col);
    }

    /** Subtle dot separator. */
    public static void dot(Canvas c, float cx, float cy, float alpha) {
        c.circle(cx, cy, 1.0f, Colors.alpha(Theme.TEXT_DIM, (Theme.DARK ? 0.48f : 0.40f) * alpha));
    }

    /** Subtle vertical divider matching macOS menu bar rhythm. */
    public static void vSep(Canvas c, float cx, float cy, float h, float alpha) {
        c.rect(cx - 0.35f, cy - h * 0.5f, 0.7f, h, 0.35f,
                Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, 0.15f * alpha));
    }

    /** Clean quiet status dot — zero neon halo. */
    public static void orb(Canvas c, float cx, float cy, float d, int color, float on) {
        float r = d * 0.5f;
        if (on > 0.05f) {
            c.circle(cx, cy, r, Colors.alpha(color, on));
        } else {
            c.circle(cx, cy, r, Theme.DARK ? 0x26FFFFFF : 0x1E000000);
        }
    }

    // ------------------------------------------------------------------ quiet header row

    /** Quiet macOS/Linear header inside a card: crisp title + subtle right meta counter. */
    public static void titleRow(Canvas c, float x, float y, float w, float h, int icon, String title, String meta,
                                boolean mirror) {
        float cy = y + h * 0.5f;
        if (mirror) {
            c.textRight(Fonts.TEXT_BOLD, title, x + w - 8f, cy + 0.1f, 7.2f, Colors.alpha(Theme.TEXT, 0.88f));
            if (meta != null && !meta.isEmpty()) {
                c.text(Fonts.TEXT, meta, x + 8f, cy + 0.1f, 6.8f, Colors.alpha(Theme.TEXT_DIM, 0.85f));
            }
        } else {
            c.text(Fonts.TEXT_BOLD, title, x + 8f, cy + 0.1f, 7.2f, Colors.alpha(Theme.TEXT, 0.88f));
            if (meta != null && !meta.isEmpty()) {
                c.textRight(Fonts.TEXT, meta, x + w - 8f, cy + 0.1f, 6.8f, Colors.alpha(Theme.TEXT_DIM, 0.85f));
            }
        }
    }

    public static float tabWidth(String title, String meta) {
        float mw = meta == null || meta.isEmpty() ? 0f : Fonts.TEXT.width(meta, 6.8f) + 12f;
        return 8f + Fonts.TEXT_BOLD.width(title, 7.2f) + mw + 8f;
    }

    public static void tab(Canvas c, float x, float y, float w, float h, int icon, String title, String meta,
                           boolean mirror) {
        Shape pill = cardShape(x, y, w, h);
        plate(c, pill, true);
        titleRow(c, x, y, w, h, icon, title, meta, mirror);
    }

    public static float titleMinWidth(String title, String meta) {
        return tabWidth(title, meta);
    }

    public static float chipWidth(String text) {
        return Fonts.TEXT_BOLD.width(text, 6.4f) + 7f;
    }

    public static float chip(Canvas c, String text, float x, float cy, int bg, int fg) {
        float w = chipWidth(text);
        float h = 10.5f;
        Shape s = Shape.rect(x, cy - h * 0.5f, w, h, 3.2f);
        c.fill(s, bg);
        c.textCentered(Fonts.TEXT_BOLD, text, x + w * 0.5f, cy + 0.1f, 6.4f, fg);
        return w;
    }

    // ------------------------------------------------------------------ meters & keycaps

    /** Razor-clean matte progress meter — zero glow clutter, crisp trailing ghost bar. */
    public static void bar(Canvas c, float x, float y, float w, float h, float value, float trail, int color,
                           boolean fromRight) {
        float r = h * 0.5f;
        c.rect(x, y, w, h, r, Theme.DARK ? 0x1EFFFFFF : 0x16000000);
        float v = Math.max(0f, Math.min(1f, value));
        float tr = Math.max(v, Math.min(1f, trail));
        if (tr > v + 0.002f) {
            float tw = Math.max(h, w * tr);
            c.rect(fromRight ? x + w - tw : x, y, tw, h, r, Colors.alpha(0xFFFFFFFF, 0.28f));
        }
        if (v > 0.002f) {
            float fw = Math.max(h, w * v);
            float fx = fromRight ? x + w - fw : x;
            Shape fill = Shape.rect(fx, y, fw, h, r);
            c.fill(fill, color);
        }
    }

    public static float keycapWidth(String key) {
        return Math.max(14f, Fonts.TEXT_BOLD.width(key, 6.4f) + 7.5f);
    }

    /** Crisp minimal macOS/Linear keycap — zero glow smudge. */
    public static float keycap(Canvas c, String key, float x, float cy, float on) {
        float w = keycapWidth(key);
        float h = 11.5f;
        float r = 3.0f;
        Shape cap = Shape.rect(x, cy - h * 0.5f, w, h, r);
        int fill = Colors.lerp(Theme.DARK ? 0x14FFFFFF : 0x10000000,
                Theme.DARK ? 0x2EFFFFFF : Colors.alpha(Theme.accent, 0.20f), on);
        int border = Colors.lerp(Theme.DARK ? 0x1CFFFFFF : 0x18000000,
                Theme.DARK ? 0x42FFFFFF : Colors.alpha(Theme.accent, 0.45f), on);
        int text = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, on);
        c.fill(cap, fill);
        c.stroke(cap, 0.6f, border);
        c.textCentered(Fonts.TEXT_BOLD, key, x + w * 0.5f, cy + 0.05f, 6.4f, text);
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
