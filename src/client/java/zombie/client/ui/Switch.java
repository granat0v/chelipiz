package zombie.client.ui;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.ui.anim.Easing;

/**
 * The switch of the client, shared by the ClickGui, the HUD and the menus. A flat rectangular
 * bat on a quiet track: no capsule, no shadow, no dissolve — the track takes the accent while
 * the knob travels, and the knob stays paper-white in both states.
 */
public final class Switch {
    private Switch() {
    }

    /** Track with its top-left corner at (x, y); t is the animated on-state, hover in [0, 1]. */
    public static void draw(Canvas c, float x, float y, float w, float h, float t, float hover) {
        float e = Easing.clamp01(t);
        float r = Math.min(2f, h * 0.25f);
        int offTrack = Theme.DARK ? Colors.lerp(0xFF2B2B2F, 0xFF3A3A40, hover)
                : Colors.lerp(Theme.CONTROL, Theme.SURFACE_ACTIVE, hover);
        int trackCol = e <= 0.001f ? offTrack : (e >= 0.999f ? Theme.accent : Colors.lerp(offTrack, Theme.accent, e));
        c.fill(Shape.rect(x, y, w, h, r), trackCol);

        float knobW = Math.max(4f, h * 0.62f);
        float inset = Math.max(1.5f, (h - knobW) * 0.5f);
        float kx = x + inset + (w - inset * 2f - knobW) * e;
        c.fill(Shape.rect(kx, y + inset, knobW, h - inset * 2f, r), Theme.KNOB);
    }
}
