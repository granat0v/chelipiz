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
 * Unified HUD visual system matched to the client's Liquid Glass ClickGui:
 * - True refracting {@link Material#hud} glass instead of heavy opaque paint, with live presets
 *   (Жидкое стекло / Стелс дым / Кристалл) and fine smoke density control.
 * - Airy single-pass ambient elevation shadow (zero dark soot, zero decorative neon glow clutter).
 * - Smooth macOS-style concave wave notches anchored flush to y=0 (and flush corner waves on edges).
 * - Tactile keycap bevels, crisp circular Apple-Watch-style progress rings, and quiet micro-labels.
 */
public final class HudChrome {
    public static final float R_FRAME = 8f;
    public static final float R_CUT = 3f;
    public static final float R_CELL = 5.5f;
    public static final float R_MICRO = 4f;

    public static final float MICRO_SIZE = 6.5f;
    public static final float MICRO_TRACK = 0.2f;
    public static final float TAG_H = 11f;
    public static final float TAG_SIZE = 6.8f;
    public static final float TAG_TRACK = 0.1f;

    private HudChrome() {
    }

    // ------------------------------------------------------------------ live settings

    private static HudModule cfg() {
        return HudModule.get();
    }

    public static float radius() {
        HudModule m = cfg();
        if (m == null) {
            return R_FRAME;
        }
        float r = m.cornerRadius.getFloat();
        return switch (m.shapeStyle.get()) {
            case HudModule.SHAPE_PILL -> Math.max(r, 11f);
            case HudModule.SHAPE_SHARP -> Math.min(r, 4.5f);
            case HudModule.SHAPE_FLAT -> Math.min(r, 1.5f);
            default -> r;
        };
    }

    public static float cellRadius() {
        return Math.max(1.5f, Math.min(8f, radius() * 0.65f));
    }

    /** Additional smoked tint over the Liquid Glass surface (preset-aware). */
    public static float stealthAlpha() {
        HudModule m = cfg();
        if (m == null) {
            return 0.22f;
        }
        return switch (m.stylePreset.get()) {
            case HudModule.PRESET_STEALTH -> 0.56f;
            case HudModule.PRESET_CRYSTAL -> 0.08f;
            default -> Math.max(0f, Math.min(0.88f, m.bgOpacity.getFloat() / 100f));
        };
    }

    public static float borderOpacity() {
        HudModule m = cfg();
        if (m == null) {
            return 0.12f;
        }
        float raw = m.borderAlpha.getFloat() / 100f;
        return m.stylePreset.is(HudModule.PRESET_CRYSTAL) ? Math.min(0.24f, raw * 1.15f)
                : m.stylePreset.is(HudModule.PRESET_STEALTH) ? raw * 0.72f : raw;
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
        return m == null ? 0.20f : m.shadowStrength.getFloat() / 100f;
    }

    public static float shadowBlur() {
        HudModule m = cfg();
        return m == null ? 16f : m.shadowBlur.getFloat();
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

    // ------------------------------------------------------------------ silhouettes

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

    /** Center macOS Dynamic Notch shape with smooth concave circular fillets on both sides. */
    public static Shape notchShape(float x, float y, float w, float h, float topReach, float bottomR, float earR) {
        float safeTop = Math.max(0f, topReach);
        float edgeY = y - safeTop;
        float br = Math.min(bottomR, Math.min(w * 0.48f, h * 0.85f));
        float er = Math.max(2f, earR);
        return Shape.rect(x, edgeY - 2f, w, h + safeTop + 2f)
                .radii(0f, 0f, br, br)
                .fillet(x - er - 4f, edgeY - 6f, w + (er + 4f) * 2f, 6f, 0f, er);
    }

    /**
     * Flush corner notch flowing out of the top screen bezel AND touching the left or right edge
     * cleanly — leaves zero awkward gap in the screen corner while curving smoothly into open sky.
     */
    public static Shape cornerWaveShape(float x, float y, float w, float h, float topReach, float bottomR,
                                        float earR, boolean leftAnchored) {
        float safeTop = Math.max(0f, topReach);
        float edgeY = y - safeTop;
        float br = Math.min(bottomR, Math.min(w * 0.48f, h * 0.85f));
        float er = Math.max(2f, earR);
        float bodyX = leftAnchored ? x - 2f : x;
        float bodyW = w + 2f;
        float shX = leftAnchored ? bodyX : x - er - 4f;
        float shW = bodyW + er + 4f;
        return Shape.rect(bodyX, edgeY - 2f, bodyW, h + safeTop + 2f)
                .radii(0f, 0f, leftAnchored ? br : 0f, leftAnchored ? 0f : br)
                .fillet(shX, edgeY - 6f, shW, 6f, 0f, er);
    }

    // ------------------------------------------------------------------ surfaces

    public static void frame(Canvas c, float x, float y, float w, float h) {
        frame(c, x, y, w, h, 0, false);
    }

    public static void frame(Canvas c, float x, float y, float w, float h, int accentColor, boolean mirror) {
        Shape box = cardShape(x, y, w, h);
        plate(c, box, true);
        if (accentColor != 0 && accentGlow()) {
            float sweepW = Math.min(box.width(), Math.max(32f, box.width() * 0.42f));
            Shape sweep = Shape.rect(mirror ? box.x() + box.width() - sweepW : box.x(), box.y(), sweepW, box.height(),
                    Math.min(radius(), box.height() * 0.48f));
            c.gradientH(sweep,
                    Colors.alpha(accentColor, mirror ? 0f : 0.08f),
                    Colors.alpha(accentColor, mirror ? 0.08f : 0f));
        }
    }

    public static void wave(Canvas c, float x, float y, float w, float h, float topReach, int accentColor, boolean mirror) {
        if (waveTop()) {
            float br = Math.max(6f, Math.min(12f, radius() + 2f));
            Shape notch = notchShape(x, y, w, h, topReach, br, waveEarRadius());
            plate(c, notch, true);
            drawWaveAccent(c, x, y, w, h, accentColor);
            return;
        }
        if (stripTop()) {
            Shape strip = Shape.rect(x, y - topReach, w, h + topReach).radii(0f, 0f, 3f, 3f);
            plate(c, strip, false);
            float ba = borderOpacity();
            if (ba > 0.005f) {
                c.rect(x, y + h - 0.7f, w, 0.7f, 0f,
                        Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, ba));
            }
            return;
        }
        frame(c, x, y, w, h, accentColor, mirror);
    }

    public static void cornerWave(Canvas c, float x, float y, float w, float h, float topReach, boolean leftAnchored) {
        if (waveTop()) {
            float br = Math.max(6f, Math.min(12f, radius() + 1f));
            plate(c, cornerWaveShape(x, y, w, h, topReach, br, waveEarRadius(), leftAnchored), true);
            return;
        }
        if (stripTop()) {
            Shape strip = Shape.rect(x, y - topReach, w, h + topReach)
                    .radii(0f, 0f, leftAnchored ? 4f : 0f, leftAnchored ? 0f : 4f);
            plate(c, strip, true);
            return;
        }
        frame(c, x, y, w, h, 0, !leftAnchored);
    }

    private static void drawWaveAccent(Canvas c, float x, float y, float w, float h, int accentColor) {
        if (accentColor == 0 || accentNone()) {
            return;
        }
        float bw = Math.min(w - 22f, Math.max(18f, w * 0.36f));
        float bx = x + (w - bw) * 0.5f;
        c.fadeLine(Shape.rect(bx, y + h - 1.0f, bw, 1.0f, 0.5f), Colors.alpha(accentColor, 0.50f));
    }

    /** Primary Liquid Glass surface matched to ClickGui, lightly smoked by {@link #stealthAlpha()}. */
    public static void plate(Canvas c, Shape shape) {
        plate(c, shape, true);
    }

    public static void plate(Canvas c, Shape shape, boolean edge) {
        plateInternal(c, shape, edge, 0f);
    }

    /** Slightly denser hardware-notch variant for the central Dynamic Island. */
    public static void notchPlate(Canvas c, Shape shape) {
        plateInternal(c, shape, true, Theme.DARK ? 0.28f : 0.14f);
    }

    private static void plateInternal(Canvas c, Shape shape, boolean edge, float extraSmoke) {
        if (shadowsEnabled()) {
            float sa = shadowAlpha();
            float sb = shadowBlur();
            c.shadow(shape, sb, Colors.alpha(0xFF000000, sa * (Theme.DARK ? 0.90f : 0.36f)), true);
        }
        if (blurEnabled()) {
            Material.hud(c, shape, Theme.PANEL_TINT);
        }
        float smoke = Math.min(0.92f, stealthAlpha() + extraSmoke);
        if (smoke > 0.01f) {
            int base = Theme.DARK ? Colors.alpha(0xFF0B0E14, smoke)
                    : Colors.alpha(0xFFF6F8FB, Math.min(0.92f, smoke + 0.18f));
            c.fill(shape, base);
        }
        // Whisper-soft top glass specular sheen (identical feel to ClickGui dock/search)
        c.gradientV(shape, Theme.DARK ? Colors.alpha(0xFFFFFFFF, 0.065f) : 0x36FFFFFF, 0x00000000);
        if (hazeEnabled()) {
            c.gradientH(shape, Colors.alpha(Theme.accent, 0.045f), Colors.alpha(Theme.ACCENT_2, 0.045f));
        }
        HudStyle.lightSweep(c, shape);
        bottomUnderglow(c, shape);
        if (edge) {
            float ba = borderOpacity();
            if (ba > 0.005f) {
                c.stroke(shape, 0.65f, Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, ba));
            }
        }
    }

    /**
     * Soft animated ambient underglow gliding gently back and forth along the bottom rim of each
     * panel while breathing in and out — independently phased per panel so the HUD feels alive.
     */
    private static void bottomUnderglow(Canvas c, Shape shape) {
        HudModule m = cfg();
        if (m != null && !m.bottomGlow.enabled()) {
            return;
        }
        float w = shape.width();
        float h = shape.height();
        if (w < 26f || h < 14f) {
            return;
        }
        float intensity = m == null ? 0.42f : m.glowIntensity.getFloat() / 100f;
        float widthFrac = m == null ? 0.58f : m.glowWidth.getFloat() / 100f;
        float speed = m == null ? 0.55f : m.glowSpeed.getFloat();
        String mode = m == null ? "Тема" : m.glowColor.get();

        double t = System.nanoTime() / 1.0e9;
        // Per-panel phase derived from position so adjacent cards never pulse identically
        double phase = shape.x() * 0.017 + shape.y() * 0.031;
        double breathWave = 0.5 + 0.5 * Math.sin(t * Math.max(0.28, speed) * 1.35 + phase);
        float breath = (float) (0.45 + 0.55 * breathWave);
        float travel = speed <= 0.001f ? 0.5f : (float) (0.5 + 0.5 * Math.sin(t * speed * 0.85 + phase * 1.6));

        int col = switch (mode) {
            case "Белый" -> 0xFFFFFFFF;
            case "Перелив" -> Colors.lerp(Theme.accent, Theme.ACCENT_2,
                    (float) (0.5 + 0.5 * Math.sin(t * 0.7 + phase)));
            default -> Theme.accent;
        };

        float inset = Math.min(w * 0.14f, Math.max(5f, radius() * 0.7f));
        float span = Math.max(8f, w - inset * 2f);
        float gw = Math.min(span, Math.max(12f, w * widthFrac));
        float gx = shape.x() + inset + (span - gw) * travel;
        float bottom = shape.y() + h;

        // Soft ambient radial-like wash glowing upwards from the bottom edge
        float washH = Math.min(h * 0.42f, 8f);
        Shape wash = Shape.rect(gx + gw * 0.10f, bottom - washH * 0.7f, gw * 0.80f, washH * 0.75f, washH * 0.35f);
        c.shadow(wash, Math.min(12f, Math.max(6f, h * 0.35f)),
                Colors.alpha(col, Math.min(0.45f, intensity * 0.55f * breath)), false);

        // Razor-clean fading rim highlight sitting right along the bottom edge
        c.fadeLine(Shape.rect(gx, bottom - 1.25f, gw, 1.25f, 0.6f),
                Colors.alpha(col, Math.min(0.95f, intensity * 1.45f * breath)));
    }

    public static void spine(Canvas c, float cx, float cy, float h, float thick, int c1, int c2) {
        if (accentNone() || h <= 1f) {
            return;
        }
        float w = Math.min(thick, 1.4f);
        float r = w * 0.5f;
        c.gradientV(Shape.rect(cx - r, cy - h * 0.5f, w, h, r), c1, c2);
    }

    public static void cellBox(Canvas c, float x, float y, float w, float h, int fill, int border) {
        Shape box = Shape.rect(x, y, w, h, Math.min(cellRadius(), h * 0.45f));
        c.fill(box, fill);
        if ((border >>> 24) != 0) {
            c.stroke(box, 0.6f, border);
        }
    }

    public static void accentBar(Canvas c, float cx, float cy, float h, float thick, int color) {
        spine(c, cx, cy, h, thick, color, Colors.lerp(color, Theme.ACCENT_2, 0.65f));
    }

    public static void softLine(Canvas c, float x, float y, float w, float alpha) {
        if (w <= 4f || alpha <= 0.01f) {
            return;
        }
        int col = Theme.DARK ? Colors.alpha(0xFFFFFFFF, 0.14f * alpha) : Colors.alpha(Theme.TEXT, 0.12f * alpha);
        c.fadeLine(Shape.rect(x, y - 0.35f, w, 0.7f), col);
    }

    public static void dot(Canvas c, float cx, float cy, float alpha) {
        c.circle(cx, cy, 0.95f, Colors.alpha(Theme.TEXT_DIM, (Theme.DARK ? 0.52f : 0.40f) * alpha));
    }

    public static void vSep(Canvas c, float cx, float cy, float h, float alpha) {
        c.rect(cx - 0.32f, cy - h * 0.5f, 0.64f, h, 0.32f,
                Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, 0.15f * alpha));
    }

    public static void orb(Canvas c, float cx, float cy, float d, int color, float on) {
        float r = d * 0.5f;
        if (on > 0.05f) {
            c.circle(cx, cy, r, Colors.alpha(color, on));
        } else {
            c.circle(cx, cy, r, Theme.DARK ? 0x24FFFFFF : 0x1C000000);
        }
    }

    // ------------------------------------------------------------------ Apple Watch radial gauge

    /** Crisp circular complication gauge: subtle track ring + clockwise arc from 12 o'clock. */
    public static void gaugeRing(Canvas c, float cx, float cy, float radius, float strokeW, float ratio, int color) {
        float start = (float) (-Math.PI * 0.5);
        float full = (float) (Math.PI * 2.0);
        c.ring(cx, cy, radius, strokeW, Theme.DARK ? 0x22FFFFFF : 0x18000000);
        float v = Math.max(0f, Math.min(1f, ratio));
        if (v > 0.01f) {
            c.arc(cx, cy, radius + strokeW * 0.5f, start, start + full * v, strokeW, color);
        }
    }

    // ------------------------------------------------------------------ headers & micro labels

    /**
     * Authoritative wide canopy header shared by list widgets (Keybinds, Cooldowns, Effects, Scoreboard):
     * sleek Liquid Glass bar with a crisp small icon, bold title, and muted counter pill — designed to
     * always anchor the top width above narrower cascading rows below.
     */
    public static void canopyHeader(Canvas c, float x, float y, float w, float h, int icon, String title,
                                    String meta, boolean right) {
        Shape bar = Shape.rect(x, y, w, h, Math.min(h * 0.42f, Math.max(5.5f, radius() - 1f)));
        plate(c, bar, true);
        float cy = y + h * 0.5f;
        boolean hasMeta = meta != null && !meta.isEmpty();
        if (right) {
            float tx = x + w - 7.5f;
            if (icon != 0) {
                c.icon(icon, tx - 4.0f, cy, 7.8f, Colors.alpha(Theme.TEXT, 0.80f));
                tx -= 12f;
            }
            c.textRight(Fonts.TEXT_BOLD, title, tx, cy + 0.05f, 7.5f, Colors.alpha(Theme.TEXT, 0.94f));
            if (hasMeta) {
                float mw = Fonts.TEXT_BOLD.width(meta, 6.1f) + 7.5f;
                Shape pill = Shape.rect(x + 5.5f, cy - 4.8f, mw, 9.6f, 4.8f);
                c.fill(pill, Theme.DARK ? 0x18FFFFFF : 0x12000000);
                c.textCentered(Fonts.TEXT_BOLD, meta, x + 5.5f + mw * 0.5f, cy + 0.05f, 6.1f,
                        Colors.alpha(Theme.TEXT_DIM, 0.92f));
            }
        } else {
            float tx = x + 7.5f;
            if (icon != 0) {
                c.icon(icon, tx + 4.0f, cy, 7.8f, Colors.alpha(Theme.TEXT, 0.80f));
                tx += 12f;
            }
            c.text(Fonts.TEXT_BOLD, title, tx, cy + 0.05f, 7.5f, Colors.alpha(Theme.TEXT, 0.94f));
            if (hasMeta) {
                float mw = Fonts.TEXT_BOLD.width(meta, 6.1f) + 7.5f;
                float px = x + w - 5.5f - mw;
                Shape pill = Shape.rect(px, cy - 4.8f, mw, 9.6f, 4.8f);
                c.fill(pill, Theme.DARK ? 0x18FFFFFF : 0x12000000);
                c.textCentered(Fonts.TEXT_BOLD, meta, px + mw * 0.5f, cy + 0.05f, 6.1f,
                        Colors.alpha(Theme.TEXT_DIM, 0.92f));
            }
        }
    }

    /** Quiet floating micro-label seated cleanly above a stack/row inside a translucent smoked pill so it stays legible over sky or birch. */
    public static void microHeader(Canvas c, float x, float y, float w, String title, String meta, boolean right) {
        boolean hasMeta = meta != null && !meta.isEmpty();
        float tw = Fonts.TEXT_BOLD.width(title, 6.2f);
        float mw = hasMeta ? Fonts.TEXT.width(meta, 6.0f) + 5.5f : 0f;
        float pw = tw + mw + 10f;
        float ph = 11f;
        float px = right ? x + w - pw : x;
        float cy = y + ph * 0.5f;
        Shape pill = Shape.rect(px, y, pw, ph, ph * 0.5f);
        if (blurEnabled()) {
            Material.hud(c, pill, Theme.PANEL_TINT);
        }
        c.fill(pill, Theme.DARK ? Colors.alpha(0xFF0A0E14, Math.max(0.36f, stealthAlpha() + 0.14f))
                : Colors.alpha(0xFFF6F8FB, 0.78f));
        float ba = borderOpacity();
        if (ba > 0.005f) {
            c.stroke(pill, 0.5f, Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, ba * 0.85f));
        }
        float tx = px + 5f;
        c.text(Fonts.TEXT_BOLD, title, tx, cy + 0.05f, 6.2f, Colors.alpha(Theme.TEXT, 0.88f));
        if (hasMeta) {
            c.text(Fonts.TEXT, meta, tx + tw + 5.5f, cy + 0.05f, 6.0f, Colors.alpha(Theme.TEXT_DIM, 0.90f));
        }
    }

    /** Tiny smoked backing pill for floating countdown labels under circular complication medals. */
    public static void badgeText(Canvas c, String text, float cx, float cy, float size, int color) {
        float tw = Fonts.TEXT_BOLD.width(text, size);
        float pw = tw + 6.5f;
        float ph = 9.0f;
        Shape pill = Shape.rect(cx - pw * 0.5f, cy - ph * 0.5f, pw, ph, ph * 0.5f);
        c.fill(pill, Theme.DARK ? Colors.alpha(0xFF0A0E14, 0.48f) : Colors.alpha(0xFFF6F8FB, 0.76f));
        c.textCentered(Fonts.TEXT_BOLD, text, cx, cy + 0.05f, size, color);
    }

    public static void titleRow(Canvas c, float x, float y, float w, float h, int icon, String title, String meta,
                                boolean mirror) {
        float cy = y + h * 0.5f;
        if (mirror) {
            c.textRight(Fonts.TEXT_BOLD, title, x + w - 8.5f, cy + 0.05f, 7.2f, Colors.alpha(Theme.TEXT, 0.90f));
            if (meta != null && !meta.isEmpty()) {
                c.text(Fonts.TEXT, meta, x + 8.5f, cy + 0.05f, 6.7f, Colors.alpha(Theme.TEXT_DIM, 0.85f));
            }
        } else {
            c.text(Fonts.TEXT_BOLD, title, x + 8.5f, cy + 0.05f, 7.2f, Colors.alpha(Theme.TEXT, 0.90f));
            if (meta != null && !meta.isEmpty()) {
                c.textRight(Fonts.TEXT, meta, x + w - 8.5f, cy + 0.05f, 6.7f, Colors.alpha(Theme.TEXT_DIM, 0.85f));
            }
        }
    }

    public static float tabWidth(String title, String meta) {
        float mw = meta == null || meta.isEmpty() ? 0f : Fonts.TEXT.width(meta, 6.7f) + 12f;
        return 8.5f + Fonts.TEXT_BOLD.width(title, 7.2f) + mw + 8.5f;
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
        return Fonts.TEXT_BOLD.width(text, 6.2f) + 7f;
    }

    public static float chip(Canvas c, String text, float x, float cy, int bg, int fg) {
        float w = chipWidth(text);
        float h = 10f;
        Shape s = Shape.rect(x, cy - h * 0.5f, w, h, 3.0f);
        c.fill(s, bg);
        c.textCentered(Fonts.TEXT_BOLD, text, x + w * 0.5f, cy + 0.1f, 6.2f, fg);
        return w;
    }

    // ------------------------------------------------------------------ meters & tactile keycaps

    public static void bar(Canvas c, float x, float y, float w, float h, float value, float trail, int color,
                           boolean fromRight) {
        float r = h * 0.5f;
        c.rect(x, y, w, h, r, Theme.DARK ? 0x20FFFFFF : 0x16000000);
        float v = Math.max(0f, Math.min(1f, value));
        float tr = Math.max(v, Math.min(1f, trail));
        if (tr > v + 0.002f) {
            float tw = Math.max(h, w * tr);
            c.rect(fromRight ? x + w - tw : x, y, tw, h, r, Colors.alpha(0xFFFFFFFF, 0.30f));
        }
        if (v > 0.002f) {
            float fw = Math.max(h, w * v);
            float fx = fromRight ? x + w - fw : x;
            c.fill(Shape.rect(fx, y, fw, h, r), color);
        }
    }

    public static float keycapWidth(String key) {
        return Math.max(14f, Fonts.TEXT_BOLD.width(key, 6.2f) + 8f);
    }

    /** Tactile physical-style keycap with subtle upper bevel highlight and quiet recessed bottom. */
    public static float keycap(Canvas c, String key, float x, float cy, float on) {
        float w = keycapWidth(key);
        float h = 11.5f;
        float y = cy - h * 0.5f;
        float r = 3.0f;
        Shape cap = Shape.rect(x, y, w, h, r);
        int fill = Colors.lerp(Theme.DARK ? 0x1AFFFFFF : 0x14000000,
                Theme.DARK ? 0x36FFFFFF : Colors.alpha(Theme.accent, 0.24f), on);
        int border = Colors.lerp(Theme.DARK ? 0x22FFFFFF : 0x1C000000,
                Theme.DARK ? 0x52FFFFFF : Colors.alpha(Theme.accent, 0.48f), on);
        int text = Colors.lerp(Colors.alpha(Theme.TEXT, 0.72f), 0xFFFFFFFF, on);
        c.fill(cap, fill);
        // Subtle 1px top highlight bevel + quiet bottom lip (tactile real key feel)
        c.rect(x + 2f, y + 0.55f, w - 4f, 0.65f, 0.32f,
                Colors.alpha(0xFFFFFFFF, 0.14f + 0.14f * on));
        c.rect(x + 1.5f, y + h - 0.9f, w - 3f, 0.7f, 0.35f, Colors.alpha(0xFF000000, 0.26f));
        c.stroke(cap, 0.55f, border);
        c.textCentered(Fonts.TEXT_BOLD, key, x + w * 0.5f, cy - 0.1f, 6.2f, text);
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
