package aquamarine.aquamarine2.client.ui;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;

/** The ClickGui surfaces: shadow, the menu material tinted with the theme background, hairline edge. */
public final class Glass {
    private Glass() {
    }

    public static void pane(Canvas c, Shape shape, float shadow) {
        if (shadow > 0f) {
            c.shadow(shape, shadow, Theme.SHADOW, true);
        }
        Material.menu(c, shape, Theme.PANEL_TINT);
        c.stroke(shape, 1f, Theme.HAIRLINE);
    }
}
