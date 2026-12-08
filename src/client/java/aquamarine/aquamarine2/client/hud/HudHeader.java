package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;

/**
 * Header of a HUD block: a plain accent icon and a solid title, nothing else - no tile, glow, gradient text or
 * haze. Inside a whole panel it ends in a hairline; as a piece of its own (semi-split and split views) it is
 * larger. When the block appears the icon and title fade in; nothing bounces.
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

    /**
     * The icon, centered at (cx, cy): plain, in the accent, no tile, glow or rim. It settles in with a short fade
     * when the block appears.
     */
    public void tile(Canvas c, int icon, float cx, float cy, float k) {
        float e = Easing.outCubic(Easing.clamp01(time / 0.3f));
        if (e <= 0.01f) {
            return;
        }
        c.pushAlpha(e);
        c.icon(icon, cx, cy, 9.5f * k, Colors.alpha(Theme.accent, 0.9f));
        c.popAlpha();
    }

    /** The title starting at {@code x}: one solid colour, fading in with a small slide from the icon side. */
    public void title(Canvas c, String title, float x, float cy, float k, boolean fromRight) {
        float e = Easing.outCubic(Easing.clamp01((time - 0.04f) / 0.35f));
        if (e <= 0.01f) {
            return;
        }
        float shift = (1f - e) * 3f * (fromRight ? 1f : -1f);
        c.pushAlpha(e);
        c.text(Fonts.TEXT_BOLD, title, x + shift, cy, TITLE * k, Theme.TEXT);
        c.popAlpha();
    }

    /** Nothing behind the header in a whole panel: the panel itself is the surface. */
    public void haze(Canvas c, Shape shape) {
    }

    /** Header pieces carry no colour wash; they are plain surfaces like the rows. */
    public void wash(Canvas c, Shape shape, boolean fromRight) {
    }

    /** A plain hairline under the header in a whole panel, inset like the rows. */
    public void divider(Canvas c, float x, float y, float w) {
        float e = Easing.clamp01((time - 0.05f) / 0.3f);
        if (e <= 0.01f) {
            return;
        }
        c.rect(x, y - 0.5f, w, 1f, 0f, Colors.alpha(Theme.HAIRLINE, e));
    }
}
