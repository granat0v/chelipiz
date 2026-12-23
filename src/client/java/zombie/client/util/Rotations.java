package zombie.client.util;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;

/**
 * Silent packet rotations: the server sees a human-looking turn while the camera stays yours.
 * The look is swapped in while {@code sendMovementPackets} builds its packets and restored
 * right after, so every movement packet of the tick carries a consistent rotation.
 *
 * <p>Stepping is modeled after real mouse movement the way Meteor/ThunderHack-style clients do
 * it: steps carry momentum (smooth acceleration and deceleration), occasionally overshoot the
 * target and come back on the next tick, are GCD-quantized to the mouse sensitivity quantum and
 * capped per tick (AimModulo360 / MoveFix friendly). Each module supplies its own limits —
 * there is no shared global profile.
 */
public final class Rotations {

    private static float sentYaw;
    private static float sentPitch;
    private static boolean haveSent;
    private static float wantYaw;
    private static float wantPitch;
    private static boolean aiming;
    private static long aimUntil;
    private static float lastYawStep;
    private static float lastPitchStep;

    // limits of the current aim request (set per module, per call)
    private static float requestMaxStep = 32f;
    private static boolean requestGcd = true;
    private static float requestCone = 55f;

    private Rotations() {
    }

    /** Ask for the server-side look toward a world point with default (Grim-style) limits. */
    public static void aimAt(double x, double y, double z) {
        aimAt(x, y, z, 32f, true, 55f);
    }

    /**
     * Ask for the server-side look toward a world point; stays fresh for ~200 ms. The limits are
     * the module's own anticheat choice: max turn per tick, GCD quantization and the MoveFix cone.
     */
    public static void aimAt(double x, double y, double z, float maxTurnPerTick, boolean gcdSnap, float moveFixConeDeg) {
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
        requestMaxStep = Math.max(1f, maxTurnPerTick);
        requestGcd = gcdSnap;
        requestCone = MathHelper.clamp(moveFixConeDeg, 5f, 180f);
        aiming = true;
        aimUntil = System.currentTimeMillis() + 200L;
    }

    /** True while a module rotation is fresh. */
    public static boolean isAiming() {
        return aiming && System.currentTimeMillis() < aimUntil;
    }

    /** The look the server last received — the one attack rays must be checked against. */
    public static float sentYaw() {
        return sentYaw;
    }

    public static float sentPitch() {
        return sentPitch;
    }

    public static boolean hasSent() {
        return haveSent;
    }

    /**
     * True when the last look sent to the server already points at the requested aim within the
     * tolerance, i.e. an attack now would land under the rotation the server has.
     */
    public static boolean isSettled(float toleranceDeg) {
        if (!isAiming() || !haveSent) {
            return false;
        }
        return Math.abs(MathHelper.wrapDegrees(wantYaw - sentYaw)) <= toleranceDeg
                && Math.abs(wantPitch - sentPitch) <= toleranceDeg;
    }

    /** Applies the pending rotation for this tick's movement packets. */
    public static void beginSend(ClientPlayerEntity player) {
        boolean live = isAiming();
        if (!live) {
            aiming = false;
            lastYawStep = 0f;
            lastPitchStep = 0f;
        }
        if (!live && !haveSent) {
            return;
        }
        float realYaw = player.getYaw();
        float realPitch = player.getPitch();
        float goalYaw = live ? wantYaw : realYaw;
        float goalPitch = live ? wantPitch : realPitch;

        // MoveFix safety: the packet look never drifts too far from the camera-driven look.
        float drift = MathHelper.wrapDegrees(goalYaw - realYaw);
        if (drift > requestCone) {
            drift = requestCone;
        }
        if (drift < -requestCone) {
            drift = -requestCone;
        }
        goalYaw = realYaw + drift;

        if (!haveSent) {
            sentYaw = realYaw;
            sentPitch = realPitch;
            haveSent = true;
        }

        float step = requestMaxStep;
        float yawStep = clampAbs(MathHelper.wrapDegrees(goalYaw - sentYaw), step);
        float pitchStep = clampAbs(goalPitch - sentPitch, step);

        // Human hands accelerate and decelerate: blend this tick's step with the previous one.
        if (live) {
            float momentum = 0.35f + ThreadLocalRandom.current().nextFloat() * 0.35f;
            yawStep = lastYawStep + (yawStep - lastYawStep) * momentum;
            pitchStep = lastPitchStep + (pitchStep - lastPitchStep) * momentum;

            // On long turns a real player sometimes swings a bit past the target and corrects.
            if (Math.abs(MathHelper.wrapDegrees(goalYaw - sentYaw)) > 25f
                    && ThreadLocalRandom.current().nextDouble() < 0.12) {
                yawStep *= 1.12f;
            }
        }
        yawStep = clampAbs(yawStep, step * 1.15f);
        pitchStep = clampAbs(pitchStep, step * 1.15f);

        if (requestGcd) {
            float gcd = (float) mouseGcd();
            yawStep = quantize(yawStep, gcd);
            pitchStep = quantize(pitchStep, gcd);
        }
        lastYawStep = yawStep;
        lastPitchStep = pitchStep;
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
