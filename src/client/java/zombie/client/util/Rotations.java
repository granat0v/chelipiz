package zombie.client.util;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.MathHelper;

/**
 * Packet rotations: the server sees a human-looking turn while the camera stays yours.
 *
 * <p>Two layers work together. The gradual layer swaps the look in while {@code sendMovementPackets}
 * builds its packets and restores the camera right after — every movement packet carries a
 * consistent, momentum-driven, GCD-quantized look that turns like a real hand. The action layer
 * ({@link #sendLookNow}) sends the aim as a movement packet immediately before a hit or a block
 * click, so the server has the exact rotation at click time — the vanilla order (rotation, then
 * action) that Grim validates against, the way ThunderHack and LiquidBounce do it. No more
 * waiting for the next tick's packet, no more hits that "work every other time".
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
    private static float requestMaxStep = 65f;
    private static boolean requestGcd = true;
    private static float requestCone = 55f;

    private Rotations() {
    }

    /** Yaw and pitch (degrees) from the player's eyes toward a world point. */
    public static float[] anglesTo(double x, double y, double z) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return new float[]{0f, 0f};
        }
        double dx = x - player.getX();
        double dy = y - player.getEyePos().y;
        double dz = z - player.getZ();
        double flat = Math.sqrt(dx * dx + dz * dz);
        float yaw = (float) Math.toDegrees(Math.atan2(dz, dx)) - 90f;
        float pitch = MathHelper.clamp((float) -Math.toDegrees(Math.atan2(dy, flat)), -90f, 90f);
        return new float[]{yaw, pitch};
    }

    /** Ask for the server-side look toward a world point with default (Grim-style) limits. */
    public static void aimAt(double x, double y, double z) {
        aimAt(x, y, z, 65f, true, 55f);
    }

    /**
     * Ask for the gradual server-side turn toward a world point; stays fresh for ~400 ms. The
     * limits are the module's own anticheat choice: max turn per tick, GCD quantization and the
     * MoveFix cone.
     */
    public static void aimAt(double x, double y, double z, float maxTurnPerTick, boolean gcdSnap, float moveFixConeDeg) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        float[] ang = anglesTo(x, y, z);
        wantYaw = ang[0];
        wantPitch = ang[1];
        requestMaxStep = Math.max(5f, maxTurnPerTick);
        requestGcd = gcdSnap;
        requestCone = MathHelper.clamp(moveFixConeDeg, 5f, 180f);
        aiming = true;
        aimUntil = System.currentTimeMillis() + 400L;
    }

    /**
     * Sends the given look as a movement packet right now and makes it the server-side look.
     * Call this immediately before an attack or a block click: the server then has the exact
     * rotation when the click arrives — the vanilla order Grim validates. The camera never moves.
     */
    public static void sendLookNow(ClientPlayerEntity player, float yaw, float pitch) {
        float realYaw = player.getYaw();
        float realPitch = player.getPitch();
        sentYaw = MathHelper.wrapDegrees(yaw);
        sentPitch = MathHelper.clamp(pitch, -90f, 90f);
        haveSent = true;
        aiming = true;
        aimUntil = System.currentTimeMillis() + 400L;
        wantYaw = sentYaw;
        wantPitch = sentPitch;
        player.setYaw(sentYaw);
        player.setPitch(sentPitch);
        player.networkHandler.sendPacket(new PlayerMoveC2SPacket.LookAndOnGround(
                sentYaw, sentPitch, player.isOnGround(), player.horizontalCollision));
        player.setYaw(realYaw);
        player.setPitch(realPitch);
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
     * How far the look the server has is from pointing at a world point, in degrees. Stable against
     * aim noise — used to decide whether an attack can land right now.
     */
    public static double sentLookError(double x, double y, double z) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null || !haveSent) {
            return 180.0;
        }
        float[] ang = anglesTo(x, y, z);
        double yawErr = Math.abs(MathHelper.wrapDegrees(ang[0] - sentYaw));
        double pitchErr = Math.abs(ang[1] - sentPitch);
        return Math.max(yawErr, pitchErr);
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

        // Real hands accelerate quickly and decelerate near the target: blend this tick's step
        // with the previous one, biased toward the new step so turns are never sluggish.
        if (live) {
            float momentum = 0.55f + ThreadLocalRandom.current().nextFloat() * 0.4f;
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
            // never stall just short of the goal: a zero step while a real error remains gets
            // nudged by one quantum in the right direction
            if (Math.abs(yawStep) < 1.0e-4f && Math.abs(MathHelper.wrapDegrees(goalYaw - sentYaw)) > 0.05f) {
                yawStep = Math.signum(MathHelper.wrapDegrees(goalYaw - sentYaw)) * gcd;
            }
            if (Math.abs(pitchStep) < 1.0e-4f && Math.abs(goalPitch - sentPitch) > 0.05f) {
                pitchStep = Math.signum(goalPitch - sentPitch) * gcd;
            }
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
