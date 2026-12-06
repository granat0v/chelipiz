package aquamarine.aquamarine2.client.ui;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.ui.anim.Easing;

/**
 * The switch of the client, shared by the ClickGui and the HUD. The knob is a wide capsule that
 * covers a bit more than half of the track and stretches while it travels.
 */
public final class Switch {
    private Switch() {
    }

    /** Track with its top-left corner at (x, y); t is the animated on-state, hover in [0, 1]. */
    public static void draw(Canvas c, float x, float y, float w, float h, float t, float hover) {
        int off = Colors.lerp(Theme.CONTROL, Theme.SURFACE_ACTIVE, hover);
        c.rect(x, y, w, h, h * 0.5f, Colors.lerp(off, Theme.accent, t));
        float inset = Math.max(1.2f, h * 0.11f);
        float kh = h - inset * 2f;
        float kw = w * 0.56f + (float) Math.sin(Math.PI * Easing.clamp01(t)) * w * 0.12f;
        float kx = x + inset + (w - inset * 2f - kw) * Easing.clamp01(t);
        c.rect(kx, y + inset, kw, kh, kh * 0.5f, Colors.lerp(Theme.KNOB_OFF, Theme.KNOB, t));
    }
}
