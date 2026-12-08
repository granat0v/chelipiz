package aquamarine.aquamarine2.client.replay;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

/** Where the replay camera is this frame (applied at the end of {@code Camera.update}). */
public final class ReplayCamera {
    private static double[] last;
    private static double smoothX;
    private static double smoothY;
    private static double smoothZ;
    private static boolean smoothInit;

    private ReplayCamera() {
    }

    /** {x, y, z, yaw, pitch} of the last applied camera, or null. */
    public static double[] lastPos() {
        return last;
    }

    /** {x, y, z, yaw, pitch} for this frame, or null when no replay is open. */
    public static double[] compute() {
        ReplayScreen screen = ReplayScreen.current();
        if (screen == null) {
            smoothInit = false;
            return null;
        }
        ReplayClip clip = screen.clip;
        float f = screen.frame();
        int i = (int) Math.floor(f);
        float a = f - i;
        ReplayClip.Frame A = clip.frame(i);
        ReplayClip.Frame B = clip.frame(i + 1);
        double[] out;
        switch (screen.cameraMode) {
            case 2 -> {
                float yaw = A.yaw() + MathHelper.wrapDegrees(B.yaw() - A.yaw()) * a;
                float pitch = MathHelper.lerp(a, A.pitch(), B.pitch());
                out = new double[]{MathHelper.lerp(a, A.camX(), B.camX()), MathHelper.lerp(a, A.camY(), B.camY()),
                        MathHelper.lerp(a, A.camZ(), B.camZ()), yaw, pitch};
            }
            case 1 -> out = new double[]{screen.freeX, screen.freeY, screen.freeZ, screen.freeYaw, screen.freePitch};
            default -> {
                // orbit around ourselves, a little above the head; smoothed so the 20 Hz frames do not jitter
                double fx = MathHelper.lerp(a, A.selfX(), B.selfX());
                double fy = MathHelper.lerp(a, A.selfY(), B.selfY()) + 1.2;
                double fz = MathHelper.lerp(a, A.selfZ(), B.selfZ());
                if (!smoothInit) {
                    smoothX = fx;
                    smoothY = fy;
                    smoothZ = fz;
                    smoothInit = true;
                } else {
                    smoothX += (fx - smoothX) * 0.25;
                    smoothY += (fy - smoothY) * 0.25;
                    smoothZ += (fz - smoothZ) * 0.25;
                }
                double yaw = Math.toRadians(screen.orbitYaw);
                double pitch = Math.toRadians(screen.orbitPitch);
                double dx = Math.sin(yaw) * Math.cos(pitch);
                double dy = Math.sin(pitch);
                double dz = -Math.cos(yaw) * Math.cos(pitch);
                double dist = clipDistance(smoothX, smoothY, smoothZ, dx, dy, dz, screen.orbitDistance);
                double cx = smoothX + dx * dist;
                double cy = smoothY + dy * dist;
                double cz = smoothZ + dz * dist;
                // look at the focus
                double lx = smoothX - cx;
                double ly = smoothY - cy;
                double lz = smoothZ - cz;
                float lookYaw = (float) Math.toDegrees(Math.atan2(-lx, lz));
                float lookPitch = (float) Math.toDegrees(-Math.atan2(ly, Math.sqrt(lx * lx + lz * lz)));
                out = new double[]{cx, cy, cz, lookYaw, lookPitch};
            }
        }
        last = out;
        return out;
    }

    /** Pulls the orbit camera in front of walls between it and the focus. */
    private static double clipDistance(double x, double y, double z, double dx, double dy, double dz, double max) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) {
            return max;
        }
        Vec3d from = new Vec3d(x, y, z);
        Vec3d to = new Vec3d(x + dx * max, y + dy * max, z + dz * max);
        BlockHitResult hit = mc.world.raycast(new RaycastContext(from, to, RaycastContext.ShapeType.VISUAL,
                RaycastContext.FluidHandling.NONE, mc.player));
        if (hit.getType() == HitResult.Type.MISS) {
            return max;
        }
        return Math.max(0.6, hit.getPos().distanceTo(from) - 0.3);
    }
}
