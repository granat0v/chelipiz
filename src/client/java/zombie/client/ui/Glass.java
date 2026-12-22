package zombie.client.ui;

import zombie.client.hud.HudStyle;
import zombie.client.module.impl.HudModule;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;

/**
 * ClickGui glass surface carrying the same HUD effects (ambient shadow, material, smoked glass
 * tint, top specular sheen, optional tint haze, light sweep and crisp hairline rim) — without the
 * bottom gradient underglow line.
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
            int base = Theme.DARK ? Colors.alpha(0xFF0B0E14, smoke)
                    : Colors.alpha(0xFFF6F8FB, Math.min(0.92f, smoke + 0.18f));
            c.fill(shape, base);
        }
        c.gradientV(shape, Theme.DARK ? Colors.alpha(0xFFFFFFFF, 0.065f) : 0x36FFFFFF, 0x00000000);
        HudModule hud = HudModule.get();
        if (hud != null && hud.tintGlow.enabled()) {
            c.gradientH(shape, Colors.alpha(Theme.accent, 0.045f), Colors.alpha(Theme.ACCENT_2, 0.045f));
        }
        HudStyle.lightSweep(c, shape);
        float ba = Material.borderAlpha();
        if (ba > 0.005f) {
            c.stroke(shape, 0.65f, Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, ba));
        }
    }
}
