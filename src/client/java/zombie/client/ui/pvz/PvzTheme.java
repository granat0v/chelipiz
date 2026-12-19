package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.fxutil.ColorUtil;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
import zombie.client.ui.Colors;

/**
 * Shared visual language of the Plants vs. Zombies themed client screens: twilight lawn backdrop with mist and
 * fireflies, carved stone tombstones, riveted wooden signboards, mossy grass trims, recessed slate inputs, and
 * glowing lime accents drawn with the crisp SDF {@link Canvas}.
 */
public final class PvzTheme {
    // ------------------------------------------------------------------ palette
    public static final int OUTLINE = 0xFF16130F;
    public static final int NIGHT_DEEP = 0xFF0A140F;

    // Wood & bark
    public static final int WOOD_DARK = 0xFF3E2311;
    public static final int WOOD_MID = 0xFF6B4120;
    public static final int WOOD_LIGHT = 0xFF945D30;
    public static final int WOOD_TRIM = 0xFFB87B42;

    // Carved tombstone stone
    public static final int STONE_DARK = 0xFF313936;
    public static final int STONE_MID = 0xFF535F5A;
    public static final int STONE_TOP = 0xFF7B8881;
    public static final int STONE_HOVER = 0xFF6C8566;
    public static final int SLATE_INSET = 0xFF1E2622;

    // Lawn grass & zombie lime glow
    public static final int GRASS_DARK = 0xFF215215;
    public static final int GRASS_MID = 0xFF3F8B25;
    public static final int GRASS_BRIGHT = 0xFF77DA3F;
    public static final int LIME_GLOW = 0xFF8CFF52;
    public static final int LIME_SOFT = 0xFF58D647;

    // Brass / parchment / accents
    public static final int GOLD = 0xFFF2C84B;
    public static final int GOLD_DARK = 0xFF9E6E14;
    public static final int BONE_TEXT = 0xFFF6F1DE;
    public static final int MUTED_TEXT = 0xFFC2C9B4;
    public static final int DANGER = 0xFFE5534B;
    public static final int DANGER_DARK = 0xFF7B201E;
    public static final int INFO = 0xFF58C7E8;

    private static final float[] FIREFLY_X = {0.06f, 0.14f, 0.23f, 0.34f, 0.45f, 0.56f, 0.67f, 0.74f, 0.83f, 0.91f,
            0.12f, 0.29f, 0.48f, 0.61f, 0.79f, 0.95f, 0.39f, 0.52f};
    private static final float[] FIREFLY_Y = {0.22f, 0.62f, 0.41f, 0.74f, 0.29f, 0.66f, 0.38f, 0.78f, 0.49f, 0.25f,
            0.84f, 0.55f, 0.82f, 0.46f, 0.71f, 0.64f, 0.18f, 0.34f};
    private static final float[] FIREFLY_SPEED = {0.65f, 0.9f, 0.55f, 0.8f, 1.0f, 0.7f, 0.6f, 0.95f, 0.75f, 0.5f,
            0.85f, 0.68f, 0.72f, 0.88f, 0.62f, 0.92f, 0.58f, 0.79f};

    private PvzTheme() {
    }

    public static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    // ------------------------------------------------------------------ backdrop

    /** Draws the full-screen twilight PvZ backyard with subtle mouse parallax, drifting mist and fireflies. */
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
            // fallback twilight sky + checkerboard grass
            c.gradientV(Shape.rect(0f, 0f, w, h * 0.58f, 0f), 0xFF14213B, 0xFF28473D);
            c.gradientV(Shape.rect(0f, h * 0.58f, w, h * 0.42f, 0f), GRASS_DARK, 0xFF183D12);
        }

        // drifting emerald fog ribbons above the lawn
        float mistY = h * 0.62f;
        for (int i = 0; i < 3; i++) {
            float mx = (float) Math.sin(time * (0.22f + i * 0.08f) + i * 2.1f) * 70f;
            float mw = w * (0.65f + i * 0.14f);
            float mh = 54f + i * 18f;
            float my = mistY + i * 22f;
            c.rect(w * 0.5f - mw * 0.5f + mx, my, mw, mh, mh * 0.5f,
                    Colors.alpha(i == 1 ? 0xFF6EF57B : 0xFF9DF0B8, 0.045f + 0.015f * i));
        }

        // floating golden-lime fireflies
        for (int i = 0; i < FIREFLY_X.length; i++) {
            float sp = FIREFLY_SPEED[i];
            float fx = (FIREFLY_X[i] * w + (float) Math.sin(time * sp * 0.7f + i * 1.9f) * 18f);
            float fy = (FIREFLY_Y[i] * h + (float) Math.cos(time * sp * 0.55f + i * 2.7f) * 12f);
            float tw = 0.25f + 0.75f * (float) Math.pow(0.5 + 0.5 * Math.sin(time * (1.8f + sp) + i * 3.1f), 2.0);
            int col = (i & 1) == 0 ? 0xFFE9FF70 : LIME_GLOW;
            c.circle(fx, fy, 7f + 4f * tw, Colors.alpha(col, 0.10f * tw));
            c.circle(fx, fy, 2.2f + 1.0f * tw, Colors.alpha(col, 0.55f * tw));
            c.circle(fx, fy, 1.1f, Colors.alpha(0xFFFFFFFF, 0.85f * tw));
        }

        if (dim > 0.001f) {
            c.rect(0f, 0f, w, h, 0f, Colors.alpha(0xFF07100B, dim));
        }
        c.vignette(0f, 0f, w, h, Colors.alpha(0xFF040906, 0.52f));
    }

    // ------------------------------------------------------------------ header signboard

    /** Draws the floating Zombie Client emblem + carved wooden signboard on the left/top of the main menu. */
    public static void drawMainLogo(Canvas c, float x, float y, float w, float time) {
        float bob = (float) Math.sin(time * 2.1f) * 2.5f;
        float embSize = 58f;
        float embX = x + 4f;
        float embY = y + bob;

        // lime aura behind the 3D zombie emblem
        float pulse = 0.82f + 0.18f * (float) Math.sin(time * 3.0f);
        c.circle(embX + embSize * 0.5f, embY + embSize * 0.5f, embSize * 0.68f * pulse, Colors.alpha(LIME_GLOW, 0.20f));
        c.circle(embX + embSize * 0.5f, embY + embSize * 0.5f, embSize * 0.54f, Colors.alpha(GRASS_BRIGHT, 0.28f));

        GpuTextureView emb = PvzTextures.emblem();
        Shape embShape = Shape.rect(embX, embY, embSize, embSize, 13f);
        c.shadow(embShape, 12f, Colors.alpha(0xFF000000, 0.6f), true);
        if (emb != null) {
            c.image(embShape, emb, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        } else {
            c.gradientV(embShape, GRASS_MID, GRASS_DARK);
        }
        c.stroke(embShape, 2.2f, Colors.alpha(LIME_GLOW, 0.68f));

        // wood signboard to the right of the emblem
        float tx = embX + embSize + 12f;
        float tw = w - embSize - 16f;
        float th = 52f;
        float ty = y + 3f + bob * 0.5f;
        Shape board = Shape.rect(tx, ty, tw, th, 10f);
        c.shadow(board, 10f, Colors.alpha(0xFF000000, 0.55f), true);
        c.rect(tx - 1f, ty + 3f, tw + 2f, th + 1f, 11f, OUTLINE);
        c.gradientV(board, WOOD_LIGHT, WOOD_DARK);
        // subtle plank groove
        c.rect(tx + 5f, ty + th * 0.54f, tw - 10f, 1.4f, 0.7f, Colors.alpha(OUTLINE, 0.42f));
        c.stroke(board, 2f, OUTLINE);
        c.stroke(Shape.rect(tx + 2.5f, ty + 2.5f, tw - 5f, th - 5f, 8f), 1.2f, Colors.alpha(WOOD_TRIM, 0.55f));
        // corner brass bolts
        drawBolt(c, tx + 8f, ty + 8f, 2.4f);
        drawBolt(c, tx + tw - 8f, ty + 8f, 2.4f);
        drawBolt(c, tx + 8f, ty + th - 8f, 2.4f);
        drawBolt(c, tx + tw - 8f, ty + th - 8f, 2.4f);
        // moss tuft on top edge
        drawGrassTuft(c, tx + 22f, ty + 1f, 1.0f);
        drawGrassTuft(c, tx + tw - 30f, ty + 1f, 0.85f);

        // crisp embossed title
        float titleY = ty + 20f;
        c.text(Fonts.BRAND, "ZOMBIE", tx + 15f, titleY + 1.8f, 17.5f, OUTLINE);
        c.text(Fonts.BRAND, "ZOMBIE", tx + 14f, titleY, 17.5f, LIME_GLOW);
        float zW = Fonts.BRAND.width("ZOMBIE ", 17.5f);
        c.text(Fonts.BRAND, "CLIENT", tx + 15f + zW, titleY + 1.8f, 14f, OUTLINE);
        c.text(Fonts.BRAND, "CLIENT", tx + 14f + zW, titleY, 14f, BONE_TEXT);

        c.text(Fonts.TEXT_BOLD, "Plants vs. Zombies Edition • 1.21.11", tx + 15f, ty + 38f, 8.8f,
                Colors.alpha(GOLD, 0.92f));
    }

    // ------------------------------------------------------------------ tombstone buttons

    /** Classic carved PvZ tombstone button with arch option, moss, cracks, glowing hover rim and spring press. */
    public static void drawTombstoneButton(Canvas c, float x, float y, float w, float h, String label, String sublabel,
                                           int icon, float hover, float press, boolean enabled, boolean primary,
                                           String badge) {
        float scale = 1f - press * 0.032f + hover * 0.015f;
        c.pushScale(x + w * 0.5f, y + h * 0.5f, scale);
        float dy = press * 2.2f - hover * 1.0f;
        float bx = x;
        float by = y + dy;

        float topR = primary ? 16f : 11f;
        float botR = 6f;
        Shape body = Shape.rect(bx, by, w, h, topR).radii(topR, topR, botR, botR);
        Shape shadow = Shape.rect(bx, by + 4f, w, h, topR).radii(topR, topR, botR, botR);

        if (hover > 0.01f && enabled) {
            c.shadow(body.expand(1.5f), 14f, Colors.alpha(primary ? LIME_GLOW : GRASS_BRIGHT, 0.42f * hover), true);
        } else {
            c.shadow(shadow, 9f, Colors.alpha(0xFF000000, 0.55f), true);
        }

        // dark outline + 3D stone slab extrusion
        c.fill(Shape.rect(bx - 1.5f, by + 3.2f, w + 3f, h + 1f, topR).radii(topR + 1f, topR + 1f, botR + 1f, botR + 1f),
                OUTLINE);

        int topCol = !enabled ? 0xFF3A403E
                : primary ? ColorUtil.lerp(GRASS_MID, GRASS_BRIGHT, hover * 0.55f)
                : ColorUtil.lerp(STONE_TOP, 0xFF8AA87E, hover * 0.55f);
        int botCol = !enabled ? 0xFF232826
                : primary ? ColorUtil.lerp(GRASS_DARK, 0xFF2E751C, hover * 0.45f)
                : ColorUtil.lerp(STONE_DARK, 0xFF344B34, hover * 0.45f);
        c.gradientV(body, topCol, botCol);

        // inner carved recess & subtle bevel highlight
        Shape inner = Shape.rect(bx + 3f, by + 3f, w - 6f, h - 6f, topR - 2f)
                .radii(topR - 2f, topR - 2f, Math.max(2f, botR - 2f), Math.max(2f, botR - 2f));
        c.stroke(inner, 1.4f, Colors.alpha(enabled ? (primary ? 0xFFC5FF87 : 0xFFE3EAD8) : 0xFF6B7370,
                0.28f + 0.30f * hover));
        c.stroke(body, 2.0f, OUTLINE);

        // decorative cracks (tombstone character)
        c.line(bx + w - 22f, by + 2f, bx + w - 18f, by + 10f, 1.2f, Colors.alpha(OUTLINE, 0.32f));
        c.line(bx + w - 18f, by + 10f, bx + w - 21f, by + 16f, 1.0f, Colors.alpha(OUTLINE, 0.25f));
        c.line(bx + 18f, by + h - 3f, bx + 22f, by + h - 10f, 1.1f, Colors.alpha(OUTLINE, 0.28f));

        // bottom grass strip so each button feels planted in the lawn
        c.rect(bx + 6f, by + h - 3.5f, w - 12f, 3.5f, 1.8f,
                Colors.alpha(primary ? 0xFF1D4F12 : GRASS_MID, enabled ? 0.85f : 0.35f));
        drawGrassTuft(c, bx + 14f, by + h - 1f, 0.72f);
        drawGrassTuft(c, bx + w - 18f, by + h - 1f, 0.65f);

        // icon medallion
        float cy = by + h * 0.5f - 1f;
        float textX = bx + 15f;
        if (icon != 0) {
            float ic = bx + 24f;
            c.circle(ic, cy, 11.5f, Colors.alpha(OUTLINE, 0.45f));
            c.circle(ic, cy, 9.8f, primary ? GRASS_DARK : SLATE_INSET);
            c.ring(ic, cy, 9.8f, 1.2f, Colors.alpha(primary ? LIME_GLOW : GOLD, 0.5f + 0.4f * hover));
            c.icon(icon, ic, cy, 12.5f, enabled ? (hover > 0.1f ? LIME_GLOW : BONE_TEXT) : 0xFF7B8580);
            textX = bx + 44f;
        }

        // label & optional sublabel
        int textCol = !enabled ? 0xFF8C948E : (hover > 0.25f && !primary ? 0xFFE9FFD8 : BONE_TEXT);
        if (sublabel != null && !sublabel.isEmpty()) {
            c.text(Fonts.DISPLAY, label, textX + 1.1f, cy - 4.2f, 12.8f, Colors.alpha(OUTLINE, 0.9f));
            c.text(Fonts.DISPLAY, label, textX, cy - 5.2f, 12.8f, textCol);
            c.text(Fonts.TEXT, sublabel, textX, cy + 7.2f, 8.6f,
                    Colors.alpha(primary ? 0xFFD9FFBA : MUTED_TEXT, enabled ? 0.9f : 0.55f));
        } else {
            c.text(Fonts.DISPLAY, label, textX + 1.1f, cy + 1.1f, 13.0f, Colors.alpha(OUTLINE, 0.9f));
            c.text(Fonts.DISPLAY, label, textX, cy, 13.0f, textCol);
        }

        if (badge != null && !badge.isEmpty()) {
            drawBadge(c, bx + w - 12f, cy, badge, primary ? GOLD : LIME_SOFT, true);
        }
        c.popTransform();
    }

    /** Compact wooden/brass button for secondary actions, toolbar rows and dialogs. */
    public static void drawWoodButton(Canvas c, float x, float y, float w, float h, String label, int icon,
                                      float hover, float press, boolean enabled, int style) {
        // style: 0 wood, 1 green primary, 2 danger red, 3 stone neutral
        float scale = 1f - press * 0.04f + hover * 0.02f;
        c.pushScale(x + w * 0.5f, y + h * 0.5f, scale);
        float by = y + press * 1.5f;
        Shape body = Shape.rect(x, by, w, h, 8f);
        c.fill(Shape.rect(x - 1f, by + 2.5f, w + 2f, h + 0.5f, 8.5f), OUTLINE);
        int c0, c1, rim;
        if (!enabled) {
            c0 = 0xFF3E4542;
            c1 = 0xFF282E2B;
            rim = 0xFF606865;
        } else if (style == 1) {
            c0 = ColorUtil.lerp(GRASS_MID, GRASS_BRIGHT, hover * 0.55f);
            c1 = ColorUtil.lerp(GRASS_DARK, 0xFF2B6F1B, hover * 0.4f);
            rim = LIME_GLOW;
        } else if (style == 2) {
            c0 = ColorUtil.lerp(DANGER, 0xFFFF6D63, hover * 0.45f);
            c1 = DANGER_DARK;
            rim = 0xFFFFA59D;
        } else if (style == 3) {
            c0 = ColorUtil.lerp(STONE_TOP, 0xFF8AA87E, hover * 0.5f);
            c1 = STONE_DARK;
            rim = LIME_SOFT;
        } else {
            c0 = ColorUtil.lerp(WOOD_LIGHT, WOOD_TRIM, hover * 0.5f);
            c1 = WOOD_DARK;
            rim = GOLD;
        }
        c.gradientV(body, c0, c1);
        c.stroke(body, 1.8f, OUTLINE);
        c.stroke(Shape.rect(x + 2f, by + 2f, w - 4f, h - 4f, 6f), 1.1f, Colors.alpha(rim, 0.25f + 0.45f * hover));
        float cy = by + h * 0.5f;
        int txtCol = enabled ? BONE_TEXT : 0xFF89918C;
        if (label == null || label.isEmpty()) {
            if (icon != 0) {
                c.icon(icon, x + w * 0.5f, cy, Math.min(h * 0.52f, 13.5f), txtCol);
            }
        } else {
            float tw = Fonts.TEXT_BOLD.width(label, 10.2f);
            float iconGap = icon != 0 ? 15f : 0f;
            float sx = x + (w - tw - iconGap) * 0.5f;
            if (icon != 0) {
                c.icon(icon, sx + 5.5f, cy, 11.5f, enabled && hover > 0.2f && style != 2 ? LIME_GLOW : txtCol);
                sx += iconGap;
            }
            c.text(Fonts.TEXT_BOLD, label, sx + 0.8f, cy + 0.9f, 10.2f, Colors.alpha(OUTLINE, 0.85f));
            c.text(Fonts.TEXT_BOLD, label, sx, cy, 10.2f, txtCol);
        }
        c.popTransform();
    }

    // ------------------------------------------------------------------ panels & fields

    /** Big riveted wooden-framed PvZ board with grassy crown and recessed slate interior. */
    public static void drawPanel(Canvas c, float x, float y, float w, float h, String title, int icon) {
        Shape outer = Shape.rect(x, y, w, h, 14f);
        c.shadow(outer, 18f, Colors.alpha(0xFF000000, 0.65f), true);
        c.fill(Shape.rect(x - 1.5f, y + 3.5f, w + 3f, h + 1f, 15f), OUTLINE);
        c.gradientV(outer, WOOD_LIGHT, WOOD_DARK);
        c.stroke(outer, 2.2f, OUTLINE);
        c.stroke(Shape.rect(x + 2.5f, y + 2.5f, w - 5f, h - 5f, 12f), 1.3f, Colors.alpha(WOOD_TRIM, 0.55f));

        // top grass ribbon trim
        float crownW = Math.min(w - 40f, 260f);
        drawGrassTuft(c, x + 28f, y + 1f, 1.0f);
        drawGrassTuft(c, x + w * 0.5f, y + 1f, 0.88f);
        drawGrassTuft(c, x + w - 34f, y + 1f, 1.05f);
        if (crownW > 0f) {
            c.rect(x + 14f, y + 2f, w - 28f, 3.5f, 1.8f, Colors.alpha(GRASS_MID, 0.65f));
        }

        // bolts in all four corners
        drawBolt(c, x + 10f, y + 10f, 3.0f);
        drawBolt(c, x + w - 10f, y + 10f, 3.0f);
        drawBolt(c, x + 10f, y + h - 10f, 3.0f);
        drawBolt(c, x + w - 10f, y + h - 10f, 3.0f);

        float headH = (title != null && !title.isEmpty()) ? 38f : 12f;
        if (title != null && !title.isEmpty()) {
            float hx = x + 18f;
            float hy = y + 22f;
            if (icon != 0) {
                c.circle(hx + 10f, hy, 11f, GRASS_DARK);
                c.ring(hx + 10f, hy, 11f, 1.3f, Colors.alpha(LIME_GLOW, 0.7f));
                c.icon(icon, hx + 10f, hy, 12f, LIME_GLOW);
                hx += 28f;
            }
            c.text(Fonts.BRAND, title, hx + 1.2f, hy + 1.2f, 13.5f, OUTLINE);
            c.text(Fonts.BRAND, title, hx, hy, 13.5f, BONE_TEXT);
        }

        // recessed slate inner board
        Shape inset = Shape.rect(x + 11f, y + headH, w - 22f, h - headH - 11f, 10f);
        c.gradientV(inset, 0xFF212B25, SLATE_INSET);
        c.stroke(inset, 1.6f, Colors.alpha(OUTLINE, 0.85f));
        c.stroke(inset.expand(-1.5f), 1.0f, Colors.alpha(0xFFA7C69C, 0.14f));
    }

    /** Recessed slate text field with glowing lime focus border and blinking caret. */
    public static void drawTextField(Canvas c, float x, float y, float w, float h, String text, String placeholder,
                                     boolean focused, float hover, float caretTime, boolean invalid) {
        Shape box = Shape.rect(x, y, w, h, 8f);
        c.gradientV(box, 0xFF141C17, 0xFF1D2721);
        int rim = invalid ? DANGER : (focused ? LIME_GLOW : ColorUtil.lerp(WOOD_TRIM, GRASS_BRIGHT, hover));
        c.stroke(box, focused ? 1.8f : 1.4f, Colors.alpha(rim, focused ? 0.95f : (0.4f + 0.35f * hover)));
        c.pushClip(x + 8f, y, w - 16f, h);
        float cy = y + h * 0.5f;
        SdfFont f = Fonts.TEXT_BOLD;
        String shown = text == null ? "" : text;
        if (shown.isEmpty() && !focused) {
            c.text(Fonts.TEXT, placeholder, x + 10f, cy, 9.8f, Colors.alpha(MUTED_TEXT, 0.55f));
        } else {
            float tw = f.width(shown, 10.2f);
            float avail = w - 22f;
            float ox = tw > avail ? -(tw - avail) : 0f;
            c.text(f, shown, x + 10f + ox, cy, 10.2f, invalid ? 0xFFFF9A93 : BONE_TEXT);
            if (focused && (Math.sin(caretTime * 6.4f) > -0.15f)) {
                c.rect(x + 10f + ox + tw + 1.5f, cy - 6.5f, 1.8f, 13f, 0.9f, invalid ? DANGER : LIME_GLOW);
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
        Shape pill = Shape.rect(x, cy - bh * 0.5f, bw, bh, bh * 0.5f);
        c.fill(pill, Colors.alpha(OUTLINE, 0.72f));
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
        c.rect(x, y, 5f, h, 2.5f, Colors.alpha(OUTLINE, 0.55f));
        c.gradientV(Shape.rect(x + 0.5f, ty, 4f, thumbH, 2f), GRASS_BRIGHT, GRASS_MID);
    }

    public static void drawBolt(Canvas c, float cx, float cy, float r) {
        c.circle(cx, cy + 0.6f, r + 0.8f, OUTLINE);
        c.circle(cx, cy, r, GOLD_DARK);
        c.circle(cx - r * 0.25f, cy - r * 0.25f, r * 0.45f, GOLD);
    }

    public static void drawGrassTuft(Canvas c, float x, float baseY, float s) {
        c.line(x, baseY, x - 4.5f * s, baseY - 6.5f * s, 2.0f * s, GRASS_DARK);
        c.line(x, baseY, x + 0.6f * s, baseY - 8.0f * s, 2.1f * s, GRASS_MID);
        c.line(x, baseY, x + 5.0f * s, baseY - 6.0f * s, 2.0f * s, GRASS_BRIGHT);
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
