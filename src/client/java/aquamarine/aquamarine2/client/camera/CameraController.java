package aquamarine.aquamarine2.client.camera;

import aquamarine.aquamarine2.client.module.impl.render.FreeLook;
import aquamarine.aquamarine2.client.module.impl.render.Zoom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;

/**
 * Camera state shared by the camera mixins: the zoom and the free-look hand-off. {@link #frame()} runs once per
 * frame at the start of {@code GameRenderer.render}, before the camera is updated; the mixins only read the result.
 */
public final class CameraController {
    private static final MinecraftClient mc = MinecraftClient.getInstance();

    private static long lastNanos;
    private static float dt = 1f / 60f;

    private CameraController() {
    }

    public static void frame() {
        long now = System.nanoTime();
        dt = lastNanos == 0 ? 1f / 60f : Math.min(0.1f, Math.max(0f, (now - lastNanos) / 1.0e9f));
        lastNanos = now;
        Zoom.frame(dt);
        FreeLook.frame(dt);
    }

    /** How far a smoothed body is from the real one (no body smoothing in this client: always zero). */
    public static double bodyOffX(Entity e) {
        return 0;
    }

    public static double bodyOffY(Entity e) {
        return 0;
    }

    public static double bodyOffZ(Entity e) {
        return 0;
    }

    /** Camera yaw: the free-look camera or vanilla. */
    public static float yaw(Entity entity, float vanilla) {
        return FreeLook.overrides() && entity == mc.player ? FreeLook.yaw(vanilla) : vanilla;
    }

    /** Camera pitch, see {@link #yaw}. */
    public static float pitch(Entity entity, float vanilla) {
        return FreeLook.overrides() && entity == mc.player ? FreeLook.pitch(vanilla) : vanilla;
    }

    /** Field of view after the zoom. */
    public static float fov(float vanilla) {
        double factor = Zoom.factor();
        if (factor <= 1.0001) {
            return vanilla;
        }
        return (float) (vanilla / factor);
    }

    /** Whether the first-person hand is skipped this frame. */
    public static boolean hideHand() {
        return Zoom.hidesHand();
    }

    public static float frameDelta() {
        return dt;
    }
}
