package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.module.impl.HudModule;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

/** Per-frame state shared by all HUD elements. */
public final class HudFrame {
    public MinecraftClient client;
    public ClientPlayerEntity player;
    public HudModule settings;
    public float screenW;
    public float screenH;
    public float dt;
    /** The HUD editor is open: elements without content draw a sample instead. */
    public boolean editing;

    /** Blurred, tinted panel with a hairline edge, the base surface of every HUD block. */
    public void panel(Canvas c, Shape shape) {
        panel(c, shape, true);
    }

    public void panel(Canvas c, Shape shape, boolean outline) {
        int tint = Math.round(settings.opacity.get().floatValue() * 2.55f);
        c.shadow(shape, 18f, Colors.alpha(Theme.SHADOW, 0.7f), true);
        if (settings.blur.enabled()) {
            c.backdrop(shape, Colors.withAlpha(Theme.PANEL_TINT, tint));
        } else {
            c.fill(shape, Colors.withAlpha(Theme.PANEL_TINT, Math.max(tint, 0xD0)));
        }
        if (outline) {
            c.stroke(shape, 1f, Theme.HAIRLINE);
        }
    }

    /** Panel surface without shadow and outline, for shapes that are drawn as several merged pieces. */
    public void surface(Canvas c, Shape shape) {
        int tint = Math.round(settings.opacity.get().floatValue() * 2.55f);
        if (settings.blur.enabled()) {
            c.backdrop(shape, Colors.withAlpha(Theme.PANEL_TINT, tint));
        } else {
            c.fill(shape, Colors.withAlpha(Theme.PANEL_TINT, 0xF2));
        }
    }
}
