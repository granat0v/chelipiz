package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.fxutil.ColorUtil;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
import zombie.client.ui.Colors;

/**
 * Shared visual language of the Plants vs. Zombies 1 themed client screens: daytime backyard lawn, hand-painted
 * 2D {@code ZOMBIE CLIENT} logo, carved bluish-gray granite monolith panels and beveled stone/wood sprite buttons.
 */
public final class PvzTheme {
    // ------------------------------------------------------------------ palette (sampled from original PvZ 1 art)
    public static final int OUTLINE = 0xFF1B1E24;
    public static final int NIGHT_DEEP = 0xFF132217;

    // Carved tombstone granite
    public static final int STONE_LIGHT = 0xFFA2AEBC;
    public static final int STONE_MID = 0xFF818D9D;
    public static final int STONE_DARK = 0xFF535D6C;
    public static final int STONE_DEEP = 0xFF39414E;
    public static final int SLATE_INSET = 0xFF282D35;
    public static final int SLATE_TOP = 0xFF333943;

    // Hand-painted weathered wood
    public static final int WOOD_LIGHT = 0xFFA9703E;
    public static final int WOOD_MID = 0xFF835027;
    public static final int WOOD_DARK = 0xFF4D2D15;

    // Lawn / PvZ highlights
    public static final int GRASS_DARK = 0xFF215215;
    public static final int GRASS_MID = 0xFF3F8B25;
    public static final int GRASS_BRIGHT = 0xFF66D633;
    public static final int PVZ_GREEN = 0xFF55F038;
    public static final int PVZ_YELLOW = 0xFFFFF39C;

    // Classic text roles
    public static final int LIME_GLOW = 0xFF66EE46;
    public static final int LIME_SOFT = 0xFF4FD438;
    public static final int GOLD = 0xFFF2D264;
    public static final int BONE_TEXT = 0xFFF6F1DE;
    public static final int CARVED_TEXT = 0xFF191C22;
    public static final int MUTED_TEXT = 0xFFC5CBD4;
    public static final int DANGER = 0xFFE55B50;
    public static final int INFO = 0xFF6CC7E8;

    private PvzTheme() {
    }

    public static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    // ------------------------------------------------------------------ backdrop

    /** Draws the full-screen daytime PvZ backyard with subtle mouse parallax. */
    public static void drawBackdrop(Canvas c, float w, float h, float time, float mouseX, float mouseY, float dim) {
        c.rect(0f, 0f, w, h, 0f, NIGHT_DEEP);
        GpuTextureView bg = PvzTextures.backdrop();
        if (bg != null) {
            float texAspect = PvzTextures.backdropAspect();
            float scrAspect = w / Math.max(1f, h);
            float pad = 16f;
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
            float px = ((mouseX / Math.max(1f, w)) - 0.5f) * -12f;
            float py = ((mouseY / Math.max(1f, h)) - 0.5f) * -8f;
            c.image(Shape.rect(-pad + px, -pad + py, dw, dh, 0f), bg, u0, v0, u1, v1, 0xFFFFFFFF, false);
        } else {
            c.gradientV(Shape.rect(0f, 0f, w, h * 0.58f, 0f), 0xFF4D9DD8, 0xFF88C8F2);
            c.gradientV(Shape.rect(0f, h * 0.58f, w, h * 0.42f, 0f), GRASS_MID, GRASS_DARK);
        }

        if (dim > 0.001f) {
            c.rect(0f, 0f, w, h, 0f, Colors.alpha(0xFF0A140F, dim * 0.65f));
        }
        c.vignette(0f, 0f, w, h, Colors.alpha(0xFF0B1910, 0.16f));
    }

    // ------------------------------------------------------------------ 2D logo

    /** Draws the hand-painted 2D {@code ZOMBIE CLIENT} logo centered horizontally around {@code cx}. */
    public static void drawPvzLogo(Canvas c, float cx, float topY, float width, float time) {
        float aspect = PvzTextures.logoAspect();
        float lh = width / Math.max(0.1f, aspect);
        float bob = (float) Math.sin(time * 2.0f) * 2.5f;
        float lx = cx - width * 0.5f;
        float ly = topY + bob;
        GpuTextureView tex = PvzTextures.logo();
        if (tex != null) {
            c.image(Shape.rect(lx, ly, width, lh, 0f), tex, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        } else {
            c.textCentered(Fonts.BRAND, "ZOMBIE", cx + 2f, ly + lh * 0.36f + 2f, width * 0.15f, OUTLINE);
            c.textCentered(Fonts.BRAND, "ZOMBIE", cx, ly + lh * 0.36f, width * 0.15f, PVZ_GREEN);
            c.textCentered(Fonts.BRAND, "CLIENT", cx + 2f, ly + lh * 0.72f + 2f, width * 0.11f, OUTLINE);
            c.textCentered(Fonts.BRAND, "CLIENT", cx, ly + lh * 0.72f, width * 0.11f, STONE_LIGHT);
        }
    }

    // ------------------------------------------------------------------ 9-slice sprite plates

    /** Draws a 9-sliced hand-painted UI plate so corners and beveled edges stay crisp at any aspect ratio. */
    private static void drawSliced(Canvas c, GpuTextureView tex, float x, float y, float w, float h,
                                   float uL, float uR, float vT, float vB,
                                   float maxSide, float maxVert, int tint) {
        float eL = Math.min(maxSide, w * 0.34f);
        float eR = Math.min(maxSide, w * 0.34f);
        float eT = Math.min(maxVert, h * 0.32f);
        float eB = Math.min(maxVert, h * 0.32f);

        float x0 = x, x1 = x + eL, x2 = x + w - eR, x3 = x + w;
        float y0 = y, y1 = y + eT, y2 = y + h - eB, y3 = y + h;
        float mW = Math.max(0.5f, x2 - x1);
        float mH = Math.max(0.5f, y2 - y1);

        // slight 0.5px overlap on internal seams prevents hairline cracks under fractional UI scaling
        float ov = 0.5f;
        // top row
        c.image(Shape.rect(x0, y0, eL + ov, eT + ov, 0f), tex, 0f, 0f, uL, vT, tint, false);
        c.image(Shape.rect(x1, y0, mW + ov, eT + ov, 0f), tex, uL, 0f, uR, vT, tint, false);
        c.image(Shape.rect(x2, y0, eR, eT + ov, 0f), tex, uR, 0f, 1f, vT, tint, false);
        // middle row
        c.image(Shape.rect(x0, y1, eL + ov, mH + ov, 0f), tex, 0f, vT, uL, vB, tint, false);
        c.image(Shape.rect(x1, y1, mW + ov, mH + ov, 0f), tex, uL, vT, uR, vB, tint, false);
        c.image(Shape.rect(x2, y1, eR, mH + ov, 0f), tex, uR, vT, 1f, vB, tint, false);
        // bottom row
        c.image(Shape.rect(x0, y2, eL + ov, eB, 0f), tex, 0f, vB, uL, 1f, tint, false);
        c.image(Shape.rect(x1, y2, mW + ov, eB, 0f), tex, uL, vB, uR, 1f, tint, false);
        c.image(Shape.rect(x2, y2, eR, eB, 0f), tex, uR, vB, 1f, 1f, tint, false);
    }

    /** Draws a blank hand-painted weathered wood plank (used for zombie nameplate and secondary plaques). */
    public static void drawWoodPlaque(Canvas c, float x, float y, float w, float h, int tint) {
        GpuTextureView wood = PvzTextures.woodButton();
        if (wood != null) {
            drawSliced(c, wood, x, y, w, h, 0.09f, 0.91f, 0.14f, 0.86f,
                    Math.min(20f, h * 0.42f), Math.min(8f, h * 0.22f), tint);
        } else {
            Shape body = Shape.rect(x, y, w, h, 4f);
            c.gradientV(body, WOOD_LIGHT, WOOD_DARK);
            c.stroke(body, 2f, OUTLINE);
        }
    }

    /** Draws a carved bluish-gray granite stone slab using the hand-painted PvZ 1 plate sprite. */
    public static void drawStonePlate(Canvas c, float x, float y, float w, float h, int tint) {
        GpuTextureView stone = PvzTextures.stoneButton();
        if (stone != null) {
            drawSliced(c, stone, x, y, w, h, 0.075f, 0.925f, 0.155f, 0.845f,
                    Math.min(18f, h * 0.40f), Math.min(10f, h * 0.26f), tint);
        } else {
            Shape body = Shape.rect(x, y, w, h, 2f);
            c.gradientV(body, STONE_LIGHT, STONE_DARK);
            c.stroke(body, 2f, OUTLINE);
        }
    }

    // ------------------------------------------------------------------ PvZ 1 buttons

    /**
     * Primary carved stone button matching original PvZ 1 dialog buttons (beveled granite slab, bold green/cream
     * text with heavy ink drop-shadow, no neon pill chrome or circular icon badges).
     */
    public static void drawTombstoneButton(Canvas c, float x, float y, float w, float h, String label, String sublabel,
                                           int icon, float hover, float press, boolean enabled, boolean primary,
                                           String badge) {
        int style = primary ? 1 : 3;
        drawWoodButton(c, x, y, w, h, label, icon, hover, press, enabled, style);
    }

    /**
     * Classic PvZ 1 hand-painted stone or wooden button:
     * {@code style=0} wood plank, {@code style=1} carved stone with signature PvZ green label (like OK/RESUME),
     * {@code style=2} warm stone for destructive/quit actions, {@code style=3} neutral carved granite slab.
     */
    public static void drawWoodButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                      float hover, float press, boolean enabled, int style) {
        float scale = 1f - press * 0.032f + hover * 0.018f;
        c.pushScale(x + w * 0.5f, y + h * 0.5f, scale);
        float by = y + press * 1.4f - hover * 0.5f;

        // subtle drop shadow anchored under the stone/wood slab
        c.shadow(Shape.rect(x + 2f, by + 3f, w - 4f, h - 2f, 3f), 7f, Colors.alpha(0xFF000000, 0.42f), true);

        int tint;
        if (!enabled) {
            tint = 0xFF8A9099;
        } else if (style == 0) {
            tint = ColorUtil.lerp(0xFFF2ECE0, 0xFFFFFFFF, hover);
        } else if (style == 1) {
            tint = ColorUtil.lerp(0xFFEDF5EA, 0xFFFFFFFF, hover);
        } else if (style == 2) {
            tint = ColorUtil.lerp(0xFFF5CBC6, 0xFFFFE2DE, hover);
        } else {
            tint = ColorUtil.lerp(0xFFEDF1F7, 0xFFFFFFFF, hover);
        }

        if (style == 0) {
            drawWoodPlaque(c, x, by, w, h, tint);
        } else {
            drawStonePlate(c, x, by, w, h, tint);
        }

        // hover warm rim cue (gentle, no neon bloom)
        if (enabled && hover > 0.05f) {
            c.stroke(Shape.rect(x + 3f, by + 3f, w - 6f, h - 6f, 2f), 1.3f,
                    Colors.alpha(style == 2 ? 0xFFFFC1BA : PVZ_YELLOW, 0.55f * hover));
        }

        float cy = by + h * 0.5f;
        int txtCol;
        if (!enabled) {
            txtCol = 0xFF474E57;
        } else if (style == 1) {
            txtCol = ColorUtil.lerp(PVZ_GREEN, 0xFF9BFF78, hover * 0.7f);
        } else if (style == 2) {
            txtCol = ColorUtil.lerp(0xFFB52B24, 0xFFFF5E52, hover * 0.8f);
        } else if (style == 0) {
            txtCol = ColorUtil.lerp(BONE_TEXT, PVZ_YELLOW, hover * 0.9f);
        } else {
            txtCol = ColorUtil.lerp(0xFF1D222B, PVZ_YELLOW, hover * 0.95f);
        }

        if (label == null || label.isEmpty()) {
            if (icon != 0) {
                int icCol = !enabled ? 0xFF474E57 : (hover > 0.2f ? PVZ_YELLOW : (style == 0 ? BONE_TEXT : 0xFF20252E));
                c.icon(icon, x + w * 0.5f, cy, Math.min(h * 0.48f, 13f), icCol);
            }
        } else {
            float fs = h >= 38f ? 12.6f : (h >= 33f ? 11.2f : 10.2f);
            float maxTextW = Math.max(20f, w - 18f);
            String shown = ellipsize(Fonts.DISPLAY, label, fs, maxTextW);
            float shadowAlpha = (style == 3 && hover < 0.35f) ? 0.16f : 0.92f;
            int shCol = (style == 3 && hover < 0.35f) ? 0xFFFFFFFF : OUTLINE;
            float shOff = (style == 3 && hover < 0.35f) ? 0.8f : 1.3f;
            c.textCentered(Fonts.DISPLAY, shown, x + w * 0.5f + shOff * 0.7f, cy + shOff, fs,
                    Colors.alpha(shCol, shadowAlpha));
            c.textCentered(Fonts.DISPLAY, shown, x + w * 0.5f, cy, fs, txtCol);
        }
        c.popTransform();
    }

    // ------------------------------------------------------------------ panels & fields

    /** Carved bluish-gray granite PvZ 1 dialog panel with beveled stone frame and dark recessed slate interior. */
    public static void drawPanel(Canvas c, float x, float y, float w, float h, String title, int icon) {
        Shape outer = Shape.rect(x, y, w, h, 8f);
        c.shadow(outer, 18f, Colors.alpha(0xFF000000, 0.58f), true);
        // chunky outer ink rim + 3D bottom lip
        c.fill(Shape.rect(x - 1.5f, y + 3f, w + 3f, h + 1f, 9f), OUTLINE);
        c.gradientV(outer, STONE_LIGHT, STONE_DARK);
        c.stroke(outer, 2.2f, OUTLINE);

        // beveled inner stone chamfer frame
        Shape bevel = Shape.rect(x + 4f, y + 4f, w - 8f, h - 8f, 5f);
        c.stroke(bevel, 1.8f, Colors.alpha(0xFFD6E0EC, 0.38f));
        c.rect(x + 6f, y + h - 6.5f, w - 12f, 2.5f, 1f, Colors.alpha(STONE_DEEP, 0.65f));

        float headH = (title != null && !title.isEmpty()) ? 38f : 12f;
        if (title != null && !title.isEmpty()) {
            float cy = y + 21f;
            c.textCentered(Fonts.BRAND, title, x + w * 0.5f + 1.3f, cy + 1.4f, 13.5f, OUTLINE);
            c.textCentered(Fonts.BRAND, title, x + w * 0.5f, cy, 13.5f, PVZ_YELLOW);
        }

        // recessed dark matte graphite cavity (matches original PvZ 1 Menu dialog)
        Shape inset = Shape.rect(x + 11f, y + headH, w - 22f, h - headH - 11f, 5f);
        c.gradientV(inset, SLATE_TOP, SLATE_INSET);
        c.stroke(inset, 2.0f, OUTLINE);
        c.stroke(inset.expand(1.2f), 1.0f, Colors.alpha(0xFFD6E0EC, 0.16f));
    }

    /** Recessed slate text field with warm PvZ yellow focus border and blinking caret. */
    public static void drawTextField(Canvas c, float x, float y, float w, float h, String text, String placeholder,
                                     boolean focused, float hover, float caretTime, boolean invalid) {
        Shape box = Shape.rect(x, y, w, h, 4f);
        c.gradientV(box, 0xFF1A1E24, 0xFF232831);
        int rim = invalid ? DANGER : (focused ? PVZ_YELLOW : ColorUtil.lerp(STONE_LIGHT, 0xFFD9E3EE, hover));
        c.stroke(box, focused ? 1.8f : 1.4f, Colors.alpha(rim, focused ? 0.95f : (0.45f + 0.35f * hover)));
        c.pushClip(x + 8f, y, w - 16f, h);
        float cy = y + h * 0.5f;
        SdfFont f = Fonts.TEXT_BOLD;
        String shown = text == null ? "" : text;
        if (shown.isEmpty() && !focused) {
            c.text(Fonts.TEXT, placeholder, x + 10f, cy, 9.8f, Colors.alpha(MUTED_TEXT, 0.58f));
        } else {
            float tw = f.width(shown, 10.2f);
            float avail = w - 22f;
            float ox = tw > avail ? -(tw - avail) : 0f;
            c.text(f, shown, x + 10f + ox, cy, 10.2f, invalid ? 0xFFFF9A93 : BONE_TEXT);
            if (focused && (Math.sin(caretTime * 6.4f) > -0.15f)) {
                c.rect(x + 10f + ox + tw + 1.5f, cy - 6.5f, 1.8f, 13f, 0.9f, invalid ? DANGER : PVZ_YELLOW);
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
        Shape pill = Shape.rect(x, cy - bh * 0.5f, bw, bh, 4f);
        c.fill(pill, Colors.alpha(OUTLINE, 0.78f));
        c.stroke(pill, 1.2f, Colors.alpha(color, 0.85f));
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
        c.rect(x, y, 6f, h, 2f, Colors.alpha(OUTLINE, 0.65f));
        c.gradientV(Shape.rect(x + 1f, ty, 4f, thumbH, 1.5f), STONE_LIGHT, STONE_MID);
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
