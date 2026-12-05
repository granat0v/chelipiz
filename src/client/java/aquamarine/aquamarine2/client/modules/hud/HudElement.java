package aquamarine.aquamarine2.client.modules.hud;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Module;
import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.gui.theme.Theme;
import aquamarine.aquamarine2.client.gui.theme.ThemeManager;
import aquamarine.aquamarine2.client.render.Renderer2D;

/**
 * Base for HUD elements: position, scale, visibility animation.
 */
public abstract class HudElement extends Module {
    public double x = 10;
    public double y = 10;

    public final Setting.DoubleS scale = add(new Setting.DoubleS("Размер", 1.0, 0.6, 2.0));

    /** Entry/exit animation driven by the HUD renderer. */
    public final aquamarine.aquamarine2.client.util.Anim vis = new aquamarine.aquamarine2.client.util.Anim(0, 16);

    private boolean firstRender = true;

    public HudElement(Category category, String name, String description) {
        super(category, name, description);
    }

    @Override
    protected void onEnable() {
        if (firstRender) {
            vis.setValue(0);
            firstRender = false;
        }
        vis.setTarget(1);
    }

    @Override
    protected void onDisable() {
        vis.setTarget(0);
    }

    /** Scaled element width in HUD pixels. */
    public abstract double width(double scale);

    /** Scaled element height in HUD pixels. */
    public abstract double height(double scale);

    public abstract void render(Renderer2D r, double scale);

    protected static Theme theme() {
        return ThemeManager.get().current;
    }

    /** Draws a compact panel behind element content. */
    protected void panel(Renderer2D r, double scale, double x, double y, double w, double h) {
        Theme t = theme();
        double sigma = Math.max(3, t.shadowSigma * 0.7 * scale);

        if (t.shadowEnabled) {
            r.shadow(x + t.shadowOffsetX * scale, y + t.shadowOffsetY * scale, w, h, t.radius * scale,
                sigma, new aquamarine.aquamarine2.client.util.Color(0, 0, 0, (int) (t.shadowAlpha * 0.75)));
        }

        r.roundRect(x, y, w, h, t.radius * scale, new aquamarine.aquamarine2.client.util.Color(t.bg.r, t.bg.g, t.bg.b, (int) (t.bgAlpha * 1.9)));
        r.border(x, y, w, h, t.radius * scale, Math.max(0.8, scale),
            new aquamarine.aquamarine2.client.util.Color(t.border.r, t.border.g, t.border.b, (int) (t.borderAlpha * 0.8)));
    }
}
