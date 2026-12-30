package zombie.client.ui;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;

/**
 * Glass surface for the client screens: material fill, smoked tint, ambient shadow
 * and a crisp hairline rim.
 */
public final class Glass {
    private Glass() {
    }

    public static void pane(Canvas c, Shape shape, float shadow) {
        if (shadow > 0f) {
            c.shadow(shape, shadow, Theme.SHADOW, true);
        }
        Material.menu(c, shape, Theme.PANEL_TINT);
        float smoke = Material.smoke();
        if (smoke > 0.01f) {
            // the smoke sits in the theme's own panel colour, not a fixed blue-black
            int tint = Theme.solidPanel();
            int base = Theme.DARK ? Colors.alpha(tint, smoke)
                    : Colors.alpha(tint, Math.min(0.92f, smoke + 0.18f));
            c.fill(shape, base);
        }
        float ba = Material.borderAlpha();
        if (ba > 0.005f) {
            c.stroke(shape, 0.65f, Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, ba));
        }
    }
}
