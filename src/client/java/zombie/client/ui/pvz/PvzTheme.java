package zombie.client.ui.pvz;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;

/**
 * Refined dark-graphite glass design system unified with the native {@code ClickGui}:
 * deep matte backdrop with drifting emerald GPU haze, delicate parallax dot-matrix grid,
 * two-layer bokeh dust motes, cinematic vignette, specular glass navigation cards with
 * sweeping sheen and animated accent rails, {@code Unbounded Medium} brand lettering,
 * and crisp {@code NT Somic} UI typography.
 */
public final class PvzTheme {
    // ------------------------------------------------------------------ dark graphite glass palette
    public static final int OUTLINE = 0xFF090E0C;
    public static final int BG_TOP = 0xFF0C1310;
    public static final int BG_BOT = 0xFF070B09;
    public static final int BG_MID = 0xFF101915;

    // Compatible semantic role aliases backed by the live client Theme
    public static final int LIME_GLOW = 0xFF56E2B8;
    public static final int GRASS_BRIGHT = 0xFF56E2B8;
    public static final int GRASS_MID = 0xFF369E81;
    public static final int PVZ_GREEN = 0xFF56E2B8;
    public static final int GOLD = 0xFFE6C87A;
    public static final int INFO = 0xFF69BCE0;
    public static final int DANGER = 0xFFE0645E;
    public static final int BONE_TEXT = 0xFFEBF3EF;
    public static final int MUTED_TEXT = 0xFF8B9F97;

    // Two-depth floating ambient particles (near bokeh + far micro dust)
    private static final int DUST_COUNT = 26;
    private static final float[] DUST_X = new float[DUST_COUNT];
    private static final float[] DUST_Y = new float[DUST_COUNT];
    private static final float[] DUST_SPEED = new float[DUST_COUNT];
    private static final float[] DUST_SIZE = new float[DUST_COUNT];
    private static final float[] DUST_PHASE = new float[DUST_COUNT];
    private static final float[] DUST_ALPHA = new float[DUST_COUNT];
    private static final float[] DUST_DEPTH = new float[DUST_COUNT];

    static {
        long seed = 0x20B1E12111L;
        for (int i = 0; i < DUST_COUNT; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            DUST_X[i] = ((seed >>> 33) & 0xFFFF) / 65535f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            DUST_Y[i] = ((seed >>> 33) & 0xFFFF) / 65535f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            float d = ((seed >>> 33) & 0xFFFF) / 65535f;
            DUST_DEPTH[i] = 0.35f + d * 0.95f;
            DUST_SPEED[i] = (0.010f + d * 0.022f);
            DUST_SIZE[i] = (i < 6) ? (3.2f + d * 2.8f) : (1.2f + d * 1.9f);
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            DUST_PHASE[i] = (((seed >>> 33) & 0xFFFF) / 65535f) * 6.28318f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            float a = ((seed >>> 33) & 0xFFFF) / 65535f;
            DUST_ALPHA[i] = (i < 6) ? (0.06f + a * 0.09f) : (0.12f + a * 0.24f);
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

    // ------------------------------------------------------------------ cinematic dark glass backdrop

    /**
     * Multi-layered dark-graphite GPU backdrop: seamless full-viewport haze, subtle cursor-reactive
     * architectural dot-matrix grid, ambient light beams, two-depth bokeh dust motes, and soft vignette.
     */
    public static void drawBackdrop(Canvas c, float w, float h, float time, float mouseX, float mouseY, float dim) {
        int acc = accent();
        int acc2 = accent2();
        float nx = w > 1f ? (mouseX / w - 0.5f) : 0f;
        float ny = h > 1f ? (mouseY / h - 0.5f) : 0f;
        // Clamp offscreen synthetic cursor coordinates (-1000, -1000) during intro
        nx = Math.max(-0.5f, Math.min(0.5f, nx));
        ny = Math.max(-0.5f, Math.min(0.5f, ny));

        c.gradientV(Shape.rect(0f, 0f, w, h, 0f), BG_TOP, BG_BOT);
        // Full-viewport GPU haze (no circular seam)
        c.haze(Shape.rect(0f, 0f, w, h, 0f), Colors.alpha(acc, 0.16f), Colors.alpha(acc2, 0.10f), time * 0.42f);

        // Subtle architectural dot grid drifting very gently with pointer parallax
        float step = 44f;
        float gxOff = (-nx * 6f) % step;
        float gyOff = (-ny * 6f) % step;
        int dotCol = Colors.alpha(0xFFB5DDD0, 0.036f * Math.max(0.25f, 1f - dim));
        for (float gy = gyOff; gy < h + step; gy += step) {
            for (float gx = gxOff; gx < w + step; gx += step) {
                if (gx >= 0f && gy >= 0f && gx <= w && gy <= h) {
                    c.rect(gx, gy, 1.3f, 1.3f, 0.65f, dotCol);
                }
            }
        }

        // Delicate ambient light pool anchored near the right hero side & breathing top beam
        float poolR = Math.min(w, h) * 0.42f;
        c.shadow(Shape.rect(w * 0.72f - poolR * 0.5f - nx * 16f, h * 0.48f - poolR * 0.5f - ny * 12f,
                        poolR, poolR, poolR * 0.5f), 85f,
                Colors.alpha(acc, (0.09f + 0.025f * (float) Math.sin(time * 0.9f)) * Math.max(0.2f, 1f - dim)), false);

        // Crisp hairline light fade along top and bottom edges of the viewport
        c.fadeLine(Shape.rect(w * 0.12f, 0f, w * 0.76f, 1.2f, 0f), Colors.alpha(acc, 0.34f));
        c.fadeLine(Shape.rect(w * 0.24f, h - 1.2f, w * 0.52f, 1.2f, 0f), Colors.alpha(acc, 0.16f));

        // Two-depth floating ambient particles with gentle twinkle & pointer parallax
        float dustScale = Math.max(0.22f, 1f - dim);
        for (int i = 0; i < DUST_COUNT; i++) {
            float depth = DUST_DEPTH[i];
            float fy = 1.03f - ((DUST_Y[i] + time * DUST_SPEED[i]) % 1.08f);
            float fx = DUST_X[i] * w + (float) Math.sin(time * (0.55f + 0.22f * depth) + DUST_PHASE[i]) * (14f + 8f * depth)
                    - nx * 24f * depth;
            float py = fy * h - ny * 16f * depth;
            float twinkle = 0.70f + 0.30f * (float) Math.sin(time * 1.6f + DUST_PHASE[i] * 2.1f);
            float s = DUST_SIZE[i];
            int pCol = (i % 3 == 0) ? acc : 0xFFCDEEE2;
            c.rect(fx, py, s, s, s * 0.5f, Colors.alpha(pCol, DUST_ALPHA[i] * twinkle * dustScale));
        }

        // Cinematic dark edge vignette focusing attention toward buttons & 3D skull
        c.vignette(0f, 0f, w, h, 0x66020604);

        if (dim > 0.001f) {
            c.rect(0f, 0f, w, h, 0f, Colors.alpha(0xFF050907, dim * 0.50f));
        }
    }

    // ------------------------------------------------------------------ brand header

    /** Backwards-compatible brand header overload. */
    public static void drawZombieLogo(Canvas c, float x, float y, float scale) {
        drawZombieLogo(c, x, y, scale, 0f);
    }

    /** Crisp minimal brand header with ambient wordmark glow, version pill, sweeping sheen, and fade divider. */
    public static void drawZombieLogo(Canvas c, float x, float y, float scale, float time) {
        int acc = accent();
        c.pushScale(x, y, scale);

        // Soft mint halo behind the wordmark for subtle premium depth
        float wWord = Fonts.BRAND.width("Zombie", 32f);
        c.shadow(Shape.rect(x + 2f, y - 6f, wWord * 0.85f, 24f, 12f), 26f, Colors.alpha(acc, 0.16f), false);

        c.text(Fonts.BRAND, "Zombie", x, y, 32f, BONE_TEXT);

        // Live mint dot indicator + refined frosted version pill beside wordmark
        float pillX = x + wWord + 11f;
        float pillY = y - 10f;
        String ver = "1.21.11";
        float vw = Fonts.TEXT_BOLD.width(ver, 8.2f) + 14f;
        Shape pill = Shape.rect(pillX, pillY, vw, 17f, 8.5f);
        c.fill(pill, Colors.alpha(acc, 0.11f));
        c.stroke(pill, 0.9f, Colors.alpha(acc, 0.36f));
        if (time > 0.001f) {
            float sp = ((time * 0.42f) % 2.6f) - 0.5f;
            if (sp >= -0.2f && sp <= 1.2f) {
                c.sweep(pill, Colors.alpha(0xFFFFFFFF, 0.22f), sp);
            }
        }
        c.textCentered(Fonts.TEXT_BOLD, ver, pillX + vw * 0.5f, pillY + 8.5f, 8.2f, acc);

        // Minimal subtitle with crisp leading live indicator dot
        float dotPulse = 0.65f + 0.35f * (float) Math.sin(time * 2.8f);
        c.circle(x + 3.5f, y + 25f, 2.2f, Colors.alpha(acc, dotPulse));
        c.text(Fonts.TEXT, "client · obsidian edition", x + 11f, y + 25f, 9.6f, Colors.alpha(MUTED_TEXT, 0.82f));

        // Sleek horizontal fade-line separator below brand block
        c.fadeLine(Shape.rect(x - 2f, y + 39f, wWord + vw + 18f, 1.0f, 0f), Colors.alpha(acc, 0.26f));

        c.popTransform();
    }

    // ------------------------------------------------------------------ glass navigation buttons

    /** Backwards-compatible nav button overload. */
    public static void drawGlassNavButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                          float hover, float press, boolean primary, boolean danger) {
        drawGlassNavButton(c, x, y, w, h, label, icon, hover, press, primary, danger, 0f, 0f);
    }

    /**
     * Multi-layered frosted glass card matching native {@code ClickGui}:
     * smooth horizontal glide on hover, vertical depth gradient, soft contact glow,
     * sweeping diagonal specular sheen, expanding mint accent bar, and crisp chevron arrow.
     */
    public static void drawGlassNavButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                          float hover, float press, boolean primary, boolean danger,
                                          float time, float ripple) {
        int acc = accent();
        float sc = 1f - press * 0.022f;
        float slideX = (primary || danger) ? hover * 2.2f : hover * 3.8f;
        c.pushTranslate(slideX, 0f);
        c.pushScale(x + w * 0.5f, y + h * 0.5f, sc);

        float r = 10.5f;
        Shape body = Shape.rect(x, y, w, h, r);

        // Soft floating elevation glow on hover & primary button
        int shadowCol = primary ? Colors.alpha(acc, 0.14f + 0.16f * hover)
                : danger ? Colors.alpha(DANGER, 0.16f * hover)
                : Colors.alpha(0xFF020604, 0.28f + 0.14f * hover);
        c.shadow(body, primary ? 16f : 12f, shadowCol, false);

        int topBg = primary ? Colors.lerp(0xC61D352D, 0xE226463B, hover)
                : danger ? Colors.lerp(0xB218211E, 0xD2341D1D, hover)
                : Colors.lerp(0xB417211D, 0xD4212E29, hover);
        int botBg = primary ? Colors.lerp(0xB8142620, 0xD61B332A, hover)
                : danger ? Colors.lerp(0xA6131A18, 0xC6261515, hover)
                : Colors.lerp(0xA4111916, 0xC617221E, hover);
        int rim = primary ? Colors.lerp(Colors.alpha(acc, 0.48f), Colors.alpha(acc, 0.94f), hover)
                : danger ? Colors.lerp(Colors.alpha(0xFF91ABA2, 0.16f), Colors.alpha(DANGER, 0.72f), hover)
                : Colors.lerp(Colors.alpha(0xFFA7C4B9, 0.16f), Colors.alpha(acc, 0.58f), hover);

        c.gradientV(body, topBg, botBg);

        // Subtle periodic diagonal light sweep across primary button & on hover
        if (primary && time > 0.01f) {
            float pos = ((time * 0.34f) % 3.2f) - 0.55f;
            if (pos >= -0.25f && pos <= 1.25f) {
                c.sweep(body, Colors.alpha(0xFFC8FFEB, 0.14f + 0.08f * hover), pos);
            }
        }
        if (hover > 0.02f && !primary) {
            c.sweep(body, Colors.alpha(danger ? 0xFFFFB8B4 : 0xFFD9FFF1, 0.09f * hover), hover * 0.95f);
        }

        // Click ripple wash fading smoothly outward
        if (ripple > 0.01f) {
            float rp = 1f - ripple;
            c.sweep(body, Colors.alpha(danger ? DANGER : acc, 0.24f * ripple), rp);
        }

        // Crisp specular top bevel reflection + hairline border
        c.fadeLine(Shape.rect(x + 14f, y + 0.8f, w - 28f, 1.0f, 0f),
                Colors.alpha(0xFFFFFFFF, primary ? (0.20f + 0.10f * hover) : (0.09f + 0.12f * hover)));
        c.stroke(body, primary ? 1.15f : 1.0f, rim);

        // Animated glowing left accent rail
        float barAlpha = primary ? (0.85f + 0.15f * hover) : (danger ? hover * 0.75f : hover * 0.92f);
        if (barAlpha > 0.02f) {
            float bh = h * (primary ? (0.44f + 0.14f * hover) : (0.20f + 0.30f * hover));
            int barCol = danger ? DANGER : acc;
            c.rect(x + 0.7f, y + (h - bh) * 0.5f, 2.8f, bh, 1.4f, Colors.alpha(barCol, barAlpha));
        }

        float cy = y + h * 0.5f;
        int txtCol = primary ? Colors.lerp(0xFFEAFDF6, 0xFFFFFFFF, hover)
                : danger ? Colors.lerp(BONE_TEXT, 0xFFFFB0AB, hover)
                : Colors.lerp(0xFFDCE8E3, 0xFFFFFFFF, hover);
        int iconCol = primary ? acc
                : danger ? Colors.lerp(MUTED_TEXT, DANGER, hover)
                : Colors.lerp(MUTED_TEXT, acc, hover);

        if (label == null || label.isEmpty()) {
            if (icon != 0) {
                c.icon(icon, x + w * 0.5f, cy, 13f, iconCol);
            }
        } else if (icon != 0 && w >= 160f) {
            // Circular soft icon socket for refined ClickGui polish
            float ix = x + 22f;
            float sr = 12f;
            c.circle(ix, cy, sr, Colors.alpha(danger ? DANGER : acc,
                    primary ? (0.14f + 0.10f * hover) : (0.06f + 0.10f * hover)));
            c.icon(icon, ix, cy, 13.0f, iconCol);
            c.text(Fonts.TEXT_BOLD, label, x + 43f, cy, 11.4f, txtCol);

            // Minimal right chevron gliding gently on hover
            float chevA = primary ? (0.55f + 0.40f * hover) : (hover * 0.72f);
            if (chevA > 0.04f) {
                float cxv = x + w - 18f + hover * 3.0f;
                int chCol = Colors.alpha(danger ? DANGER : acc, chevA);
                c.line(cxv - 3f, cy - 4f, cxv + 1f, cy, 1.45f, chCol);
                c.line(cxv + 1f, cy, cxv - 3f, cy + 4f, 1.45f, chCol);
            }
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

    /** Clean frosted glass button matching ClickGui controls for Worlds / Servers / Accounts / Pause dialogs. */
    public static void drawWoodButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                      float hover, float press, boolean enabled, int style) {
        int acc = accent();
        float sc = 1f - press * 0.028f;
        c.pushScale(x + w * 0.5f, y + h * 0.5f, sc);

        Shape body = Shape.rect(x, y, w, h, 8.5f);
        int topBg, botBg, rim, txtCol;
        if (!enabled) {
            topBg = 0x66161E1B;
            botBg = 0x55101614;
            rim = Colors.alpha(0xFF9FB8AE, 0.08f);
            txtCol = 0xFF5D6C66;
        } else if (style == 1) {
            topBg = Colors.lerp(Colors.alpha(acc, 0.25f), Colors.alpha(acc, 0.38f), hover);
            botBg = Colors.lerp(Colors.alpha(acc, 0.16f), Colors.alpha(acc, 0.26f), hover);
            rim = Colors.lerp(Colors.alpha(acc, 0.58f), Colors.alpha(acc, 0.92f), hover);
            txtCol = Colors.lerp(0xFFEAFDF6, 0xFFFFFFFF, hover);
        } else if (style == 2) {
            topBg = Colors.lerp(0x742D1B1B, 0xA4442424, hover);
            botBg = Colors.lerp(0x64221414, 0x94351A1A, hover);
            rim = Colors.lerp(Colors.alpha(DANGER, 0.32f), Colors.alpha(DANGER, 0.76f), hover);
            txtCol = Colors.lerp(0xFFEDA6A2, 0xFFFFFFFF, hover);
        } else {
            topBg = Colors.lerp(0x8C1C2622, 0xB826342E, hover);
            botBg = Colors.lerp(0x7C151D1A, 0xA81C2622, hover);
            rim = Colors.lerp(Colors.alpha(0xFFA7C4B9, 0.15f), Colors.alpha(acc, 0.52f), hover);
            txtCol = Colors.lerp(BONE_TEXT, 0xFFFFFFFF, hover);
        }

        if (enabled && hover > 0.04f && style == 1) {
            c.shadow(body, 12f, Colors.alpha(acc, 0.18f * hover), false);
        }
        c.gradientV(body, topBg, botBg);
        if (enabled) {
            c.fadeLine(Shape.rect(x + 10f, y + 0.7f, Math.max(8f, w - 20f), 0.9f, 0f),
                    Colors.alpha(0xFFFFFFFF, 0.08f + 0.10f * hover));
        }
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

    /** Translucent dark-graphite ClickGui panel with soft GPU shadow, sheen top hairline, and inner well. */
    public static void drawPanel(Canvas c, float x, float y, float w, float h, String title, int icon) {
        int acc = accent();
        Shape outer = Shape.rect(x, y, w, h, 14f);
        c.shadow(outer, 28f, Colors.alpha(0xFF020604, 0.56f), false);
        c.gradientV(outer, 0xEA131C18, 0xE60E1512);
        c.fadeLine(Shape.rect(x + 28f, y + 0.8f, Math.max(20f, w - 56f), 1.1f, 0f), Colors.alpha(acc, 0.34f));
        c.stroke(outer, 1.0f, Colors.alpha(0xFFAAD1C2, 0.17f));

        float headH = (title != null && !title.isEmpty()) ? 44f : 14f;
        if (title != null && !title.isEmpty()) {
            float cy = y + 23f;
            float sx = x + 18f;
            c.rect(x + 1f, cy - 8f, 2.5f, 16f, 1.25f, Colors.alpha(acc, 0.82f));
            if (icon != 0) {
                c.icon(icon, sx + 8f, cy, 13f, acc);
                sx += 22f;
            }
            c.text(Fonts.BRAND, title, sx, cy, 12.6f, BONE_TEXT);
            c.fadeLine(Shape.rect(x + 14f, y + headH - 2f, w - 28f, 1.0f, 0f), Colors.alpha(0xFFAAD1C2, 0.14f));
        }

        Shape inset = Shape.rect(x + 12f, y + headH + 4f, w - 24f, h - headH - 16f, 9f);
        c.fill(inset, 0xA00A0F0D);
        c.stroke(inset, 1.0f, Colors.alpha(0xFFAAD1C2, 0.08f));
    }

    /** Recessed ClickGui text input with subtle outer glow on focus. */
    public static void drawTextField(Canvas c, float x, float y, float w, float h, String text, String placeholder,
                                     boolean focused, float hover, float caretTime, boolean invalid) {
        int acc = accent();
        Shape box = Shape.rect(x, y, w, h, 7.5f);
        if (focused) {
            c.shadow(box, 10f, Colors.alpha(invalid ? DANGER : acc, 0.20f), false);
        }
        c.fill(box, 0xD20C1210);
        int rim = invalid ? DANGER : (focused ? acc : Colors.lerp(0xFF394A43, 0xFF567065, hover));
        c.stroke(box, focused ? 1.25f : 1.0f, Colors.alpha(rim, focused ? 0.88f : (0.50f + 0.30f * hover)));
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
