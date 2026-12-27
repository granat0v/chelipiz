package zombie.client.hud;

import zombie.client.module.impl.HudModule;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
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

    /** A faceted HUD plate (see {@link HudChrome#plate}). */
    public void panel(Canvas c, Shape shape) {
        HudChrome.plate(c, shape);
    }

    public void panel(Canvas c, Shape shape, boolean outline) {
        HudChrome.plate(c, shape);
    }

    /** Card material without shadow and outline, for shapes that are drawn as several merged pieces. */
    public void surface(Canvas c, Shape shape) {
        HudStyle.material(c, shape);
        HudStyle.lightSweep(c, shape);
    }
}
