package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.fxutil.ColorUtil;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
import zombie.client.ui.Colors;

/**
 * Lightweight, razor-sharp Plants vs. Zombies UI system with zero heavy blur shadows or AI-slop textures:
 * clean geometric daytime lawn with drifting clouds, crisp procedural in-ground dirt/grass buttons,
 * calm slate-emerald sub-screen dialogs, and unified {@code Balsamiq Sans} typography.
 */
public final class PvzTheme {
    // ------------------------------------------------------------------ clean palette
    public static final int OUTLINE = 0xFF171E17;
    public static final int NIGHT_DEEP = 0xFF111A13;

    // Warm crisp stone / garden plaque tones
    public static final int STONE_LIGHT = 0xFFD9D5C6;
    public static final int STONE_MID = 0xFFBAB5A5;
    public static final int STONE_DARK = 0xFF8C8778;

    // Soil mound & lawn grass tones for in-ground PvZ buttons
    public static final int DIRT_TOP = 0xFF7B5230;
    public static final int DIRT_BOT = 0xFF4B301B;
    public static final int DIRT_CLOD = 0xFF392312;
    public static final int GRASS_DARK = 0xFF285F18;
    public static final int GRASS_MID = 0xFF4FA228;
    public static final int GRASS_BRIGHT = 0xFF7AD63B;
    public static final int GRASS_HI = 0xFF9DF25A;

    // Calm slate dialog surfaces for Worlds / Servers / Accounts / Pause
    public static final int PANEL_TOP = 0xFF263128;
    public static final int PANEL_BOT = 0xFF1B231D;
    public static final int PANEL_BORDER = 0xFF4D6B48;
    public static final int SLATE_INSET = 0xFF161D18;
    public static final int SLATE_TOP = 0xFF1E2720;

    // Classic accents & text roles
    public static final int PVZ_GREEN = 0xFF66E842;
    public static final int PVZ_YELLOW = 0xFFFFEE88;
    public static final int LIME_GLOW = 0xFF74EE4C;
    public static final int LIME_SOFT = 0xFF4FD438;
    public static final int GOLD = 0xFFF2D264;
    public static final int BONE_TEXT = 0xFFF4F1E5;
    public static final int CARVED_TEXT = 0xFF1C201B;
    public static final int MUTED_TEXT = 0xFFB8C2B8;
    public static final int DANGER = 0xFFE5645A;
    public static final int INFO = 0xFF6CC7E8;

    private PvzTheme() {
    }

    public static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    // ------------------------------------------------------------------ backdrop + drifting clouds

    /** Draws the clean geometric daytime PvZ lawn with gentle mouse parallax and slowly drifting clouds. */
    public static void drawBackdrop(Canvas c, float w, float h, float time, float mouseX, float mouseY, float dim) {
        c.rect(0f, 0f, w, h, 0f, NIGHT_DEEP);
        GpuTextureView bg = PvzTextures.backdrop();
        if (bg != null) {
            float texAspect = PvzTextures.backdropAspect();
            float scrAspect = w / Math.max(1f, h);
            float pad = 10f;
            float dw = w + pad * 2f;
            float dh = h + pad * 2f;
            float u0 = 0f, v0 = 0f, u1 = 1f, v1 = 1f;
            if (scrAspect > texAspect) {
                float keep = texAspect / scrAspect;
                v0 = (1f - keep) * 0.5f;
                v1 = 1f - v0;
            } else {
                float keep = scrAspect / texAspect;
                u0 = (1f - keep) * 0.5f;
                u1 = 1f - u0;
            }
            float px = ((mouseX / Math.max(1f, w)) - 0.5f) * -6f;
            float py = ((mouseY / Math.max(1f, h)) - 0.5f) * -3f;
            c.image(Shape.rect(-pad + px, -pad + py, dw, dh, 0f), bg, u0, v0, u1, v1, 0xFFFFFFFF, false);
        } else {
            c.gradientV(Shape.rect(0f, 0f, w, h * 0.42f, 0f), 0xFF4498E0, 0xFFB2E0FA);
            c.gradientV(Shape.rect(0f, h * 0.42f, w, h * 0.58f, 0f), GRASS_MID, GRASS_DARK);
        }

        // Subtle animated clouds drifting gently across the blue sky (pure flat rects, zero perf cost)
        if (dim < 0.25f) {
            float skyY = h * 0.14f;
            drawCloud(c, wrap(time * 7.5f + w * 0.18f, w + 180f) - 90f, skyY, 1.0f);
            drawCloud(c, wrap(time * 5.0f + w * 0.62f, w + 220f) - 110f, skyY - 18f, 1.18f);
            drawCloud(c, wrap(time * 6.2f + w * 0.88f, w + 160f) - 80f, skyY + 14f, 0.78f);
        }

        if (dim > 0.001f) {
            c.rect(0f, 0f, w, h, 0f, Colors.alpha(0xFF0B140D, dim * 0.72f));
        }
    }

    private static float wrap(float v, float span) {
        float r = v % span;
        return r < 0f ? r + span : r;
    }

    private static void drawCloud(Canvas c, float cx, float cy, float s) {
        // Pure opaque layered puffs avoid alpha overlap seams inside each cloud.
        int rim = 0xFFDCEFF9;
        int col = 0xFFF7FBFF;
        c.rect(cx - 46f * s, cy + 2f * s, 92f * s, 20f * s, 10f * s, rim);
        c.rect(cx - 45f * s, cy, 90f * s, 19f * s, 9.5f * s, col);
        c.rect(cx - 32f * s, cy - 11f * s, 44f * s, 24f * s, 12f * s, col);
        c.rect(cx + 2f * s, cy - 7f * s, 36f * s, 20f * s, 10f * s, col);
    }

    // ------------------------------------------------------------------ clean brand logo

    /**
     * Crisp, non-slop typographic wordmark: bold extruded PvZ-green {@code ZOMBIE} paired with a grounded dark
     * slate {@code CLIENT} pill underneath. Zero blurry PNGs or floating thin outlines.
     */
    public static void drawZombieLogo(Canvas c, float cx, float cy, float scale, float time) {
        float bob = (float) Math.sin(time * 1.6f) * 1.5f;
        c.pushScale(cx, cy + bob, scale);

        String word = "ZOMBIE";
        float fs = 38f;
        // crisp solid dark outline + stepped 3D drop shadow (no blur pass)
        for (int dx = -2; dx <= 2; dx += 2) {
            for (int dy = -2; dy <= 2; dy += 2) {
                if (dx != 0 || dy != 0) {
                    c.textCentered(Fonts.PVZ_UI, word, cx + dx, cy + bob + dy + 2f, fs, OUTLINE);
                }
            }
        }
        c.textCentered(Fonts.PVZ_UI, word, cx, cy + bob + 4f, fs, 0xFF285F16);
        c.textCentered(Fonts.PVZ_UI, word, cx, cy + bob + 2f, fs, 0xFF3E8E22);
        c.textCentered(Fonts.PVZ_UI, word, cx, cy + bob, fs, 0xFF8EF24E);
        // subtle crisp top highlight shimmer
        c.textCentered(Fonts.PVZ_UI, word, cx, cy + bob - 0.8f, fs, Colors.alpha(0xFFE9FFB8, 0.35f));

        // compact dark earthly badge under ZOMBIE carrying "CLIENT"
        float pw = 96f;
        float ph = 20f;
        float px = cx - pw * 0.5f;
        float py = cy + bob + 22f;
        Shape pill = Shape.rect(px, py, pw, ph, 5f);
        c.rect(px, py + 2f, pw, ph, 5f, Colors.alpha(OUTLINE, 0.65f));
        c.fill(pill, 0xFF1F2B21);
        c.stroke(pill, 1.8f, 0xFF69C93C);
        c.textCentered(Fonts.PVZ_UI, "CLIENT", cx, py + ph * 0.5f + 0.5f, 11.2f, BONE_TEXT);

        c.popTransform();
    }

    // ------------------------------------------------------------------ in-ground PvZ buttons

    /**
     * Authentic PvZ-style button planted directly into the lawn soil:
     * upturned brown dirt mound + dark clods + crisp grass blades hugging the bottom edge.
     * Supports smooth staggered pop-up growth ({@code grow} 0..1) right after the intro clears.
     */
    public static void drawGroundButton(Canvas c, float x, float y, float w, float h, String label,
                                        float hover, float press, float grow, boolean primary, boolean danger) {
        float g = Math.max(0f, Math.min(1f, grow));
        // soil bed stays anchored at the bottom baseline while the plaque rises smoothly out of the ground
        float baseY = y + h;
        float lift = hover * 3.0f - press * 2.5f;
        float rise = (1f - g) * (h + 6f);

        // soft grounded contact shadow ellipse (pure fast rect, zero shader blur!)
        c.rect(x - 10f, baseY - 3f, w + 20f, 14f, 7f, Colors.alpha(0xFF15360E, 0.34f));

        // button plaque rising cleanly from behind the soil mound
        if (g > 0.02f) {
            float py = y + rise - lift;
            float ph = Math.max(6f, h - Math.max(0f, rise * 0.85f));
            c.pushClip(x - 6f, y - 14f, w + 12f, (baseY - (y - 14f)) + 2f);
            float scale = 1f + hover * 0.022f - press * 0.03f;
            c.pushScale(x + w * 0.5f, py + ph * 0.5f, scale);

            int topCol, botCol, bevelHi, bevelLo, inkCol;
            if (primary) {
                topCol = ColorUtil.lerp(0xFF7FD944, 0xFF96EE58, hover);
                botCol = ColorUtil.lerp(0xFF4B9E24, 0xFF5CB630, hover);
                bevelHi = Colors.alpha(0xFFD9FFAC, 0.55f);
                bevelLo = Colors.alpha(0xFF235810, 0.65f);
                inkCol = 0xFF102409;
            } else if (danger) {
                topCol = ColorUtil.lerp(0xFFCDC7B8, 0xFFDF7066, hover);
                botCol = ColorUtil.lerp(0xFF9C9688, 0xFFB0433B, hover);
                bevelHi = Colors.alpha(0xFFFFFFFF, 0.40f);
                bevelLo = Colors.alpha(0xFF4A201C, 0.55f);
                inkCol = ColorUtil.lerp(CARVED_TEXT, 0xFFFFF4F2, hover);
            } else {
                topCol = ColorUtil.lerp(STONE_LIGHT, 0xFFEBE6D8, hover);
                botCol = ColorUtil.lerp(STONE_MID, 0xFFCBC5B4, hover);
                bevelHi = Colors.alpha(0xFFFFFFFF, 0.48f);
                bevelLo = Colors.alpha(0xFF4E4B40, 0.52f);
                inkCol = CARVED_TEXT;
            }

            Shape body = Shape.rect(x, py, w, h, 8f);
            c.fill(Shape.rect(x - 1f, py + 2.5f, w + 2f, h, 8f), OUTLINE);
            c.gradientV(body, topCol, botCol);
            // top highlight bevel & bottom recessed edge
            c.rect(x + 4f, py + 2.5f, w - 8f, 3.5f, 2f, bevelHi);
            c.rect(x + 3f, py + h - 7f, w - 6f, 4f, 2f, bevelLo);
            // tiny clean diagonal highlight band on hover
            if (hover > 0.05f) {
                c.stroke(Shape.rect(x + 2.5f, py + 2.5f, w - 5f, h - 5f, 6f), 1.6f,
                        Colors.alpha(primary ? 0xFFF2FFAE : PVZ_YELLOW, 0.72f * hover));
            }
            c.stroke(body, 2.2f, OUTLINE);

            float fs = h >= 42f ? 15.8f : (h >= 34f ? 13.4f : 11.4f);
            float tcy = py + h * 0.47f;
            if (primary || (danger && hover > 0.45f)) {
                c.textCentered(Fonts.PVZ_UI, label, x + w * 0.5f + 0.8f, tcy + 1.0f, fs,
                        primary ? Colors.alpha(0xFFDBFFAA, 0.45f) : Colors.alpha(OUTLINE, 0.65f));
            } else {
                c.textCentered(Fonts.PVZ_UI, label, x + w * 0.5f + 0.6f, tcy + 0.9f, fs,
                        Colors.alpha(0xFFFFFFFF, 0.34f));
            }
            c.textCentered(Fonts.PVZ_UI, label, x + w * 0.5f, tcy, fs, inkCol);

            c.popTransform();
            c.popClip();
        }

        // upturned dark brown soil mound anchoring the button straight into the lawn
        drawSoilMound(c, x - 6f, baseY - 4f, w + 12f, 10f);
    }

    private static void drawSoilMound(Canvas c, float x, float y, float w, float h) {
        Shape mound = Shape.rect(x, y, w, h, h * 0.48f);
        c.fill(Shape.rect(x - 1f, y + 1.5f, w + 2f, h, h * 0.48f), OUTLINE);
        c.gradientV(mound, DIRT_TOP, DIRT_BOT);
        c.stroke(mound, 1.5f, OUTLINE);
        // subtle soil clods
        c.rect(x + 12f, y + 3f, 8f, 3.5f, 1.5f, DIRT_CLOD);
        c.rect(x + w * 0.44f, y + 4f, 11f, 3f, 1.5f, DIRT_CLOD);
        c.rect(x + w - 24f, y + 2.5f, 7f, 3.5f, 1.5f, DIRT_CLOD);
        // crisp grass blades sprouting over the soil rim (anchors left, center, and right corners)
        drawBlade(c, x + 5f, y + 3f, -4f, -11f, GRASS_BRIGHT);
        drawBlade(c, x + 10f, y + 4f, 3f, -8f, GRASS_MID);
        drawBlade(c, x + w * 0.28f, y + 3f, -2f, -7f, GRASS_BRIGHT);
        drawBlade(c, x + w - 12f, y + 4f, -3f, -8f, GRASS_MID);
        drawBlade(c, x + w - 6f, y + 3f, 4f, -11f, GRASS_BRIGHT);
    }

    private static void drawBlade(Canvas c, float x, float y, float dx, float dy, int col) {
        c.line(x, y, x + dx, y + dy, 3.2f, OUTLINE);
        c.line(x, y, x + dx, y + dy, 1.8f, col);
    }

    // ------------------------------------------------------------------ fast unified sub-screen buttons

    public static void drawTombstoneButton(Canvas c, float x, float y, float w, float h, String label, String sublabel,
                                           int icon, float hover, float press, boolean enabled, boolean primary,
                                           String badge) {
        drawWoodButton(c, x, y, w, h, label, icon, hover, press, enabled, primary ? 1 : 3);
    }

    /** Crisp, fast procedural button used across Worlds / Servers / Accounts / Pause dialogs. */
    public static void drawWoodButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                      float hover, float press, boolean enabled, int style) {
        float scale = 1f - press * 0.03f + hover * 0.016f;
        c.pushScale(x + w * 0.5f, y + h * 0.5f, scale);
        float by = y + press * 1.2f - hover * 0.4f;

        Shape body = Shape.rect(x, by, w, h, 6f);
        if (enabled) {
            c.fill(Shape.rect(x, by + 2f, w, h, 6f), Colors.alpha(OUTLINE, 0.58f));
        }

        int topCol, botCol, borderCol, txtCol;
        if (!enabled) {
            topCol = 0xFF283029;
            botCol = 0xFF202721;
            borderCol = 0xFF364238;
            txtCol = 0xFF7B877C;
        } else if (style == 1) {
            topCol = ColorUtil.lerp(0xFF63C938, 0xFF7CE04C, hover);
            botCol = ColorUtil.lerp(0xFF3D8E1E, 0xFF4CA829, hover);
            borderCol = ColorUtil.lerp(OUTLINE, 0xFFCFFF9C, hover * 0.6f);
            txtCol = 0xFF0E2107;
        } else if (style == 2) {
            topCol = ColorUtil.lerp(0xFF472C2A, 0xFFD9584F, hover);
            botCol = ColorUtil.lerp(0xFF321E1D, 0xFFA43730, hover);
            borderCol = ColorUtil.lerp(0xFF6E3B37, 0xFFFFB2AB, hover);
            txtCol = ColorUtil.lerp(0xFFFFB4AD, 0xFFFFFFFF, hover);
        } else {
            topCol = ColorUtil.lerp(0xFF344237, 0xFF455748, hover);
            botCol = ColorUtil.lerp(0xFF263128, 0xFF334235, hover);
            borderCol = ColorUtil.lerp(0xFF536B55, PVZ_GREEN, hover * 0.72f);
            txtCol = ColorUtil.lerp(BONE_TEXT, PVZ_YELLOW, hover * 0.65f);
        }

        c.gradientV(body, topCol, botCol);
        if (enabled) {
            c.rect(x + 3f, by + 2f, w - 6f, 2.5f, 1.5f, Colors.alpha(0xFFFFFFFF, style == 1 ? 0.36f : 0.12f));
        }
        c.stroke(body, 1.8f, borderCol);

        float cy = by + h * 0.5f;
        if (label == null || label.isEmpty()) {
            if (icon != 0) {
                c.icon(icon, x + w * 0.5f, cy, Math.min(h * 0.48f, 13f), txtCol);
            }
        } else {
            float fs = h >= 38f ? 12.6f : (h >= 33f ? 11.4f : 10.4f);
            float maxTextW = Math.max(20f, w - 18f);
            String shown = ellipsize(Fonts.PVZ_UI, label, fs, maxTextW);
            if (enabled && style != 1) {
                c.textCentered(Fonts.PVZ_UI, shown, x + w * 0.5f + 0.8f, cy + 1.0f, fs, Colors.alpha(OUTLINE, 0.70f));
            }
            c.textCentered(Fonts.PVZ_UI, shown, x + w * 0.5f, cy, fs, txtCol);
        }
        c.popTransform();
    }

    // ------------------------------------------------------------------ clean matte dialogs & fields

    /** Fast, calm dark-emerald slate dialog panel with crisp green grass accent bar along the top edge. */
    public static void drawPanel(Canvas c, float x, float y, float w, float h, String title, int icon) {
        // fast offset drop shadow (zero heavy blur!)
        c.rect(x + 4f, y + 6f, w, h, 10f, Colors.alpha(0xFF060E08, 0.52f));
        Shape outer = Shape.rect(x, y, w, h, 10f);
        c.gradientV(outer, PANEL_TOP, PANEL_BOT);
        // subtle grassy trim seated cleanly inside the rounded top edge
        c.rect(x + 14f, y + 2f, w - 28f, 2.5f, 1.25f, GRASS_MID);
        c.stroke(outer, 2.0f, PANEL_BORDER);

        float headH = (title != null && !title.isEmpty()) ? 40f : 12f;
        if (title != null && !title.isEmpty()) {
            float cy = y + 22f;
            c.textCentered(Fonts.PVZ_UI, title, x + w * 0.5f + 1.0f, cy + 1.2f, 15.0f, OUTLINE);
            c.textCentered(Fonts.PVZ_UI, title, x + w * 0.5f, cy, 15.0f, PVZ_YELLOW);
        }

        Shape inset = Shape.rect(x + 12f, y + headH, w - 24f, h - headH - 12f, 6f);
        c.gradientV(inset, SLATE_TOP, SLATE_INSET);
        c.stroke(inset, 1.5f, Colors.alpha(PANEL_BORDER, 0.65f));
    }

    /** Recessed slate text field with crisp focus border and blinking caret. */
    public static void drawTextField(Canvas c, float x, float y, float w, float h, String text, String placeholder,
                                     boolean focused, float hover, float caretTime, boolean invalid) {
        Shape box = Shape.rect(x, y, w, h, 5f);
        c.fill(box, 0xFF131915);
        int rim = invalid ? DANGER : (focused ? PVZ_GREEN : ColorUtil.lerp(PANEL_BORDER, 0xFF8AB584, hover));
        c.stroke(box, focused ? 1.8f : 1.3f, Colors.alpha(rim, focused ? 0.95f : (0.55f + 0.30f * hover)));
        c.pushClip(x + 8f, y, w - 16f, h);
        float cy = y + h * 0.5f;
        SdfFont f = Fonts.PVZ_UI;
        String shown = text == null ? "" : text;
        if (shown.isEmpty() && !focused) {
            c.text(Fonts.PVZ_TEXT, placeholder, x + 10f, cy, 10.4f, Colors.alpha(MUTED_TEXT, 0.58f));
        } else {
            float tw = f.width(shown, 10.6f);
            float avail = w - 22f;
            float ox = tw > avail ? -(tw - avail) : 0f;
            c.text(f, shown, x + 10f + ox, cy, 10.6f, invalid ? 0xFFFF9A93 : BONE_TEXT);
            if (focused && (Math.sin(caretTime * 6.4f) > -0.15f)) {
                c.rect(x + 10f + ox + tw + 1.5f, cy - 6.5f, 1.8f, 13f, 0.9f, invalid ? DANGER : PVZ_GREEN);
            }
        }
        c.popClip();
    }

    public static void drawBadge(Canvas c, float rightOrCenterX, float cy, String text, int color, boolean rightAlign) {
        float padX = 7f;
        float tw = Fonts.PVZ_UI.width(text, 8.6f);
        float bw = tw + padX * 2f;
        float bh = 16f;
        float x = rightAlign ? rightOrCenterX - bw : rightOrCenterX - bw * 0.5f;
        Shape pill = Shape.rect(x, cy - bh * 0.5f, bw, bh, 4f);
        c.fill(pill, Colors.alpha(OUTLINE, 0.80f));
        c.stroke(pill, 1.2f, Colors.alpha(color, 0.85f));
        c.textCentered(Fonts.PVZ_UI, text, x + bw * 0.5f, cy, 8.6f, color);
    }

    public static void drawScrollbar(Canvas c, float x, float y, float h, float scroll, float contentH, float viewH) {
        if (contentH <= viewH + 1f) {
            return;
        }
        float maxScroll = contentH - viewH;
        float thumbH = Math.max(24f, h * (viewH / contentH));
        float ratio = Math.max(0f, Math.min(1f, scroll / maxScroll));
        float ty = y + (h - thumbH) * ratio;
        c.rect(x, y, 5f, h, 2.5f, Colors.alpha(OUTLINE, 0.55f));
        c.rect(x + 1f, ty, 3f, thumbH, 1.5f, GRASS_MID);
    }

    /** Truncates text with ellipsis to fit {@code maxWidth}. */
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
