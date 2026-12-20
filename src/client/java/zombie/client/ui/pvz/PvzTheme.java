package zombie.client.ui.pvz;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;

/**
 * Clean unslopped dark-obsidian design system: GPU-rendered neon energy waves along both edges
 * of the viewport, calm matte-glass surfaces with true Gaussian {@link Canvas#shadow} bloom,
 * crisp {@code Unbounded Medium} brand mark, and clean {@code NT Somic} typography.
 */
public final class PvzTheme {
    public static final int OUTLINE = 0xFF080C0D;
    public static final int BG_TOP = 0xFF070B0C;
    public static final int BG_BOT = 0xFF050809;
    public static final int BG_MID = 0xFF0D1415;

    public static final int LIME_GLOW = 0xFF4BE8B5;
    public static final int GRASS_BRIGHT = 0xFF4BE8B5;
    public static final int GRASS_MID = 0xFF2FA88A;
    public static final int PVZ_GREEN = 0xFF4BE8B5;
    public static final int GOLD = 0xFFE6C87A;
    public static final int INFO = 0xFF5DC4E8;
    public static final int DANGER = 0xFFE8636A;
    public static final int BONE_TEXT = 0xFFEFF5F3;
    public static final int MUTED_TEXT = 0xFF839694;

    private PvzTheme() {
    }

    public static int accent() {
        return Theme.accent != 0 ? Theme.accent : LIME_GLOW;
    }

    public static int accent2() {
        return Theme.ACCENT_2 != 0 ? Theme.ACCENT_2 : 0xFF1CB4DC;
    }

    public static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    // ------------------------------------------------------------------ GPU neon-wave backdrop

    /**
     * Deep matte obsidian canvas framed by luminous flowing neon waves on both sides
     * (evaluated analytically in {@code ui.fsh} wallpaper mode 4 with multi-stage bloom and dither).
     */
    public static void drawBackdrop(Canvas c, float w, float h, float time, float mouseX, float mouseY, float dim) {
        int acc = Colors.alpha(accent(), 1.0f);
        int secondary = Colors.alpha(accent2(), 1.0f);
        c.wallpaper(0f, 0f, w, h, 4, time, acc, secondary);
        if (dim > 0.001f) {
            c.rect(0f, 0f, w, h, 0f, Colors.alpha(0xFF040708, dim * 0.44f));
        }
    }

    // ------------------------------------------------------------------ clean brand mark

    public static void drawZombieLogo(Canvas c, float x, float y, float scale) {
        drawZombieLogo(c, x, y, scale, 0f);
    }

    /** Confident, unadorned brand mark with soft real Gaussian glow underneath. */
    public static void drawZombieLogo(Canvas c, float x, float y, float scale, float time) {
        int acc = accent();
        c.pushScale(x, y, scale);

        float wWord = Fonts.BRAND.width("Zombie", 34f);
        float breath = 0.88f + 0.12f * (float) Math.sin(time * 1.4f);
        c.shadow(Shape.rect(x + 2f, y - 4f, wWord * 0.92f, 22f, 11f), 34f,
                Colors.alpha(acc, 0.22f * breath), false);
        c.text(Fonts.BRAND, "Zombie", x, y, 34f, BONE_TEXT);
        c.text(Fonts.TEXT, "1.21.11", x + 1f, y + 25f, 9.6f, Colors.alpha(MUTED_TEXT, 0.72f));

        c.popTransform();
    }

    // ------------------------------------------------------------------ clean glass navigation buttons

    public static void drawGlassNavButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                          float hover, float press, boolean primary, boolean danger) {
        drawGlassNavButton(c, x, y, w, h, label, icon, hover, press, primary, danger, 0f, 0f);
    }

    /**
     * Minimal frosted glass button without decorative clutter:
     * calm resting state, smooth elevation + true dual-stage neon Gaussian glow on primary/hover.
     */
    public static void drawGlassNavButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                          float hover, float press, boolean primary, boolean danger,
                                          float time, float ripple) {
        int acc = accent();
        int glowHue = danger ? DANGER : acc;
        float sc = 1f - press * 0.024f;
        float liftY = -hover * 1.2f;
        c.pushTranslate(0f, liftY);
        c.pushScale(x + w * 0.5f, y + h * 0.5f, sc);

        float r = 11f;
        Shape body = Shape.rect(x, y, w, h, r);

        // True multi-stage Gaussian neon glow (wide ambient bloom + tight rim halo)
        float glowAmt = primary ? (0.85f + 0.35f * hover) : hover;
        if (glowAmt > 0.02f) {
            c.shadow(body, 28f, Colors.alpha(glowHue, 0.20f * glowAmt), false);
            c.shadow(body, 9f, Colors.alpha(glowHue, 0.16f * glowAmt), false);
        } else {
            c.shadow(body, 14f, Colors.alpha(0xFF020405, 0.34f), false);
        }

        int topBg = primary ? Colors.lerp(0xC217342D, 0xDB1F463D, hover)
                : danger ? Colors.lerp(0xA613181A, 0xC82E181C, hover)
                : Colors.lerp(0xA4101618, 0xC8172223, hover);
        int botBg = primary ? Colors.lerp(0xBA102621, 0xD215332C, hover)
                : danger ? Colors.lerp(0x9C0E1214, 0xC0221215, hover)
                : Colors.lerp(0x9A0C1113, 0xC0121A1B, hover);
        int rim = primary ? Colors.lerp(Colors.alpha(acc, 0.58f), Colors.alpha(acc, 0.96f), hover)
                : danger ? Colors.lerp(Colors.alpha(0xFFFFFFFF, 0.08f), Colors.alpha(DANGER, 0.78f), hover)
                : Colors.lerp(Colors.alpha(0xFFFFFFFF, 0.08f), Colors.alpha(acc, 0.62f), hover);

        c.gradientV(body, topBg, botBg);

        if (ripple > 0.01f) {
            c.sweep(body, Colors.alpha(glowHue, 0.28f * ripple), 1f - ripple);
        } else if (hover > 0.03f && !danger) {
            c.sweep(body, Colors.alpha(0xFFD6FFF1, 0.08f * hover), 0.2f + hover * 0.6f);
        }

        c.stroke(body, primary ? 1.15f : 1.0f, rim);

        float cy = y + h * 0.5f;
        int txtCol = primary ? 0xFFF2FFFB
                : danger ? Colors.lerp(0xFFD8E2DF, 0xFFFFBDC0, hover)
                : Colors.lerp(0xFFD6E2DF, 0xFFFFFFFF, hover);
        int iconCol = primary ? acc
                : danger ? Colors.lerp(MUTED_TEXT, DANGER, hover)
                : Colors.lerp(MUTED_TEXT, acc, hover);

        if (label == null || label.isEmpty()) {
            if (icon != 0) {
                c.icon(icon, x + w * 0.5f, cy, 13f, iconCol);
            }
        } else if (icon != 0 && w >= 160f) {
            c.icon(icon, x + 20f, cy, 13.5f, iconCol);
            c.text(Fonts.TEXT_BOLD, label, x + 42f, cy, 11.4f, txtCol);
        } else {
            float fs = h >= 36f ? 11.2f : 10.2f;
            if (icon != 0) {
                float iw = 12f;
                float tw = Fonts.TEXT_BOLD.width(label, fs);
                float sx = x + (w - (iw + 6f + tw)) * 0.5f;
                c.icon(icon, sx + iw * 0.5f, cy, 11.5f, iconCol);
                c.text(Fonts.TEXT_BOLD, label, sx + iw + 6f, cy, fs, txtCol);
            } else {
                c.textCentered(Fonts.TEXT_BOLD, label, x + w * 0.5f, cy, fs, txtCol);
            }
        }

        c.popTransform();
        c.popTransform();
    }

    // ------------------------------------------------------------------ shared sub-screen controls

    public static void drawTombstoneButton(Canvas c, float x, float y, float w, float h, String label, String sublabel,
                                           int icon, float hover, float press, boolean enabled, boolean primary,
                                           String badge) {
        drawWoodButton(c, x, y, w, h, label, icon, hover, press, enabled, primary ? 1 : 3);
    }

    /** Clean frosted glass control for Worlds / Servers / Accounts / Pause dialogs. */
    public static void drawWoodButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                      float hover, float press, boolean enabled, int style) {
        int acc = accent();
        float sc = 1f - press * 0.025f;
        c.pushScale(x + w * 0.5f, y + h * 0.5f, sc);

        Shape body = Shape.rect(x, y, w, h, 9f);
        int bg, rim, txtCol;
        if (!enabled) {
            bg = 0x55101618;
            rim = Colors.alpha(0xFFFFFFFF, 0.05f);
            txtCol = 0xFF566665;
        } else if (style == 1) {
            bg = Colors.lerp(Colors.alpha(acc, 0.22f), Colors.alpha(acc, 0.34f), hover);
            rim = Colors.lerp(Colors.alpha(acc, 0.56f), Colors.alpha(acc, 0.92f), hover);
            txtCol = 0xFFF2FFFB;
            if (hover > 0.03f) {
                c.shadow(body, 18f, Colors.alpha(acc, 0.24f * hover), false);
            }
        } else if (style == 2) {
            bg = Colors.lerp(0x66241316, 0x99381A1F, hover);
            rim = Colors.lerp(Colors.alpha(DANGER, 0.28f), Colors.alpha(DANGER, 0.78f), hover);
            txtCol = Colors.lerp(0xFFEDA6AA, 0xFFFFFFFF, hover);
            if (hover > 0.03f) {
                c.shadow(body, 16f, Colors.alpha(DANGER, 0.20f * hover), false);
            }
        } else {
            bg = Colors.lerp(0x7C131B1C, 0xAA1C2728, hover);
            rim = Colors.lerp(Colors.alpha(0xFFFFFFFF, 0.10f), Colors.alpha(acc, 0.50f), hover);
            txtCol = Colors.lerp(BONE_TEXT, 0xFFFFFFFF, hover);
        }

        c.fill(body, bg);
        c.stroke(body, 1.0f, rim);

        float cy = y + h * 0.5f;
        if (label == null || label.isEmpty()) {
            if (icon != 0) {
                c.icon(icon, x + w * 0.5f, cy, Math.min(h * 0.45f, 13f), txtCol);
            }
        } else {
            float fs = h >= 36f ? 11.2f : 10.2f;
            String shown = ellipsize(Fonts.TEXT_BOLD, label, fs, Math.max(20f, w - 18f));
            c.textCentered(Fonts.TEXT_BOLD, shown, x + w * 0.5f, cy, fs, txtCol);
        }
        c.popTransform();
    }

    /** Airy frosted dark glass panel floating cleanly above the neon waves. */
    public static void drawPanel(Canvas c, float x, float y, float w, float h, String title, int icon) {
        int acc = accent();
        Shape outer = Shape.rect(x, y, w, h, 16f);
        c.shadow(outer, 44f, Colors.alpha(0xFF010304, 0.62f), false);
        c.shadow(outer, 24f, Colors.alpha(acc, 0.08f), false);
        c.gradientV(outer, 0xD80F1617, 0xD80A0F10);
        c.stroke(outer, 1.0f, Colors.alpha(0xFFFFFFFF, 0.11f));

        float headH = (title != null && !title.isEmpty()) ? 44f : 14f;
        if (title != null && !title.isEmpty()) {
            float cy = y + 23f;
            float sx = x + 20f;
            if (icon != 0) {
                c.icon(icon, sx + 8f, cy, 13f, acc);
                sx += 22f;
            }
            c.text(Fonts.BRAND, title, sx, cy, 12.6f, BONE_TEXT);
            c.fadeLine(Shape.rect(x + 18f, y + headH - 2f, w - 36f, 1.0f, 0f), Colors.alpha(0xFFFFFFFF, 0.09f));
        }
    }

    /** Clean recessed input field with soft Gaussian glow when focused. */
    public static void drawTextField(Canvas c, float x, float y, float w, float h, String text, String placeholder,
                                     boolean focused, float hover, float caretTime, boolean invalid) {
        int acc = accent();
        Shape box = Shape.rect(x, y, w, h, 8.5f);
        if (focused) {
            c.shadow(box, 14f, Colors.alpha(invalid ? DANGER : acc, 0.22f), false);
        }
        c.fill(box, 0xB8090E0F);
        int rim = invalid ? DANGER : (focused ? acc : Colors.lerp(0xFF2D3C3E, 0xFF455D5E, hover));
        c.stroke(box, focused ? 1.2f : 1.0f, Colors.alpha(rim, focused ? 0.88f : (0.55f + 0.25f * hover)));
        c.pushClip(x + 8f, y, w - 16f, h);
        float cy = y + h * 0.5f;
        SdfFont f = Fonts.TEXT;
        String shown = text == null ? "" : text;
        if (shown.isEmpty() && !focused) {
            c.text(f, placeholder, x + 10f, cy, 10.0f, Colors.alpha(MUTED_TEXT, 0.55f));
        } else {
            float tw = f.width(shown, 10.2f);
            float avail = w - 22f;
            float ox = tw > avail ? -(tw - avail) : 0f;
            c.text(f, shown, x + 10f + ox, cy, 10.2f, invalid ? 0xFFFF9EA3 : BONE_TEXT);
            if (focused) {
                float blink = 0.5f + 0.5f * (float) Math.sin(caretTime * 6.4f);
                if (blink > 0.22f) {
                    c.rect(x + 10f + ox + tw + 1.5f, cy - 6.5f, 1.5f, 13f, 0.75f,
                            Colors.alpha(invalid ? DANGER : acc, Math.min(1f, blink * 1.25f)));
                }
            }
        }
        c.popClip();
    }

    public static void drawBadge(Canvas c, float rightOrCenterX, float cy, String text, int color, boolean rightAlign) {
        float padX = 7f;
        float tw = Fonts.TEXT_BOLD.width(text, 8.2f);
        float bw = tw + padX * 2f;
        float bh = 16f;
        float x = rightAlign ? rightOrCenterX - bw : rightOrCenterX - bw * 0.5f;
        Shape pill = Shape.rect(x, cy - bh * 0.5f, bw, bh, 5f);
        c.fill(pill, Colors.alpha(color, 0.14f));
        c.stroke(pill, 1.0f, Colors.alpha(color, 0.50f));
        c.textCentered(Fonts.TEXT_BOLD, text, x + bw * 0.5f, cy, 8.2f, color);
    }

    public static void drawScrollbar(Canvas c, float x, float y, float h, float scroll, float contentH, float viewH) {
        if (contentH <= viewH + 1f) {
            return;
        }
        float maxScroll = contentH - viewH;
        float thumbH = Math.max(24f, h * (viewH / contentH));
        float ratio = Math.max(0f, Math.min(1f, scroll / maxScroll));
        float ty = y + (h - thumbH) * ratio;
        c.rect(x + 1f, y, 3f, h, 1.5f, Colors.alpha(0xFFFFFFFF, 0.06f));
        c.rect(x + 1f, ty, 3f, thumbH, 1.5f, Colors.alpha(accent(), 0.62f));
    }

    public static String ellipsize(SdfFont font, String text, float size, float maxWidth) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        if (font.width(text, size) <= maxWidth) {
            return text;
        }
        String dots = "…";
        int lo = 0, hi = text.length();
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            if (font.width(text.substring(0, mid) + dots, size) <= maxWidth) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return text.substring(0, lo) + dots;
    }
}
