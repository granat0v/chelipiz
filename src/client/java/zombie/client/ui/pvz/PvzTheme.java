package zombie.client.ui.pvz;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;

/**
 * Unified dark-graphite glass design system matching the native {@code ClickGui}:
 * deep matte backdrop with subtle breathing emerald-mint ambient light,
 * translucent glass cards with crisp 1px {@link Theme#HAIRLINE} borders,
 * {@code Unbounded Medium} brand lettering and {@code NT Somic} UI typography.
 */
public final class PvzTheme {
    // ------------------------------------------------------------------ dark graphite glass palette
    public static final int OUTLINE = 0xFF0A0F0D;
    public static final int BG_TOP = 0xFF0C1210;
    public static final int BG_BOT = 0xFF080C0A;
    public static final int BG_MID = 0xFF101815;

    // Compatible semantic role aliases backed by the live client Theme
    public static final int LIME_GLOW = 0xFF56E2B8;
    public static final int GRASS_BRIGHT = 0xFF56E2B8;
    public static final int GRASS_MID = 0xFF369E81;
    public static final int PVZ_GREEN = 0xFF56E2B8;
    public static final int GOLD = 0xFFE6C87A;
    public static final int INFO = 0xFF69BCE0;
    public static final int DANGER = 0xFFE0645E;
    public static final int BONE_TEXT = 0xFFE8F0EC;
    public static final int MUTED_TEXT = 0xFF8B9C95;

    private static final int DUST_COUNT = 22;
    private static final float[] DUST_X = new float[DUST_COUNT];
    private static final float[] DUST_Y = new float[DUST_COUNT];
    private static final float[] DUST_SPEED = new float[DUST_COUNT];
    private static final float[] DUST_SIZE = new float[DUST_COUNT];
    private static final float[] DUST_PHASE = new float[DUST_COUNT];
    private static final float[] DUST_ALPHA = new float[DUST_COUNT];

    static {
        long seed = 0x20B1E12111L;
        for (int i = 0; i < DUST_COUNT; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            DUST_X[i] = ((seed >>> 33) & 0xFFFF) / 65535f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            DUST_Y[i] = ((seed >>> 33) & 0xFFFF) / 65535f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            DUST_SPEED[i] = 0.012f + (((seed >>> 33) & 0xFFFF) / 65535f) * 0.025f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            DUST_SIZE[i] = 1.4f + (((seed >>> 33) & 0xFFFF) / 65535f) * 2.0f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            DUST_PHASE[i] = (((seed >>> 33) & 0xFFFF) / 65535f) * 6.28318f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            DUST_ALPHA[i] = 0.10f + (((seed >>> 33) & 0xFFFF) / 65535f) * 0.24f;
        }
    }

    private PvzTheme() {
    }

    public static int accent() {
        return Theme.accent != 0 ? Theme.accent : LIME_GLOW;
    }

    public static int accent2() {
        return Theme.ACCENT_2 != 0 ? Theme.ACCENT_2 : 0xFF2EA988;
    }

    public static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    // ------------------------------------------------------------------ dark glass backdrop

    /** Ultra-fast native ClickGui haze/gradient backdrop with subtle breathing emerald-mint ambient light. */
    public static void drawBackdrop(Canvas c, float w, float h, float time, float mouseX, float mouseY, float dim) {
        int acc = accent();
        c.gradientV(Shape.rect(0f, 0f, w, h, 0f), BG_TOP, BG_BOT);
        // Native GPU haze shader — identical soft organic depth as the ClickGui window
        c.haze(Shape.rect(0f, 0f, w, h, 0f), Colors.alpha(acc, 0.14f), Colors.alpha(accent2(), 0.09f), time * 0.45f);
        // Ultra-subtle top hairline sheen across the viewport
        c.rect(0f, 0f, w, 1f, 0f, Colors.alpha(acc, 0.14f));

        // Very sparse, slow-rising ambient specks (zero clutter, zero lag)
        float dustScale = Math.max(0.25f, 1f - dim);
        for (int i = 0; i < DUST_COUNT; i++) {
            float fy = 1f - ((DUST_Y[i] + time * DUST_SPEED[i]) % 1.06f) + 0.03f;
            float fx = DUST_X[i] * w + (float) Math.sin(time * 0.65f + DUST_PHASE[i]) * 18f;
            float s = DUST_SIZE[i];
            c.rect(fx, fy * h, s, s, s * 0.5f, Colors.alpha(0xFFBFE6DA, DUST_ALPHA[i] * dustScale));
        }

        if (dim > 0.001f) {
            c.rect(0f, 0f, w, h, 0f, Colors.alpha(0xFF060A08, dim * 0.48f));
        }
    }

    // ------------------------------------------------------------------ brand header

    /** Crisp minimal header matching the top pill of ClickGui: {@code Unbounded Medium} + muted version line. */
    public static void drawZombieLogo(Canvas c, float x, float y, float scale) {
        int acc = accent();
        c.pushScale(x, y, scale);
        c.text(Fonts.BRAND, "Zombie", x, y, 30f, BONE_TEXT);
        float wWord = Fonts.BRAND.width("Zombie", 30f);
        // tiny mint dot accent beside the brand wordmark
        c.rect(x + wWord + 6f, y + 6f, 5f, 5f, 2.5f, acc);
        c.text(Fonts.TEXT, "client · 1.21.11", x + 1f, y + 23f, 9.8f, Colors.alpha(MUTED_TEXT, 0.78f));
        c.popTransform();
    }

    // ------------------------------------------------------------------ glass buttons (ClickGui style)

    /**
     * Refined translucent glass navigation button matching the native {@code ClickGui} module cards:
     * dark matte tint, crisp 1px hairline border, subtle left accent bar on primary/hovered item,
     * solid {@code MingCute} icon, and clean {@code NT Somic SemiBold} label.
     */
    public static void drawGlassNavButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                          float hover, float press, boolean primary, boolean danger) {
        int acc = accent();
        float sc = 1f - press * 0.018f;
        c.pushScale(x + w * 0.5f, y + h * 0.5f, sc);

        float r = 10f;
        Shape body = Shape.rect(x, y, w, h, r);

        int baseBg = primary ? Colors.lerp(0xB8182A24, 0xD8203830, hover)
                : danger ? Colors.lerp(0xA8161E1B, 0xCC2C1B1B, hover)
                : Colors.lerp(0xA8151D1A, 0xCC1E2924, hover);
        int rim = primary ? Colors.lerp(Colors.alpha(acc, 0.42f), Colors.alpha(acc, 0.85f), hover)
                : danger ? Colors.lerp(Colors.alpha(0xFF8AA39B, 0.16f), Colors.alpha(DANGER, 0.65f), hover)
                : Colors.lerp(Colors.alpha(0xFF9FB8AE, 0.15f), Colors.alpha(acc, 0.52f), hover);

        c.fill(body, baseBg);
        // subtle specular top rim highlight
        c.rect(x + 12f, y + 0.8f, w - 24f, 1f, 0.5f, Colors.alpha(0xFFFFFFFF, primary ? 0.12f : 0.06f + 0.05f * hover));
        c.stroke(body, 1.0f, rim);

        // slender mint accent bar on the left edge for primary & hover state
        float barAlpha = primary ? (0.80f + 0.20f * hover) : (danger ? 0f : hover * 0.85f);
        if (barAlpha > 0.02f) {
            float bh = h * (primary ? 0.44f : 0.36f);
            c.rect(x + 0.5f, y + (h - bh) * 0.5f, 2.6f, bh, 1.3f, Colors.alpha(acc, barAlpha));
        }

        float cy = y + h * 0.5f;
        int txtCol = primary ? Colors.lerp(0xFFE9FBF4, 0xFFFFFFFF, hover)
                : danger ? Colors.lerp(BONE_TEXT, 0xFFFFABA6, hover)
                : Colors.lerp(BONE_TEXT, 0xFFFFFFFF, hover);
        int iconCol = primary ? acc
                : danger ? Colors.lerp(MUTED_TEXT, DANGER, hover)
                : Colors.lerp(MUTED_TEXT, acc, hover);

        if (label == null || label.isEmpty()) {
            if (icon != 0) {
                c.icon(icon, x + w * 0.5f, cy, 13f, iconCol);
            }
        } else if (icon != 0 && w >= 160f) {
            float ix = x + 19f;
            c.icon(icon, ix, cy, 13.5f, iconCol);
            c.text(Fonts.TEXT_BOLD, label, x + 38f, cy, 11.4f, txtCol);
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
    }

    // ------------------------------------------------------------------ shared sub-screen controls

    public static void drawTombstoneButton(Canvas c, float x, float y, float w, float h, String label, String sublabel,
                                           int icon, float hover, float press, boolean enabled, boolean primary,
                                           String badge) {
        drawWoodButton(c, x, y, w, h, label, icon, hover, press, enabled, primary ? 1 : 3);
    }

    /** Clean flat glass button matching ClickGui controls for Worlds / Servers / Accounts / Pause dialogs. */
    public static void drawWoodButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                      float hover, float press, boolean enabled, int style) {
        int acc = accent();
        float sc = 1f - press * 0.025f;
        c.pushScale(x + w * 0.5f, y + h * 0.5f, sc);

        Shape body = Shape.rect(x, y, w, h, 8f);
        int bg, rim, txtCol;
        if (!enabled) {
            bg = 0x66161E1B;
            rim = Colors.alpha(0xFF9FB8AE, 0.08f);
            txtCol = 0xFF5D6C66;
        } else if (style == 1) {
            bg = Colors.lerp(Colors.alpha(acc, 0.22f), Colors.alpha(acc, 0.34f), hover);
            rim = Colors.lerp(Colors.alpha(acc, 0.55f), Colors.alpha(acc, 0.90f), hover);
            txtCol = Colors.lerp(0xFFE9FBF4, 0xFFFFFFFF, hover);
        } else if (style == 2) {
            bg = Colors.lerp(0x662B1A1A, 0x99402222, hover);
            rim = Colors.lerp(Colors.alpha(DANGER, 0.30f), Colors.alpha(DANGER, 0.72f), hover);
            txtCol = Colors.lerp(0xFFE8A4A0, 0xFFFFFFFF, hover);
        } else {
            bg = Colors.lerp(0x801A2320, 0xAA24302B, hover);
            rim = Colors.lerp(Colors.alpha(0xFF9FB8AE, 0.14f), Colors.alpha(acc, 0.45f), hover);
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

    /** Translucent dark-graphite ClickGui panel with clean inner well and hairline border. */
    public static void drawPanel(Canvas c, float x, float y, float w, float h, String title, int icon) {
        c.rect(x + 3f, y + 6f, w, h, 14f, Colors.alpha(0xFF020604, 0.46f));
        Shape outer = Shape.rect(x, y, w, h, 14f);
        c.fill(outer, 0xE6111815);
        c.stroke(outer, 1.0f, Colors.alpha(0xFFAAD1C2, 0.16f));

        float headH = (title != null && !title.isEmpty()) ? 44f : 14f;
        if (title != null && !title.isEmpty()) {
            float cy = y + 23f;
            float tw = Fonts.BRAND.width(title, 12.6f);
            float sx = x + 18f;
            if (icon != 0) {
                c.icon(icon, sx + 8f, cy, 13f, accent());
                sx += 22f;
            }
            c.text(Fonts.BRAND, title, sx, cy, 12.6f, BONE_TEXT);
            // delicate divider hairline under header
            c.rect(x + 14f, y + headH - 2f, w - 28f, 1f, 0.5f, Colors.alpha(0xFFAAD1C2, 0.10f));
            // avoid unused tw warning
            if (tw < 0f) return;
        }

        Shape inset = Shape.rect(x + 12f, y + headH + 4f, w - 24f, h - headH - 16f, 9f);
        c.fill(inset, 0x990B100E);
        c.stroke(inset, 1.0f, Colors.alpha(0xFFAAD1C2, 0.08f));
    }

    /** Recessed ClickGui text input with subtle hairline focus ring. */
    public static void drawTextField(Canvas c, float x, float y, float w, float h, String text, String placeholder,
                                     boolean focused, float hover, float caretTime, boolean invalid) {
        int acc = accent();
        Shape box = Shape.rect(x, y, w, h, 7f);
        c.fill(box, 0xCC0D1311);
        int rim = invalid ? DANGER : (focused ? acc : Colors.lerp(0xFF394A43, 0xFF567065, hover));
        c.stroke(box, focused ? 1.25f : 1.0f, Colors.alpha(rim, focused ? 0.85f : (0.50f + 0.30f * hover)));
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
            c.text(f, shown, x + 10f + ox, cy, 10.2f, invalid ? 0xFFFF9A93 : BONE_TEXT);
            if (focused && (Math.sin(caretTime * 6.4f) > -0.15f)) {
                c.rect(x + 10f + ox + tw + 1.5f, cy - 6.5f, 1.5f, 13f, 0.75f, invalid ? DANGER : acc);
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
        c.rect(x + 1f, ty, 3f, thumbH, 1.5f, Colors.alpha(accent(), 0.55f));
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
