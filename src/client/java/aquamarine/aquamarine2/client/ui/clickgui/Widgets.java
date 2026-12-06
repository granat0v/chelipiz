package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.Switch;

/** Shared sizes and small controls of the ClickGui. */
final class Widgets {
    static final float TITLE = 22f;
    static final float NAME = 10.5f;
    static final float DESC = 8f;
    static final float LABEL = 9f;
    static final float SMALL = 8.5f;

    static final float SWITCH_W = 26f;
    static final float SWITCH_H = 12f;

    private Widgets() {
    }

    /**
     * Switch with its top-left corner at (x, y); t is the animated on-state, hover in [0, 1].
     * The knob is a wide capsule that fills a bit more than half of the track and stretches
     * while it travels.
     */
    static void drawSwitch(Canvas c, float x, float y, float t, float hover) {
        drawSwitch(c, x, y, SWITCH_W, SWITCH_H, t, hover);
    }

    static void drawSwitch(Canvas c, float x, float y, float w, float h, float t, float hover) {
        Switch.draw(c, x, y, w, h, t, hover);
    }

    /** Width of a keycap for the label. */
    static float keycapWidth(String label) {
        return Fonts.TEXT_BOLD.width(label, 7.5f) + 10f;
    }

    /** Small keycap with the key name, right-aligned at {@code right}. Returns its width. */
    static float keycap(Canvas c, String label, float right, float cy, int fill, int text) {
        float w = keycapWidth(label);
        float h = 13f;
        c.rect(right - w, cy - h * 0.5f, w, h, 4f, fill);
        c.textCentered(Fonts.TEXT_BOLD, label, right - w * 0.5f, cy, 7.5f, text);
        return w;
    }

    /** Text button; primary ones are filled with the accent. Returns nothing, hit-test with {@link #inside}. */
    static void button(Canvas c, String label, float x, float y, float w, float h, boolean primary, float hover) {
        int fill = primary ? Colors.lerp(Theme.accent, Theme.TEXT, hover * 0.12f)
                : Colors.lerp(Theme.SURFACE_HOVER, Theme.SURFACE_ACTIVE, hover);
        c.rect(x, y, w, h, Math.min(8f, h * 0.5f), fill);
        c.textCentered(Fonts.TEXT_BOLD, label, x + w * 0.5f, y + h * 0.5f, LABEL, primary ? Theme.ON_ACCENT : Theme.TEXT);
    }

    static float buttonWidth(String label) {
        return Fonts.TEXT_BOLD.width(label, LABEL) + 24f;
    }

    static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && my >= y && mx < x + w && my < y + h;
    }
}
