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

    // BetterMinecraft: the eased camera (smooth F5) and its trailing eye position (smooth player motion)
    private static final double SNAP_DIST_SQ = 64.0;
    private static final double MAX_TRAIL = 2.5;
    private static final double[] POS = new double[3];
    private static Entity lastEntity;
    private static float aimYaw;
    private static float aimPitch;
    private static boolean smoothing;
    private static double trailX;
    private static double trailY;
    private static double trailZ;
    private static boolean trailing;
    private static boolean allowTrailing;
    private static float trailEase = 5f;

    private CameraController() {
    }

    public static void reset() {
        lastEntity = null;
        lastNanos = 0L;
        smoothing = false;
        trailing = false;
        allowTrailing = false;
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
        return smoothing && entity == lastEntity ? aimYaw : vanilla;
    }

    /** Camera pitch, see {@link #yaw}. */
    public static float pitch(Entity entity, float vanilla) {
        if (FreeLook.overrides() && entity == mc.player) {
            return FreeLook.pitch(vanilla);
        }
        return smoothing && entity == lastEntity ? aimPitch : vanilla;
    }

    /**
     * Runs once per frame before {@code Camera.update} reads the angles: eases the smoothed third-person view toward
     * the vanilla one (smooth F5) and configures eye-position trailing (applied in {@link #position}).
     */
    public static void smooth(Entity focusedEntity, boolean thirdPerson, float targetYaw, float targetPitch) {
        if (mc.world == null || focusedEntity == null) {
            reset();
            return;
        }
        if (focusedEntity != lastEntity) {
            lastEntity = focusedEntity;
            smoothing = false;
            trailing = false;
        }
        BetterMinecraft bm = BetterMinecraft.active();
        boolean smooth = bm != null && thirdPerson && bm.smoothCamera();
        boolean wantTrail = bm != null && thirdPerson && bm.smoothPosition();
        if (bm != null) {
            trailEase = bm.motionEase();
        }
        if (!Float.isFinite(targetYaw) || !Float.isFinite(targetPitch)) {
            smoothing = false;
            allowTrailing = wantTrail;
            if (!wantTrail) {
                trailing = false;
            }
            return;
        }
        if (smoothing != smooth) {
            if (smooth) {
                aimYaw = targetYaw;
                aimPitch = targetPitch;
            }
            smoothing = smooth;
        }
        if (smoothing) {
            float k = 1f - (float) Math.exp(-dt * bm.f5Ease());
            // wrap the shortest way so the ease never spins the long way round
            float dy = MathHelper.wrapDegrees(targetYaw - aimYaw);
            aimYaw = MathHelper.wrapDegrees(aimYaw + dy * k);
            aimPitch = MathHelper.clamp(aimPitch + (targetPitch - aimPitch) * k, -90f, 90f);
        }
        allowTrailing = wantTrail;
        if (!wantTrail) {
            trailing = false;
        }
    }

    /** Eases the tick-interpolated eye position passed to {@code Camera.setPos}, or returns it unchanged. */
    public static double[] position(double x, double y, double z) {
        if (!allowTrailing || !Double.isFinite(x) || !Double.isFinite(y) || !Double.isFinite(z)) {
            trailing = false;
            POS[0] = x;
            POS[1] = y;
            POS[2] = z;
            return POS;
        }
        if (!trailing || !Double.isFinite(trailX) || !Double.isFinite(trailY) || !Double.isFinite(trailZ)) {
            trailX = x;
            trailY = y;
            trailZ = z;
            trailing = true;
            POS[0] = x;
            POS[1] = y;
            POS[2] = z;
            return POS;
        }
        double dx = x - trailX;
        double dy = y - trailY;
        double dz = z - trailZ;
        if (dx * dx + dy * dy + dz * dz > SNAP_DIST_SQ) {
            trailX = x;
            trailY = y;
            trailZ = z;
            POS[0] = x;
            POS[1] = y;
            POS[2] = z;
            return POS;
        }
        float k = 1f - (float) Math.exp(-dt * trailEase);
        trailX += dx * k;
        trailY += dy * k;
        trailZ += dz * k;
        double ox = x - trailX;
        double oy = y - trailY;
        double oz = z - trailZ;
        double offSq = ox * ox + oy * oy + oz * oz;
        if (offSq > MAX_TRAIL * MAX_TRAIL) {
            double s = MAX_TRAIL / Math.sqrt(offSq);
            trailX = x - ox * s;
            trailY = y - oy * s;
            trailZ = z - oz * s;
        }
        POS[0] = trailX;
        POS[1] = trailY;
        POS[2] = trailZ;
        return POS;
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
