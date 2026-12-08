package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.module.impl.HudModule;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Material;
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
    /** The chat is open, so blocks with controls can be used. */
    public boolean chatOpen;
    /** Mouse position in logical screen units. */
    public float mouseX;
    public float mouseY;
    /** Mapping of the block being drawn to GUI-scaled units: gui = v + local * vk. */
    public float vx;
    public float vy;
    public float vk;

    public float gx(float local) {
        return vx + local * vk;
    }

    public float gy(float local) {
        return vy + local * vk;
    }

    /** Blurred panel tinted with the theme background and a hairline edge: the base of every HUD block. */
    public void panel(Canvas c, Shape shape) {
        panel(c, shape, true);
    }

    public void panel(Canvas c, Shape shape, boolean outline) {
        c.shadow(shape, 12f, Colors.alpha(Theme.SHADOW, 0.5f), true);
        surface(c, shape);
        if (outline) {
            c.stroke(shape, 1f, Theme.HAIRLINE);
        }
    }

    /** Panel surface without shadow and outline, for shapes that are drawn as several merged pieces. */
    public void surface(Canvas c, Shape shape) {
        Material.hud(c, shape, Theme.PANEL_TINT);
    }
}
