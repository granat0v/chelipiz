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
 * Sharp, architectural HUD design system ("Faceted Glass Instrument").
 * Replaces soft rounded pills with crisp faceted Liquid Glass plates (2–2.5 px corners),
 * viewfinder corner brackets, Braun-style uppercase index tags, Swiss tracked micro-labels,
 * mechanical keycaps, square status LEDs and segmented tick bars.
 */
public final class HudChrome {
    /** Outer glass plate corner radius (faceted, crisp, non-pill). */
    public static final float R_FRAME = 2.5f;
    /** Inner cells, keycaps, cover art, item slots. */
    public static final float R_CELL = 1.5f;
    /** Tags, progress segments, ticks. */
    public static final float R_MICRO = 1f;

    public static final float MICRO_SIZE = 6.2f;
    public static final float MICRO_TRACK = 0.85f;
    public static final float TAG_H = 11.5f;
    public static final float TAG_SIZE = 6.4f;
    public static final float TAG_TRACK = 0.8f;

    private static final float SHADOW_BLUR = 14f;

    private HudChrome() {
    }

    // ------------------------------------------------------------------ glass plates

    /** Faceted Liquid Glass plate with crisp hairline edge and subtle viewfinder brackets. */
    public static void frame(Canvas c, float x, float y, float w, float h) {
        frame(c, x, y, w, h, 0, true);
    }

    /** Faceted Liquid Glass plate; {@code bracketColor == 0} uses the neutral crisp technical rim. */
    public static void frame(Canvas c, float x, float y, float w, float h, int bracketColor, boolean showBrackets) {
        Shape box = Shape.rect(x, y, w, h, R_FRAME);
        plate(c, box);
        if (showBrackets && w >= 18f && h >= 14f) {
            int col = bracketColor != 0 ? Colors.alpha(bracketColor, 0.82f)
                    : Colors.alpha(Theme.DARK ? 0xFFFFFFFF : Theme.TEXT, 0.42f);
            brackets(c, x, y, w, h, Math.min(5.5f, Math.min(w, h) * 0.28f), 1f, col);
        }
    }

    /** Arbitrary faceted glass shape (used for merged/filleted bodies). */
    public static void plate(Canvas c, Shape shape) {
        plate(c, shape, true);
    }

    public static void plate(Canvas c, Shape shape, boolean edge) {
        c.shadow(shape, SHADOW_BLUR, Colors.alpha(Theme.SHADOW, Theme.DARK ? 0.56f : 0.34f), true);
        Material.hud(c, shape, Theme.PANEL_TINT);
        if (!Material.hudGlass() && Theme.DARK) {
            c.gradientV(shape, 0x0AFFFFFF, 0x00FFFFFF);
        }
        HudStyle.lightSweep(c, shape);
        if (edge) {
            c.stroke(shape, 0.75f, Theme.DARK ? 0x22FFFFFF : 0x24000000);
        }
    }

    /** Four sharp viewfinder L-brackets hugging the outer corners of a rectangle. */
    public static void brackets(Canvas c, float x, float y, float w, float h, float len, float t, int color) {
        float l = Math.max(2f, len);
        // top-left
        c.rect(x, y, l, t, 0f, color);
        c.rect(x, y, t, l, 0f, color);
        // top-right
        c.rect(x + w - l, y, l, t, 0f, color);
        c.rect(x + w - t, y, t, l, 0f, color);
        // bottom-left
        c.rect(x, y + h - t, l, t, 0f, color);
        c.rect(x, y + h - l, t, l, 0f, color);
        // bottom-right
        c.rect(x + w - l, y + h - t, l, t, 0f, color);
        c.rect(x + w - t, y + h - l, t, l, 0f, color);
    }

    /** Crisp inner cell box (for item slots, portrait frames, cover art). */
    public static void cellBox(Canvas c, float x, float y, float w, float h, int fill, int border) {
        Shape box = Shape.rect(x, y, w, h, R_CELL);
        c.fill(box, fill);
        c.stroke(box, 0.75f, border);
    }

    /** Solid crisp vertical rail (left or right structural bar). */
    public static void railV(Canvas c, float x, float y, float h, float thick, int color) {
        c.rect(x, y, thick, h, 0f, color);
    }

    /** Solid crisp horizontal grid line. */
    public static void gridH(Canvas c, float x, float y, float w, int color) {
        c.rect(x, y, w, 0.75f, 0f, color);
    }

    public static void gridH(Canvas c, float x, float y, float w) {
        gridH(c, x, y, w, Theme.DARK ? 0x1EFFFFFF : 0x1C000000);
    }

    /** Solid crisp vertical grid line. */
    public static void gridV(Canvas c, float x, float y, float h, int color) {
        c.rect(x, y, 0.75f, h, 0f, color);
    }

    public static void gridV(Canvas c, float x, float y, float h) {
        gridV(c, x, y, h, Theme.DARK ? 0x1EFFFFFF : 0x1C000000);
    }

    // ------------------------------------------------------------------ Swiss typography & tags

    public static String upper(String s) {
        return s == null ? "" : s.toUpperCase(Locale.ROOT);
    }

    public static float trackedWidth(SdfFont font, String text, float size, float tracking) {
        if (text == null || text.isEmpty()) {
            return 0f;
        }
        float w = 0f;
        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            String ch = new String(Character.toChars(cp));
            w += font.width(ch, size);
            if (i < text.length()) {
                w += tracking;
            }
        }
        return w;
    }

    public static float tracked(Canvas c, SdfFont font, String text, float x, float cy, float size, float tracking, int color) {
        if (text == null || text.isEmpty()) {
            return 0f;
        }
        float px = x;
        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            String ch = new String(Character.toChars(cp));
            px += c.text(font, ch, px, cy, size, color);
            if (i < text.length()) {
                px += tracking;
            }
        }
        return px - x;
    }

    public static float trackedRight(Canvas c, SdfFont font, String text, float right, float cy, float size, float tracking, int color) {
        float w = trackedWidth(font, text, size, tracking);
        return tracked(c, font, text, right - w, cy, size, tracking, color);
    }

    public static float micro(Canvas c, String text, float x, float cy, int color) {
        return tracked(c, Fonts.TEXT_BOLD, upper(text), x, cy, MICRO_SIZE, MICRO_TRACK, color);
    }

    public static float microRight(Canvas c, String text, float right, float cy, int color) {
        return trackedRight(c, Fonts.TEXT_BOLD, upper(text), right, cy, MICRO_SIZE, MICRO_TRACK, color);
    }

    public static float microWidth(String text) {
        return trackedWidth(Fonts.TEXT_BOLD, upper(text), MICRO_SIZE, MICRO_TRACK);
    }

    public static float tagWidth(String text) {
        return trackedWidth(Fonts.TEXT_BOLD, upper(text), TAG_SIZE, TAG_TRACK) + 8f;
    }

    /** Crisp inlaid Braun/Teenage-Engineering style uppercase label badge. */
    public static float tag(Canvas c, String text, float x, float cy, int bg, int fg) {
        String u = upper(text);
        float tw = trackedWidth(Fonts.TEXT_BOLD, u, TAG_SIZE, TAG_TRACK);
        float w = tw + 8f;
        c.rect(x, cy - TAG_H * 0.5f, w, TAG_H, R_MICRO, bg);
        tracked(c, Fonts.TEXT_BOLD, u, x + 4f, cy + 0.15f, TAG_SIZE, TAG_TRACK, fg);
        return w;
    }

    /**
     * Header band for sharp instrument blocks: tinted top strip, solid accent index tag,
     * optional right-aligned count/meta text, and a razor-sharp bottom rule.
     */
    public static void headerBand(Canvas c, float x, float y, float w, float h, String label, String meta,
                                  int tagBg, int tagFg, boolean mirror) {
        c.rect(x + 0.5f, y + 0.5f, w - 1f, h - 0.5f, 0f, Theme.DARK ? 0x16FFFFFF : 0x12000000);
        float cy = y + h * 0.5f;
        float tw = tagWidth(label);
        if (mirror) {
            tag(c, label, x + w - 4f - tw, cy, tagBg, tagFg);
            if (meta != null && !meta.isEmpty()) {
                c.text(Fonts.TEXT_BOLD, meta, x + 6f, cy + 0.15f, 7.2f, Theme.TEXT_DIM);
            }
        } else {
            tag(c, label, x + 4f, cy, tagBg, tagFg);
            if (meta != null && !meta.isEmpty()) {
                c.textRight(Fonts.TEXT_BOLD, meta, x + w - 6f, cy + 0.15f, 7.2f, Theme.TEXT_DIM);
            }
        }
        gridH(c, x, y + h, w);
    }

    // ------------------------------------------------------------------ meters, LEDs, mechanical keycaps

    /**
     * Sharp segmented progress bar built from discrete rectangular tick blocks.
     * Shows a ghost trail where health or cooldown recently dropped.
     */
    public static void segmentedBar(Canvas c, float x, float y, float w, float h, int segments,
                                    float value, float trail, int color, boolean fromRight) {
        int n = Math.max(2, segments);
        float gap = w / n < 5f ? 1f : 1.5f;
        float segW = Math.max(1f, (w - gap * (n - 1)) / n);
        float v = Math.max(0f, Math.min(1f, value));
        float tr = Math.max(v, Math.min(1f, trail));
        int empty = Theme.DARK ? 0x20FFFFFF : 0x1B000000;
        int ghost = Colors.alpha(0xFFFFFFFF, 0.36f);
        boolean useGrad = color == Theme.accent;
        for (int i = 0; i < n; i++) {
            int idx = fromRight ? n - 1 - i : i;
            float sx = x + idx * (segW + gap);
            float f0 = i / (float) n;
            float f1 = (i + 1) / (float) n;
            c.rect(sx, y, segW, h, R_MICRO * 0.5f, empty);
            if (tr > f0 + 0.001f) {
                float part = Math.min(1f, (tr - f0) / (f1 - f0));
                float pw = segW * part;
                float px = fromRight ? sx + segW - pw : sx;
                c.rect(px, y, pw, h, R_MICRO * 0.5f, ghost);
            }
            if (v > f0 + 0.001f) {
                float part = Math.min(1f, (v - f0) / (f1 - f0));
                float pw = segW * part;
                float px = fromRight ? sx + segW - pw : sx;
                int segCol = useGrad ? Colors.lerp(Theme.accent, Theme.ACCENT_2, i / (float) Math.max(1, n - 1)) : color;
                if (part > 0.35f) {
                    c.shadow(Shape.rect(px, y, pw, h, 0f), 3.5f, Colors.alpha(segCol, 0.30f), false);
                }
                c.rect(px, y, pw, h, R_MICRO * 0.5f, segCol);
            }
        }
    }

    /** Flat crisp linear progress rail with square ends. */
    public static void railBar(Canvas c, float x, float y, float w, float h, float value, float trail, int color,
                               boolean fromRight) {
        c.rect(x, y, w, h, 0f, Theme.DARK ? 0x20FFFFFF : 0x1B000000);
        float v = Math.max(0f, Math.min(1f, value));
        float tr = Math.max(v, Math.min(1f, trail));
        if (tr > v + 0.002f) {
            float tw = w * tr;
            c.rect(fromRight ? x + w - tw : x, y, tw, h, 0f, Colors.alpha(0xFFFFFFFF, 0.34f));
        }
        if (v > 0.002f) {
            float fw = Math.max(1.5f, w * v);
            float fx = fromRight ? x + w - fw : x;
            Shape fill = Shape.rect(fx, y, fw, h, 0f);
            if (color == Theme.accent) {
                int end = Colors.lerp(Theme.accent, Theme.ACCENT_2, 0.9f);
                c.gradientH(fill, fromRight ? end : color, fromRight ? color : end);
            } else {
                c.fill(fill, color);
            }
        }
    }

    /** Square LED status indicator: hollow outline when off, luminous filled block when on. */
    public static void led(Canvas c, float cx, float cy, float size, int color, float on) {
        float hs = size * 0.5f;
        Shape box = Shape.rect(cx - hs, cy - hs, size, size, 0.5f);
        if (on > 0.05f) {
            c.shadow(box, 4f, Colors.alpha(color, 0.45f * on), false);
            c.fill(box, Colors.alpha(color, on));
        }
        c.stroke(box, 0.8f, Colors.lerp(Theme.DARK ? 0x44FFFFFF : 0x44000000, color, on));
    }

    public static float keycapWidth(String key) {
        return Math.max(14f, Fonts.TEXT_BOLD.width(key, 6.8f) + 8.5f);
    }

    /** Mechanical flat keycap with a pronounced bottom skirt lip. */
    public static float keycap(Canvas c, String key, float x, float cy, float on) {
        float w = keycapWidth(key);
        float h = 12f;
        float top = cy - h * 0.5f;
        int skirt = Colors.lerp(Theme.DARK ? 0x44000000 : 0x33000000, Colors.withAlpha(Theme.accent, 0x99), on);
        int face = Colors.lerp(Theme.DARK ? 0x20FFFFFF : 0x16000000, Colors.withAlpha(Theme.accent, 0x42), on);
        int border = Colors.lerp(Theme.DARK ? 0x38FFFFFF : 0x30000000, Colors.withAlpha(Theme.accent, 0xCC), on);
        int text = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, on);
        // bottom skirt lip gives the tactile keycap silhouette
        c.rect(x, top + 1.5f, w, h - 0.5f, R_CELL, skirt);
        Shape cap = Shape.rect(x, top, w, h - 1.5f, R_CELL);
        c.fill(cap, face);
        c.stroke(cap, 0.75f, border);
        c.textCentered(Fonts.TEXT_BOLD, key, x + w * 0.5f, top + (h - 1.5f) * 0.5f + 0.1f, 6.8f, text);
        return w;
    }
}
