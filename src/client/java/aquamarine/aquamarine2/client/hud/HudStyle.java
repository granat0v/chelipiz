package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Material;
import aquamarine.aquamarine2.client.ui.Theme;

/**
 * The look of the HUD in one place: sizes, corners, type and the surfaces every block is built from. Blocks do not
 * pick their own radii, paddings or greys; they ask here, so the HUD reads as one family with the ClickGui.
 * <p>
 * The language is the ClickGui's: a blurred <i>card</i> (the panel, with a soft shadow, a faint light falling on its
 * top and a hairline edge) that holds lighter <i>inner</i> surfaces, the way the ClickGui panel holds module cards.
 * A whole block is one card; a semi-split block is one card whose rows sit in inner pieces; a split block is a group
 * of small cards.
 */
public final class HudStyle {
    /** Corner of a block. */
    public static final float R_CARD = 9f;
    /** Corner of a separate piece of a split block. */
    public static final float R_PIECE = 7f;
    /** Corner of an inner surface; R_CARD minus the inset, so the two outlines stay parallel. */
    public static final float R_INNER = 6f;
    /** Inset of inner surfaces from the edge of their card. */
    public static final float INSET = 3f;
    /** Gap between the pieces of a semi-split block. */
    public static final float GAP_SEMI = 2f;
    /** Gap between the cards of a split block. */
    public static final float GAP_SPLIT = 3f;

    /** Type scale. */
    public static final float T_TITLE = 9f;
    public static final float T_BODY = 8.5f;
    public static final float T_SMALL = 7f;
    /** Height of a list row inside a card and as a piece of its own. */
    public static final float ROW = 16f;
    public static final float ROW_PIECE = 19f;
    public static final float ICON = 10f;

    private static final float SHADOW_BLUR = 14f;

    private HudStyle() {
    }

    // ------------------------------------------------------------------ surfaces

    /** A block: shadow, blurred material, light on the top half and the hairline edge. */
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

    /** Only the soft shadow under a card. */
    public static void shadow(Canvas c, Shape shape) {
        c.shadow(shape, SHADOW_BLUR, Colors.alpha(Theme.SHADOW, 0.42f), true);
    }

    /** The card material without shadow, light and edge, for bodies drawn as several touching pieces. */
    public static void material(Canvas c, Shape shape) {
        Material.hud(c, shape, Theme.PANEL_TINT);
    }

    /** Light from above: the top of a card is a touch brighter, fading out toward its bottom. */
    public static void sheen(Canvas c, Shape shape) {
        if (Theme.DARK) {
            c.gradientV(shape, 0x0BFFFFFF, 0x00FFFFFF);
        }
        lightSweep(c, shape);
    }

    /**
     * Now and then a slow band of light glides over the block from its top-left corner to the bottom-right one.
     * Every block runs it a little after the one to its upper left, so it reads as one light passing over the
     * screen; it takes about three seconds, eased at both ends, then rests.
     */
    public static void lightSweep(Canvas c, Shape shape) {
        aquamarine.aquamarine2.client.module.impl.HudModule hud = aquamarine.aquamarine2.client.module.impl.HudModule.get();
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
        int light = hud.sweep.is("Яркий") ? 0x26FFFFFF : 0x14FFFFFF;
        c.sweep(shape, Theme.DARK ? light : (light & 0xFF000000) | 0xFFFFFF, pos);
    }

    /** The hairline outline of a card. */
    public static void edge(Canvas c, Shape shape) {
        c.stroke(shape, 1f, Theme.HAIRLINE);
    }

    /** A lighter surface inside a card (rows, the icon column, a portrait well): the ClickGui's module card. */
    public static void inner(Canvas c, Shape shape) {
        c.fill(shape, Theme.SURFACE);
    }

    /** An inner surface that is lit (a selected slot, an enabled row). */
    public static void innerLit(Canvas c, Shape shape, float t) {
        if (t <= 0.004f) {
            inner(c, shape);
            return;
        }
        c.fill(shape, Colors.lerp(Theme.SURFACE, Colors.withAlpha(Theme.accent, 0x2E), t));
    }

    /** A recessed area (portrait, artwork): darker than the card. */
    public static void well(Canvas c, Shape shape) {
        c.fill(shape, Theme.WELL);
    }

    // ------------------------------------------------------------------ small parts

    /** A keycap with the key name, lit toward the accent by {@code on}. Returns its width. */
    public static float keycap(Canvas c, String key, float x, float cy, float on) {
        float size = 7.5f;
        float w = keycapWidth(key);
        float h = 12f;
        int fill = Colors.lerp(Theme.CONTROL, Colors.withAlpha(Theme.accent, 0x38), on);
        int text = Colors.lerp(Theme.TEXT_DIM, Theme.accent, on);
        c.rect(x, cy - h * 0.5f, w, h, 4f, fill);
        c.textCentered(Fonts.TEXT_BOLD, key, x + w * 0.5f, cy, size, text);
        return w;
    }

    public static float keycapWidth(String key) {
        return Math.max(12f, Fonts.TEXT_BOLD.width(key, 7.5f) + 9f);
    }

    /**
     * A thin meter: the track, an optional trailing ghost (what was there a moment ago) and the fill. Grows from the
     * right when {@code fromRight}.
     */
    public static void meter(Canvas c, float x, float y, float w, float h, float value, float trail, int color,
                             boolean fromRight) {
        float r = h * 0.5f;
        c.rect(x, y, w, h, r, Theme.CONTROL);
        if (trail > value + 0.002f) {
            float tw = Math.max(h, w * Math.min(1f, trail));
            c.rect(fromRight ? x + w - tw : x, y, tw, h, r, Colors.alpha(Theme.TEXT, 0.28f));
        }
        if (value > 0.002f) {
            float fw = Math.max(h, w * Math.min(1f, value));
            Shape fill = Shape.rect(fromRight ? x + w - fw : x, y, fw, h, r);
            if (color == Theme.accent) {
                // the accent fill runs into the second brand colour, like the wordmark
                int end = Colors.lerp(Theme.accent, Theme.ACCENT_2, 0.7f);
                c.gradientH(fill, fromRight ? end : color, fromRight ? color : end);
            } else {
                c.fill(fill, color);
            }
        }
    }

    /** The small accent tick marking an active row. */
    public static void tick(Canvas c, float x, float cy, float t) {
        if (t <= 0.01f) {
            return;
        }
        float h = 7f * (0.4f + 0.6f * t);
        c.rect(x - 1f, cy - h * 0.5f, 2f, h, 1f, Colors.alpha(Theme.accent, t));
    }

    /** A thin divider fading out at both ends. */
    public static void divider(Canvas c, float x, float y, float w, float a) {
        if (a <= 0.01f || w <= 1f) {
            return;
        }
        c.fadeLine(Shape.rect(x, y - 0.5f, w, 1f), Colors.alpha(Theme.HAIRLINE, Math.min(1f, a * 1.6f)));
    }

    /** Value colour by how worrying it is: 0 calm (text), 1 alarming (warn). */
    public static int severity(float t) {
        return Colors.lerp(Theme.TEXT, Theme.WARN, Math.max(0f, Math.min(1f, t)));
    }

    static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }
}
