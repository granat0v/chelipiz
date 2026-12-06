package aquamarine.aquamarine2.client.ui;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;

/** The ClickGui surfaces: shadow, liquid glass tinted with the theme background, hairline edge. */
public final class Glass {
    private Glass() {
    }

    public static void pane(Canvas c, Shape shape, float shadow) {
        if (shadow > 0f) {
            c.shadow(shape, shadow, Theme.SHADOW, true);
        }
        c.glass(shape, Theme.PANEL_TINT, bevel(), 18f * Theme.GLASS, Theme.HIGHLIGHT);
        c.stroke(shape, 1f, Theme.HAIRLINE);
    }

    /** Width of the curved edge band; a stronger glass gets a thicker pane. */
    public static float bevel() {
        return 8f + 10f * Theme.GLASS;
    }
}
