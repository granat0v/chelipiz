package zombie.client.util;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;

/**
 * Packet rotations: real, silent, tick-by-tick — the server sees a human-looking turn while the
 * camera stays yours. Hit a target with your back to it: the packet look may point ANYWHERE, all
 * the way round to 180° from the camera, because a walking player's movement is explainable by
 * strafing input under ANY look — the only state where the look and the movement direction are
 * locked together is sprint, and that is guarded (see below), not clamped.
 *
 * <p>The look never leaves as its own packet — it only ever rides the movement packet of the
 * current tick, swapped in while {@code sendMovementPackets} builds its packets and restored
 * right after. Vanilla sends at most one movement packet per tick, and so do we: an extra look
 * packet is a Timer/BadPackets violation by itself. Actions run at the HEAD of the tick (the
 * vanilla order: click, then the movement packet carrying the look), which is exactly what Grim
 * validates — it judges every click against the FOLLOWING movement packet, and flags anything
 * that leaves after it. The attack ray gate ({@link #lookThisTick}) predicts that packet's look
 * with the very formula {@link #beginSend} uses, so a validated hit and the sent look can never
 * disagree. Turn steps are momentum-driven and GCD-quantized — the increments a real mouse at
 * this sensitivity can physically produce.
 *
 * <p>The sprint guard is what makes a 180° silent look legal under Grim's movement simulation:
 * sprinting locks the input to forward, so sprinting while the look points elsewhere is an
 * impossible combination — the moment the packet look diverges from the movement direction past
 * the guard angle, sprint is released (client and server together) and the movement becomes a
 * plain walk, which ANY look can legally produce.
 */
public final class Rotations {

    private static float sentYaw;
    private static float sentPitch;
    private static boolean haveSent;
    /** One humanized step per tick: the predicted look and the sent look are the same numbers. */
    private static int stepTickStamp = -1;
    private static float[] cachedStep = null;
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
     * limits are the module's own anticheat choice: max turn per tick and GCD quantization. The
     * third number is the sprint-guard angle: the packet look is NEVER clamped to the camera —
     * it may point anywhere, 180° included — but when it diverges from the movement direction
     * past this angle, sprint is released so the movement stays explainable by strafing alone
     * (0 or more than 180 disables the guard entirely — «Выкл» freedom).
     */
    public static void aimAt(double x, double y, double z, float maxTurnPerTick, boolean gcdSnap, float sprintGuardDeg) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        float[] ang = anglesTo(x, y, z);
        wantYaw = ang[0];
        wantPitch = ang[1];
        requestMaxStep = Math.max(5f, maxTurnPerTick);
        requestGcd = gcdSnap;
        requestCone = MathHelper.clamp(sprintGuardDeg, 0f, 200f);
        aiming = true;
        aimUntil = System.currentTimeMillis() + 400L;
        cachedStep = null; // the goal moved — the prediction is recomputed on next demand
    }

    /**
     * Sets the silent look outright — the packet look becomes exactly this, this tick, no cone,
     * no guard, no quantization beyond what the caller already applied. Used by the elytra
     * course control, where the physical flight and the movement packets must carry the very
     * same look or Grim's elytra simulation sees a lie.
     */
    public static void setSilentLook(float yaw, float pitch) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        sentYaw = MathHelper.wrapDegrees(yaw);
        sentPitch = MathHelper.clamp(pitch, -90f, 90f);
        haveSent = true;
        wantYaw = sentYaw;
        wantPitch = sentPitch;
        aiming = true;
        aimUntil = System.currentTimeMillis() + 400L;
        lastYawStep = 0f;
        lastPitchStep = 0f;
        cachedStep = null;
    }

    /**
     * Sends the given look as a movement packet right now — an EXTRA movement packet in the same
     * tick. Vanilla never does that: Grim's Timer/BadPackets checks flag it by itself, whatever
     * the geometry. Kept only for compatibility — combat modules use {@link #setFlickLook} and the
     * head-of-tick order instead.
     */
    @Deprecated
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
        if (!haveSent) {
            sentYaw = player.getYaw();
            sentPitch = player.getPitch();
            haveSent = true;
        }
        float[] step = stepForThisTick(player);
        lastYawStep = step[0];
        lastPitchStep = step[1];
        sentYaw = MathHelper.wrapDegrees(sentYaw + step[0]);
        sentPitch = MathHelper.clamp(sentPitch + step[1], -90f, 90f);

        // Sprint guard: sprinting locks the input to forward, so sprinting while the packet look
        // points away from the movement direction is an impossible state Grim's simulation
        // flags. The moment the silent look diverges past the guard angle, sprint is released —
        // client and server together — and the walk that follows is explainable by strafing
        // under ANY look. This is what makes a 180° silent turn legal instead of flagged.
        if (live && requestCone > 0f && requestCone <= 180f && player.isSprinting()) {
            float divergence = Math.abs(MathHelper.wrapDegrees(sentYaw - player.getYaw()));
            if (divergence > requestCone) {
                player.setSprinting(false);
                player.networkHandler.sendPacket(new net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket(
                        player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.STOP_SPRINTING));
            }
        }
        player.setYaw(sentYaw);
        player.setPitch(sentPitch);
    }

    /**
     * The one true step formula — used by beginSend to build the movement packet's look and by
     * lookThisTick to predict it. The attack ray gate validates against exactly this prediction,
     * so the validated look and the sent look can never disagree. Humanization rolls its dice
     * once per tick (the cached step), never twice.
     */
    private static float[] computeStep(ClientPlayerEntity player, boolean live, boolean humanize) {
        float realYaw = player.getYaw();
        float goalYaw = live ? wantYaw : realYaw;
        float goalPitch = live ? wantPitch : player.getPitch();

        // The packet look is NEVER clamped to the camera — that is the whole point of silent
        // rotations: hit a target with your back to it. A walking player's movement is
        // explainable by strafing input under ANY look, so nothing needs clamping. The one
        // impossible combination is sprinting while looking elsewhere (sprint locks the input
        // to forward), and that is handled by the sprint guard below, not by limiting the look.

        float step = requestMaxStep;
        float yawStep = clampAbs(MathHelper.wrapDegrees(goalYaw - sentYaw), step);
        float pitchStep = clampAbs(goalPitch - sentPitch, step);

        if (humanize && live) {
            // Real hands accelerate quickly and decelerate near the target: blend this tick's
            // step with the previous one, biased toward the new step so turns are never sluggish.
            float momentum = 0.55f + ThreadLocalRandom.current().nextFloat() * 0.4f;
            yawStep = lastYawStep + (yawStep - lastYawStep) * momentum;
            pitchStep = lastPitchStep + (pitchStep - lastPitchStep) * momentum;

            // On long turns a real player sometimes swings a bit past the target and corrects.
            if (Math.abs(MathHelper.wrapDegrees(goalYaw - sentYaw)) > 25f
                    && ThreadLocalRandom.current().nextDouble() < 0.12) {
                yawStep *= 1.12f;
            }
            yawStep = clampAbs(yawStep, step * 1.15f);
            pitchStep = clampAbs(pitchStep, step * 1.15f);
        }

        if (requestGcd) {
            float gcd = (float) mouseGcd();
            yawStep = quantize(yawStep, gcd);
            pitchStep = quantize(pitchStep, gcd);
            // never stall just short of the goal: a zero step while a real error remains gets
            // nudged by one quantum in the right direction — the way a real mouse moves
            if (Math.abs(yawStep) < 1.0e-4f && Math.abs(MathHelper.wrapDegrees(goalYaw - sentYaw)) > 0.05f) {
                yawStep = Math.signum(MathHelper.wrapDegrees(goalYaw - sentYaw)) * gcd;
            }
            if (Math.abs(pitchStep) < 1.0e-4f && Math.abs(goalPitch - sentPitch) > 0.05f) {
                pitchStep = Math.signum(goalPitch - sentPitch) * gcd;
            }
        }
        return new float[]{yawStep, pitchStep};
    }

    /** This tick's humanized step — computed once, predicted and sent identically. */
    private static float[] stepForThisTick(ClientPlayerEntity player) {
        if (cachedStep != null && stepTickStamp == player.age) {
            return cachedStep;
        }
        float[] step = computeStep(player, isAiming(), true);
        cachedStep = step;
        stepTickStamp = player.age;
        return step;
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

    /**
     * Sets the look THIS tick's movement packet will carry — instantly, but as a human flick:
     * GCD-quantized and capped, exactly the motion a fast mouse hand makes. No extra packet is
     * ever sent; the action that follows in the same tick is validated by Grim against this
     * tick's own movement packet — the vanilla order (click, then the movement packet that
     * carries the look), and the only order that is one movement packet per tick.
     */
    public static void setFlickLook(float yaw, float pitch, float capDeg) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        float gcd = (float) mouseGcd();
        if (!haveSent) {
            sentYaw = player.getYaw();
            sentPitch = player.getPitch();
            haveSent = true;
        }
        float targetPitch = MathHelper.clamp(pitch, -90f, 90f);
        float dy = MathHelper.wrapDegrees(yaw - sentYaw);
        float dp = targetPitch - sentPitch;
        float yawCap = Math.max(1f, capDeg);
        float pitchCap = Math.max(1f, capDeg * 0.6f);
        float dyStep = quantize(clampAbs(dy, yawCap), gcd);
        float dpStep = quantize(clampAbs(dp, pitchCap), gcd);
        // never stall just short: a nonzero remaining error gets at least one quantum
        if (Math.abs(dyStep) < 1.0e-4f && Math.abs(dy) > 0.05f) {
            dyStep = Math.signum(dy) * gcd;
        }
        if (Math.abs(dpStep) < 1.0e-4f && Math.abs(dp) > 0.05f) {
            dpStep = Math.signum(dp) * gcd;
        }
        sentYaw = MathHelper.wrapDegrees(sentYaw + dyStep);
        sentPitch = MathHelper.clamp(sentPitch + dpStep, -90f, 90f);
        wantYaw = sentYaw;
        wantPitch = sentPitch;
        aiming = true;
        aimUntil = System.currentTimeMillis() + 400L;
        // exactness: no momentum carry-over this tick — the packet will carry exactly the flick
        // that lookThisTick promises, so the ray gate's prediction and the sent look agree
        lastYawStep = 0f;
        lastPitchStep = 0f;
        cachedStep = null;
        // no cone widening needed — the packet look may point anywhere, 180° included; the
        // sprint guard in beginSend is what keeps the movement legal, not a clamp on the look
    }

    /**
     * The look THIS tick's movement packet will actually carry, after this tick's step and
     * quantization. Actions must be validated against THIS look — it is the one Grim checks the
     * click against — not against the goal and not against the camera.
     */
    public static float[] lookThisTick() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return new float[]{0f, 0f};
        }
        if (!haveSent) {
            return new float[]{player.getYaw(), player.getPitch()};
        }
        float[] step = stepForThisTick(player);
        float yaw = MathHelper.wrapDegrees(sentYaw + step[0]);
        float pitch = MathHelper.clamp(sentPitch + step[1], -90f, 90f);
        return new float[]{yaw, pitch};
    }

    /** True while a silent look is active — the packets are steering, not the camera. */
    public static boolean silentActive() {
        return isAiming();
    }

    /**
     * The look the packets are carrying right now — the silent rotation itself — or null when
     * nothing is steering the packet look. The third-person model of the local player is drawn
     * with exactly this look, so in F5 you see yourself aiming at the target while the
     * first-person camera stays entirely yours.
     */
    public static float[] silentLook() {
        if (!haveSent) {
            return null;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return null;
        }
        if (!isAiming()) {
            // the module let go: the packet look is easing back to the camera — keep drawing it
            // until it arrives, so the third-person body never snaps
            if (Math.abs(MathHelper.wrapDegrees(sentYaw - client.player.getYaw())) < 0.5f
                    && Math.abs(sentPitch - client.player.getPitch()) < 0.5f) {
                return null;
            }
        }
        return new float[]{sentYaw, sentPitch};
    }

    /**
     * Stops steering the packet look — it eases back toward the camera over the next ticks.
     * Called when the module that owned the silent look turns off, so no stale look ever lingers.
     */
    public static void dropAim() {
        aiming = false;
        aimUntil = 0L;
        wantYaw = sentYaw;
        wantPitch = sentPitch;
        cachedStep = null;
    }

    /**
     * Uses an item while the use packet ITSELF carries the given look. Vanilla builds
     * PlayerInteractItemC2SPacket from the player's current rotation — and the server flies
     * throwables (pearls) along exactly the rotation inside that packet. So the look is swapped
     * in around the vanilla call and the camera restored right after: vanilla itself builds the
     * packet (correct sequence, correct slot sync), the pearl flies where it was aimed, and the
     * following movement packet carries the very same look — the consistency Grim validates.
     */
    public static void interactItemWithLook(MinecraftClient client, ClientPlayerEntity player, Hand hand,
                                             float yaw, float pitch) {
        if (client.interactionManager == null) {
            return;
        }
        float realYaw = player.getYaw();
        float realPitch = player.getPitch();
        player.setYaw(yaw);
        player.setPitch(pitch);
        client.interactionManager.interactItem(player, hand);
        player.setYaw(realYaw);
        player.setPitch(realPitch);
    }

    private static float clampAbs(float value, float max) {
        return MathHelper.clamp(value, -max, max);
    }
}
