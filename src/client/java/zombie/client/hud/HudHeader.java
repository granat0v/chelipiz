package zombie.client.hud;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Easing;

/**
 * Minimalist editorial header shared by list-like HUD blocks: a glowing accent micro-notch,
 * clean accent icon (no box), crisp bold title and a fading hairline divider underneath.
 */
public final class HudHeader {
    public static final float HEIGHT = 18.5f;
    public static final float TILE = 11f;
    public static final float TITLE = 8.5f;
    private static final float TITLE_GAP = 5f;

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

    public static float width(String title, float k) {
        return (TILE + TITLE_GAP) * k + Fonts.TEXT_BOLD.width(title, TITLE * k);
    }

    public static float width(String title) {
        return width(title, 1f);
    }

    public static float titleWidth(String title, float k) {
        return Fonts.TEXT_BOLD.width(title, TITLE * k);
    }

    /** Clean accent icon fading smoothly into place. */
    public void tile(Canvas c, int icon, float cx, float cy, float k) {
        float e = Easing.outCubic(Easing.clamp01(time / 0.18f));
        if (e <= 0.01f) {
            return;
        }
        c.pushAlpha(e);
        c.icon(icon, cx, cy, 9.2f * k, Colors.alpha(Theme.accent, 0.95f));
        c.popAlpha();
    }

    /** Bold title fading in with a subtle slide from the icon side. */
    public void title(Canvas c, String title, float x, float cy, float k, boolean fromRight) {
        float e = Easing.outCubic(Easing.clamp01((time - 0.02f) / 0.20f));
        if (e <= 0.01f) {
            return;
        }
        float shift = (1f - e) * 2.5f * (fromRight ? 1f : -1f);
        c.pushAlpha(e);
        c.text(Fonts.TEXT_BOLD, title, x + shift, cy, TITLE * k, Theme.TEXT);
        c.popAlpha();
    }

    /** Signature glowing micro-notch placed on the outer edge of the header. */
    public void notch(Canvas c, float x, float cy, float k) {
        float e = Easing.outCubic(Easing.clamp01(time / 0.32f));
        HudStyle.notch(c, x, cy, 8f * k, Theme.accent, e);
    }

    public void haze(Canvas c, Shape shape) {
    }

    public void wash(Canvas c, Shape shape, boolean fromRight) {
    }

    /** Fading hairline under the header. */
    public void divider(Canvas c, float x, float y, float w) {
        float e = Easing.clamp01((time - 0.04f) / 0.28f);
        HudStyle.divider(c, x, y, w, e);
    }
}
