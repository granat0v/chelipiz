package aquamarine.aquamarine2.client.ui;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.ui.anim.Easing;

/**
 * The switch of the client, shared by the ClickGui, the HUD and the menus. The knob is a circle that grows a little
 * while it travels and while hovered, with a soft shadow under it; the track fills with the accent behind it.
 */
public final class Switch {
    private Switch() {
    }

    /** Track with its top-left corner at (x, y); t is the animated on-state, hover in [0, 1]. */
    public static void draw(Canvas c, float x, float y, float w, float h, float t, float hover) {
        float e = Easing.clamp01(t);
        int off = Colors.lerp(Theme.CONTROL, Theme.SURFACE_ACTIVE, hover);
        c.rect(x, y, w, h, h * 0.5f, Colors.lerp(off, Theme.accent, e));
        float inset = Math.max(1.3f, h * 0.12f);
        float travel = (float) Math.sin(Math.PI * e);
        float r = (h - inset * 2f) * 0.5f * (1f + 0.06f * hover + 0.05f * travel);
        float cx = x + h * 0.5f + (w - h) * e;
        float cy = y + h * 0.5f;
        c.shadow(Shape.circle(cx, cy + 0.4f, r), Math.max(2f, h * 0.22f), 0x40000000, false);
        c.fill(Shape.circle(cx, cy, r), Colors.lerp(Theme.KNOB_OFF, Theme.KNOB, e));
    }
}
