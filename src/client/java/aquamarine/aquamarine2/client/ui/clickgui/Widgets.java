package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;

/** Shared sizes and small controls of the ClickGui. */
final class Widgets {
    static final float TITLE = 14f;
    static final float NAME = 10.5f;
    static final float DESC = 8f;
    static final float LABEL = 9f;
    static final float SMALL = 8.5f;

    static final float SWITCH_W = 24f;
    static final float SWITCH_H = 13f;

    private Widgets() {
    }

    /** Switch with its top-left corner at (x, y); t is the animated on-state, hover in [0, 1]. */
    static void drawSwitch(Canvas c, float x, float y, float t, float hover) {
        int off = Colors.lerp(Theme.CONTROL, Theme.SURFACE_ACTIVE, hover);
        c.rect(x, y, SWITCH_W, SWITCH_H, SWITCH_H * 0.5f, Colors.lerp(off, Theme.accent, t));
        float r = 4.5f + hover * 0.4f;
        float cx = x + SWITCH_H * 0.5f + t * (SWITCH_W - SWITCH_H);
        c.circle(cx, y + SWITCH_H * 0.5f, r, Colors.lerp(Theme.TEXT_DIM, 0xFFFFFFFF, t));
    }

    static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && my >= y && mx < x + w && my < y + h;
    }
}
