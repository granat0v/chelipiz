package zombie.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.util.math.MathHelper;

/**
 * Silent packet rotations, rebuilt for the new combat stack: the server-side look turns tick
 * by tick toward a goal while the camera stays exactly where the player left it.
 *
 * <p>The look never leaves as its own packet. {@code beginSend}/{@code endSend} (driven by a
 * mixin around {@code ClientPlayerEntity.sendMovementPackets}) swap the silent look in while
 * vanilla builds this tick's movement packet and restore the camera right after — one movement
 * packet per tick, in vanilla order, actions at the head of the tick validated by the server
 * against the look of the movement packet that follows them.
 *
 * <p>Every step is a pure function of the current state (sent look, goal, previous step, the
 * request's limits), so {@link #lookThisTick()} predicts this tick's packet look exactly:
 * what the ray gate validates is bit-for-bit what gets sent. Steps are momentum-blended and,
 * when the request asks, quantized to whole mouse counts at the current sensitivity — the
 * increments a real hand at this sensitivity can produce (GCD).
 *
 * <p>Sprint guard: sprinting locks the input to "forward", so sprinting while the packet look
 * points away from the camera is a combination no real player can produce — the moment the
 * divergence passes the request's cone, sprint is released (client and server together) and
 * the walk that follows is explainable by strafing under any look. A movement correction that
 * already remapped the input onto the packet look can suppress the guard for its tick via
 * {@link #setGuardSuppressed(boolean)}.
 */
public final class Rotations {

    /** Last look handed to the server (sentYaw/sentPitch), plus whether any was ever sent. */
    private static float sentYaw;
    private static float sentPitch;
    private static boolean haveSent;

    /** Current goal and whether a module owns the look right now. */
    private static float wantYaw;
    private static float wantPitch;
    private static boolean aiming;
    private static long aimUntilMs;

    /** Previous tick's applied step — momentum carries it into the next one. */
    private static float lastYawStep;
    private static float lastPitchStep;

    /** Per-request limits, set by the owning module from its bypass profile on every call. */
    private static float reqMaxStepDeg = 55f;
    private static float reqMomentum = 0.65f;
    private static boolean reqGcdSnap = true;
    private static float reqGuardDeg = 55f;

    /** Set for one tick by a movement correction that already made the input legal. */
    private static boolean guardSuppressed;

    /** Shared combat tick, advanced by TickOrder at every client tick start. */
    private static int tickIndex;
    /** Tick in which a module already sent its combat action (attack / place / break). */
    private static int lastActionTick = -1;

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

    /** Ask for the gradual server-side turn toward a world point (the limits come from the profile). */
    public static void aimAt(double x, double y, double z, float maxStepDeg, boolean gcdSnap,
                             float sprintGuardDeg, float momentum, float jitterDeg) {
        float[] ang = anglesTo(x, y, z);
        aimAngles(ang[0], ang[1], maxStepDeg, gcdSnap, sprintGuardDeg, momentum, jitterDeg);
    }

    /** Ask for the gradual server-side turn toward an absolute look. Fresh for ~400 ms. */
    public static void aimAngles(float yaw, float pitch, float maxStepDeg, boolean gcdSnap,
                                 float sprintGuardDeg, float momentum, float jitterDeg) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        if (!haveSent) {
            sentYaw = player.getYaw();
            sentPitch = player.getPitch();
            haveSent = true;
        }
        double jitter = jitterDeg <= 0f ? 0.0 : (Math.random() * 2.0 - 1.0) * jitterDeg;
        wantYaw = MathHelper.wrapDegrees(yaw + (float) jitter);
        wantPitch = MathHelper.clamp(pitch + (float) jitter * 0.6f, -90f, 90f);
        reqMaxStepDeg = Math.max(1f, maxStepDeg);
        reqGcdSnap = gcdSnap;
        reqGuardDeg = sprintGuardDeg;
        reqMomentum = MathHelper.clamp(momentum, 0f, 1f);
        aiming = true;
        aimUntilMs = System.currentTimeMillis() + 400L;
    }

    /**
     * Puts the look this tick's movement packet will carry exactly here (stepped and quantized
     * the way a fast hand flick would), for a hit that leaves this tick. No extra packet: the
     * following movement packet carries the flick, and {@link #lookThisTick()} already agrees
     * with it because the goal is now the flicked look itself.
     */
    public static void setFlickLook(float yaw, float pitch, float capDeg, boolean gcdSnap) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        if (!haveSent) {
            sentYaw = player.getYaw();
            sentPitch = player.getPitch();
            haveSent = true;
        }
        float gcd = gcdSnap ? (float) mouseGcd() : 0f;
        float dy = MathHelper.wrapDegrees(yaw - sentYaw);
        float dp = MathHelper.clamp(pitch, -90f, 90f) - sentPitch;
        float yawStep = clampAbs(dy, Math.max(1f, capDeg));
        float pitchStep = clampAbs(dp, Math.max(1f, capDeg * 0.6f));
        if (gcdSnap) {
            yawStep = quantize(yawStep, gcd);
            pitchStep = quantize(pitchStep, gcd);
            if (Math.abs(yawStep) < 1.0e-4f && Math.abs(dy) > 0.05f) {
                yawStep = Math.signum(dy) * gcd;
            }
            if (Math.abs(pitchStep) < 1.0e-4f && Math.abs(dp) > 0.05f) {
                pitchStep = Math.signum(dp) * gcd;
            }
        }
        sentYaw = MathHelper.wrapDegrees(sentYaw + yawStep);
        sentPitch = MathHelper.clamp(sentPitch + pitchStep, -90f, 90f);
        wantYaw = sentYaw;
        wantPitch = sentPitch;
        reqGcdSnap = gcdSnap;
        aiming = true;
        aimUntilMs = System.currentTimeMillis() + 400L;
        lastYawStep = 0f;
        lastPitchStep = 0f;
    }

    /** The look to hand to this tick's movement packet: one deterministic step from the sent look. */
    private static float[] computeStep(ClientPlayerEntity player, boolean live) {
        float goalYaw = live ? wantYaw : player.getYaw();
        float goalPitch = live ? wantPitch : player.getPitch();
        float yawError = MathHelper.wrapDegrees(goalYaw - sentYaw);
        float pitchError = goalPitch - sentPitch;

        float yawStep = clampAbs(yawError, reqMaxStepDeg);
        float pitchStep = clampAbs(pitchError, reqMaxStepDeg);
        if (live && reqMomentum > 0f) {
            yawStep = lastYawStep + (yawStep - lastYawStep) * reqMomentum;
            pitchStep = lastPitchStep + (pitchStep - lastPitchStep) * reqMomentum;
            yawStep = clampAbs(yawStep, reqMaxStepDeg * 1.2f);
            pitchStep = clampAbs(pitchStep, reqMaxStepDeg * 1.2f);
        }

        if (reqGcdSnap) {
            float gcd = (float) mouseGcd();
            yawStep = quantize(yawStep, gcd);
            pitchStep = quantize(pitchStep, gcd);
            // never stall just short of the goal: one quantum in the right direction, like a real mouse
            if (Math.abs(yawStep) < 1.0e-4f && Math.abs(yawError) > 0.05f) {
                yawStep = Math.signum(yawError) * gcd;
            }
            if (Math.abs(pitchStep) < 1.0e-4f && Math.abs(pitchError) > 0.05f) {
                pitchStep = Math.signum(pitchError) * gcd;
            }
        }
        return new float[]{yawStep, pitchStep};
    }

    /** Applies the pending rotation while vanilla builds this tick's movement packets. */
    public static void beginSend(ClientPlayerEntity player) {
        if (player == null) {
            return;
        }
        boolean live = isAiming();
        if (!live && !haveSent) {
            return;
        }
        if (!haveSent) {
            sentYaw = player.getYaw();
            sentPitch = player.getPitch();
            haveSent = true;
        }
        float[] step = computeStep(player, live);
        lastYawStep = step[0];
        lastPitchStep = step[1];
        sentYaw = MathHelper.wrapDegrees(sentYaw + step[0]);
        sentPitch = MathHelper.clamp(sentPitch + step[1], -90f, 90f);

        // Sprint guard (see class doc): release sprint in the same breath as the diverging look.
        if (live && !guardSuppressed && reqGuardDeg > 0f && reqGuardDeg <= 180f && player.isSprinting()) {
            float divergence = Math.abs(MathHelper.wrapDegrees(sentYaw - player.getYaw()));
            if (divergence > reqGuardDeg && player.networkHandler != null) {
                player.setSprinting(false);
                player.networkHandler.sendPacket(new ClientCommandC2SPacket(player,
                        ClientCommandC2SPacket.Mode.STOP_SPRINTING));
            }
        }
        player.setYaw(sentYaw);
        player.setPitch(sentPitch);
    }

    /** Restores the camera rotation after the packets were built. */
    public static void endSend(ClientPlayerEntity player, float realYaw, float realPitch) {
        if (player != null) {
            player.setYaw(realYaw);
            player.setPitch(realPitch);
        }
    }

    /**
     * The look THIS tick's movement packet will actually carry — the exact step beginSend will
     * apply. Actions must be validated against this look, not the goal and not the camera.
     */
    public static float[] lookThisTick() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return new float[]{0f, 0f};
        }
        if (!haveSent) {
            return new float[]{player.getYaw(), player.getPitch()};
        }
        float[] step = computeStep(player, isAiming());
        return new float[]{
                MathHelper.wrapDegrees(sentYaw + step[0]),
                MathHelper.clamp(sentPitch + step[1], -90f, 90f)};
    }

    /** True while a module's silent look is fresh (aimed within the last ~400 ms). */
    public static boolean isAiming() {
        return aiming && System.currentTimeMillis() < aimUntilMs;
    }

    /** True while a silent look is active — the packets are steering, not the camera. */
    public static boolean silentActive() {
        return isAiming();
    }

    /** The look the server last received — the one attack rays are checked against. */
    public static float sentYaw() {
        return sentYaw;
    }

    public static float sentPitch() {
        return sentPitch;
    }

    public static boolean hasSent() {
        return haveSent;
    }

    /** True when the sent look has converged on the goal within tolerance. */
    public static boolean isSettled(float toleranceDeg) {
        if (!isAiming() || !haveSent) {
            return false;
        }
        return Math.abs(MathHelper.wrapDegrees(wantYaw - sentYaw)) <= toleranceDeg
                && Math.abs(wantPitch - sentPitch) <= toleranceDeg;
    }

    /**
     * The look the packets are carrying right now, or null when nothing steers them (the caller
     * draws the third-person model with it, so in F5 you see yourself aiming while first person
     * stays yours).
     */
    public static float[] silentLook() {
        if (!haveSent) {
            return null;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return null;
        }
        if (!isAiming()
                && Math.abs(MathHelper.wrapDegrees(sentYaw - client.player.getYaw())) < 0.5f
                && Math.abs(sentPitch - client.player.getPitch()) < 0.5f) {
            return null;
        }
        return new float[]{sentYaw, sentPitch};
    }

    /** Stops steering the packet look; it eases back to the camera over the following ticks. */
    public static void dropAim() {
        aiming = false;
        aimUntilMs = 0L;
        guardSuppressed = false;
    }

    /** One-tick sprint-guard suppression, set by a movement correction that already fixed the input. */
    public static void setGuardSuppressed(boolean suppressed) {
        guardSuppressed = suppressed;
    }

    /** Advances the shared combat tick (TickOrder, at the head of the client tick). */
    public static void beginTick() {
        tickIndex++;
    }

    /** The shared combat tick index. */
    public static int tickIndex() {
        return tickIndex;
    }

    /**
     * Claims this tick's single combat-action window: attack, crystal place and crystal break
     * are all judged against the look of the movement packet that follows them, so two modules
     * firing in one tick would fight over that look. First module in tick order wins the tick.
     */
    public static boolean markAction() {
        if (lastActionTick == tickIndex) {
            return false;
        }
        lastActionTick = tickIndex;
        return true;
    }

    /** True when another combat module already used this tick's action window. */
    public static boolean actedThisTick() {
        return lastActionTick == tickIndex;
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
