package aquamarine.aquamarine2.client.camera;

import aquamarine.aquamarine2.client.module.impl.render.BetterMinecraft;
import aquamarine.aquamarine2.client.module.impl.render.FreeLook;
import aquamarine.aquamarine2.client.module.impl.render.Zoom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

/**
 * Camera state shared by the camera mixins: the zoom, the free-look hand-off and the smoothing of BetterMinecraft.
 * {@link #frame()} runs once per frame at the start of {@code GameRenderer.render}, before the camera is updated;
 * the mixins only read the result.
 */
public final class CameraController {
    private static final MinecraftClient mc = MinecraftClient.getInstance();

    private static long lastNanos;
    private static float dt = 1f / 60f;

    // BetterMinecraft: the eased camera (smooth F5) and its trailing position (smooth player motion)
    private static float aimYaw;
    private static float aimPitch;
    private static boolean smoothing;
    private static double trailX;
    private static double trailY;
    private static double trailZ;
    private static double targetX;
    private static double targetY;
    private static double targetZ;
    private static boolean trailing;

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

    /** Camera yaw: the free-look camera, the smoothed third-person angle, or vanilla. */
    public static float yaw(Entity entity, float vanilla) {
        if (FreeLook.overrides() && entity == mc.player) {
            return FreeLook.yaw(vanilla);
        }
        return smoothing ? aimYaw : vanilla;
    }

    /** Camera pitch, see {@link #yaw}. */
    public static float pitch(Entity entity, float vanilla) {
        if (FreeLook.overrides() && entity == mc.player) {
            return FreeLook.pitch(vanilla);
        }
        return smoothing ? aimPitch : vanilla;
    }

    /**
     * Runs once per frame after the camera angles are known: eases the smoothed third-person view toward the
     * vanilla one (smooth F5) and trails the camera position behind the player (smooth player motion).
     */
    public static void smooth(float targetYaw, float targetPitch, double x, double y, double z) {
        BetterMinecraft bm = BetterMinecraft.active();
        boolean smooth = bm != null && bm.smoothCamera();
        if (smoothing != smooth) {
            if (!smoothing) {
                aimYaw = targetYaw;
                aimPitch = targetPitch;
            }
            smoothing = smooth;
        }
        if (smoothing) {
            float k = (float) (1f - Math.exp(-dt * bm.f5Ease()));
            // Interpolate the shortest angular distance directly; a linear lerp first would cross zero at +/-180°.
            float dy = MathHelper.wrapDegrees(targetYaw - aimYaw);
            aimYaw += dy * k;
            aimPitch = MathHelper.clamp(aimPitch + (targetPitch - aimPitch) * k, -90f, 90f);
        }
        targetX = x;
        targetY = y;
        targetZ = z;
        boolean trail = bm != null && bm.smoothPosition();
        if (trailing != trail) {
            if (!trailing) {
                trailX = x;
                trailY = y;
                trailZ = z;
            }
            trailing = trail;
        }
        if (trailing) {
            float distance = (float) (Math.abs(x - trailX) + Math.abs(y - trailY) + Math.abs(z - trailZ));
            if (distance > 8f) {
                // A teleport or respawn is a camera cut, not a long cinematic pan.
                trailX = x;
                trailY = y;
                trailZ = z;
            } else {
                float k = (float) (1f - Math.exp(-dt * bm.motionEase()));
                trailX += (x - trailX) * k;
                trailY += (y - trailY) * k;
                trailZ += (z - trailZ) * k;
            }
        }
    }

    /**
     * Applies the smooth-motion offset to a vanilla camera position. Keeping the input offset is essential in F5:
     * Camera.update also calls setPos for the third-person collision distance, not only for the player's position.
     */
    public static double[] position(double x, double y, double z) {
        if (trailing) {
            return new double[]{x + trailX - targetX, y + trailY - targetY, z + trailZ - targetZ};
        }
        return new double[]{x, y, z};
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
