package zombie.client.ui;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.ui.anim.Easing;

/**
 * The switch of the client, shared by the ClickGui, the HUD and the menus. Styled as a wide pill
 * track with an elongated white capsule knob that sits inset evenly from the edges and stretches
 * subtly as it travels between off and on.
 */
public final class Switch {
    private Switch() {
    }

    /** Track with its top-left corner at (x, y); t is the animated on-state, hover in [0, 1]. */
    public static void draw(Canvas c, float x, float y, float w, float h, float t, float hover) {
        float e = Easing.clamp01(t);
        float trackR = h * 0.5f;
        int offTrack = Theme.DARK ? Colors.lerp(0xFF3A3C41, 0xFF474A50, hover)
                : Colors.lerp(Theme.CONTROL, Theme.SURFACE_ACTIVE, hover);
        int trackCol = Colors.lerp(offTrack, Theme.accent, e);
        Shape track = Shape.rect(x, y, w, h, trackR);
        c.fill(track, trackCol);
        c.stroke(track, 0.5f, Colors.alpha(0xFFFFFFFF, Theme.DARK ? 0.06f + 0.05f * hover : 0.14f));

        float inset = Math.max(1.25f, h * 0.11f);
        float knobH = Math.max(2f, h - inset * 2f);
        float travel = (float) Math.sin(Math.PI * e);
        float baseW = Math.min(w - inset * 2f - Math.max(2f, h * 0.25f), Math.max(knobH * 1.35f, w * 0.56f));
        float knobW = Math.min(w - inset * 2f, baseW * (1f + 0.09f * travel + 0.03f * hover));
        float minX = x + inset;
        float maxX = x + w - inset - knobW;
        float kx = minX + (maxX - minX) * e;
        float ky = y + inset;
        float kr = knobH * 0.5f;

        Shape knob = Shape.rect(kx, ky, knobW, knobH, kr);
        c.shadow(Shape.rect(kx, ky + 0.35f, knobW, knobH, kr), Math.max(1.8f, h * 0.2f), 0x38000000, false);
        int knobCol = Colors.lerp(Theme.DARK ? 0xFFF7F8FA : Theme.KNOB, Theme.KNOB, e);
        c.fill(knob, knobCol);
    }
}
