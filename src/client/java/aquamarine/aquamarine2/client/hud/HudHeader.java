package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;

/**
 * Header of a HUD block: the icon on a small glowing tile and the title, nothing else (no counters).
 * The tile is a soft accent gradient with a faint rim and glow; the title carries a quiet gradient
 * from the text color into the accent. Inside a whole panel the header sits on a faint drifting
 * haze and ends in a hairline that fades out toward both sides; as a piece of its own (semi-split
 * and split views) it is larger and gets an accent wash from the icon side.
 * <p>
 * Every time the block appears the tile fades and settles in, the title slides in from the icon and
 * the hairline opens from the middle. Nothing bounces.
 */
public final class HudHeader {
    /** Height inside a whole panel. */
    public static final float HEIGHT = 18f;
    /** Height as its own piece. */
    public static final float HEIGHT_PIECE = 25f;
    /** Size factor of a header piece relative to the in-panel one. */
    public static final float PIECE_SCALE = 1.22f;
    public static final float TILE = 13f;
    public static final float TITLE = 9f;
    private static final float TITLE_GAP = 6f;

    private float time = 10f;
    private boolean active;

    /** Advances the animation; while inactive the intro is rewound so it plays on the next show. */
    public void update(float dt, boolean active) {
        if (active && !this.active) {
            time = 0f;
        }
        this.active = active;
        if (active) {
            time += dt;
        }
    }

    /** Width taken by the tile, the gap and the title at size factor {@code k}. */
    public static float width(String title, float k) {
        return (TILE + TITLE_GAP) * k + Fonts.TEXT_BOLD.width(title, TITLE * k);
    }

    public static float width(String title) {
        return width(title, 1f);
    }

    public static float titleWidth(String title, float k) {
        return Fonts.TEXT_BOLD.width(title, TITLE * k);
    }

    /** The accent tile with the icon, centered at (cx, cy). */
    public void tile(Canvas c, int icon, float cx, float cy, float k) {
        float e = Easing.outCubic(Easing.clamp01(time / 0.35f));
        if (e <= 0.01f) {
            return;
        }
        float s = TILE * k * (0.9f + 0.1f * e);
        float r = 4.2f * k;
        Shape box = Shape.rect(cx - s * 0.5f, cy - s * 0.5f, s, s, r);
        c.pushAlpha(e);
        c.shadow(box, 6f * k, Colors.alpha(Theme.accent, 0.22f), false);
        c.gradientV(box, Colors.alpha(Theme.accent, 0.3f), Colors.alpha(Theme.ACCENT_2, 0.1f));
        c.stroke(box, 1f, Colors.alpha(Theme.accent, 0.2f));
        c.icon(icon, cx, cy, 8.5f * k, Theme.accent);
        c.popAlpha();
    }

    /** The title starting at {@code x}; it slides in from the tile side ({@code fromRight} for mirrored blocks). */
    public void title(Canvas c, String title, float x, float cy, float k, boolean fromRight) {
        float e = Easing.outCubic(Easing.clamp01((time - 0.06f) / 0.45f));
        if (e <= 0.01f) {
            return;
        }
        float size = TITLE * k;
        float tw = Fonts.TEXT_BOLD.width(title, size);
        float shift = (1f - e) * 4f * (fromRight ? 1f : -1f);
        float tx = x + shift;
        c.pushAlpha(e);
        int end = Colors.lerp(Theme.TEXT, Theme.accent, 0.4f);
        if (fromRight) {
            c.beginGradient(tx + tw, cy, tx, cy, end);
        } else {
            c.beginGradient(tx, cy, tx + tw, cy, end);
        }
        c.text(Fonts.TEXT_BOLD, title, tx, cy, size, Theme.TEXT);
        c.endGradient();
        c.popAlpha();
    }

    /**
     * Haze behind the header in a whole panel: the two accent colors drift into each other at a low
     * strength, so the header reads as tinted glass rather than a colored bar.
     */
    public void haze(Canvas c, Shape shape) {
        float e = Easing.clamp01(time / 0.4f);
        if (e > 0.01f) {
            c.haze(shape, Colors.alpha(Theme.accent, 0.09f * e), Theme.ACCENT_2, time * 0.8f + 3f);
        }
    }

    /** Accent wash over a header piece, strongest on the icon side and gone at the other end. */
    public void wash(Canvas c, Shape shape, boolean fromRight) {
        float e = Easing.clamp01(time / 0.4f);
        if (e <= 0.01f) {
            return;
        }
        int strong = Colors.alpha(Theme.accent, 0.13f * e);
        int none = Colors.alpha(Theme.ACCENT_2, 0f);
        if (fromRight) {
            c.gradientH(shape, none, strong);
        } else {
            c.gradientH(shape, strong, none);
        }
    }

    /** Hairline under the header in a whole panel: opens from the middle and fades out toward both ends. */
    public void divider(Canvas c, float x, float y, float w) {
        float e = Easing.outCubic(Easing.clamp01((time - 0.1f) / 0.6f));
        if (e <= 0.01f) {
            return;
        }
        float ww = w * e;
        float cx = x + w * 0.5f;
        c.fadeLine(Shape.rect(cx - ww * 0.5f, y - 2f, ww, 4f, 2f), Colors.alpha(Theme.accent, 0.07f));
        c.fadeLine(Shape.rect(cx - ww * 0.5f, y - 0.5f, ww, 1f), Colors.alpha(Theme.accent, 0.5f));
    }
}
