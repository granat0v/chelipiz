package zombie.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import zombie.client.module.impl.ServerProfile;

/**
 * Silent packet rotations: the server sees a human-looking turn while the camera stays yours.
 * The look is swapped in while {@code sendMovementPackets} builds its packets and restored
 * right after, so every movement packet of the tick carries a consistent rotation.
 * Steps are GCD-quantized and speed-capped (AimModulo360 / mouse-quantum friendly).
 */
public final class Rotations {

    private static float sentYaw;
    private static float sentPitch;
    private static boolean haveSent;
    private static float wantYaw;
    private static float wantPitch;
    private static boolean aiming;
    private static long aimUntil;

    private Rotations() {
    }

    /** Ask for the server-side look toward a world point; stays fresh for ~180 ms. */
    public static void aimAt(double x, double y, double z) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        double dx = x - player.getX();
        double dy = y - player.getEyePos().y;
        double dz = z - player.getZ();
        double flat = Math.sqrt(dx * dx + dz * dz);
        wantYaw = (float) Math.toDegrees(Math.atan2(dz, dx)) - 90f;
        wantPitch = MathHelper.clamp((float) -Math.toDegrees(Math.atan2(dy, flat)), -90f, 90f);
        aiming = true;
        aimUntil = System.currentTimeMillis() + 180L;
    }

    /** True while a module rotation is fresh. */
    public static boolean isAiming() {
        return aiming && System.currentTimeMillis() < aimUntil;
    }

    /** Applies the pending rotation for this tick's movement packets. */
    public static void beginSend(ClientPlayerEntity player) {
        boolean live = isAiming();
        if (!live) {
            aiming = false;
        }
        if (!live && !haveSent) {
            return;
        }
        float realYaw = player.getYaw();
        float realPitch = player.getPitch();
        float goalYaw = live ? wantYaw : realYaw;
        float goalPitch = live ? wantPitch : realPitch;

        // MoveFix safety: the packet look never drifts too far from the camera-driven look.
        float cone = ServerProfile.moveFixConeDeg();
        float drift = MathHelper.wrapDegrees(goalYaw - realYaw);
        if (drift > cone) {
            drift = cone;
        }
        if (drift < -cone) {
            drift = -cone;
        }
        goalYaw = realYaw + drift;

        if (!haveSent) {
            sentYaw = realYaw;
            sentPitch = realPitch;
            haveSent = true;
        }

        float step = ServerProfile.turnPerTick();
        float yawStep = clampAbs(MathHelper.wrapDegrees(goalYaw - sentYaw), step);
        float pitchStep = clampAbs(goalPitch - sentPitch, step);
        if (ServerProfile.gcdRotations()) {
            float gcd = (float) mouseGcd();
            yawStep = quantize(yawStep, gcd);
            pitchStep = quantize(pitchStep, gcd);
        }
        sentYaw = MathHelper.wrapDegrees(sentYaw + yawStep);
        sentPitch = MathHelper.clamp(sentPitch + pitchStep, -90f, 90f);

        player.setYaw(sentYaw);
        player.setPitch(sentPitch);
    }

    /** Restores the camera rotation after the packets were built. */
    public static void endSend(ClientPlayerEntity player, float realYaw, float realPitch) {
        player.setYaw(realYaw);
        player.setPitch(realPitch);
    }

    /** The smallest angle step a mouse at the current sensitivity can produce, in degrees. */
    public static double mouseGcd() {
        double sensitivity = MinecraftClient.getInstance().options.getMouseSensitivity().getValue();
        double f = sensitivity * 0.6 + 0.2;
        return f * f * f * 1.2;
    }

    public static float quantize(float delta, float gcd) {
        if (gcd <= 1.0e-4f) {
            return delta;
        }
        return Math.round(delta / gcd) * gcd;
    }

    private static float clampAbs(float value, float max) {
        return MathHelper.clamp(value, -max, max);
    }
}
