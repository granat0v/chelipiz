package zombie.client.util;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;

/**
 * Packet rotations: real, silent, tick-by-tick — the server sees a human-looking turn while the
 * camera stays yours.
 *
 * <p><b>Continuous yaw (the AimModulo360 fix).</b> Vanilla yaw is never wrapped: a mouse only ever
 * ADDS to it, so a client that has turned once around reports 179°, 181°, 183°… and a yaw of
 * 720° is perfectly normal after two full spins. Grim's AimModulo360 exists precisely to catch
 * clients that wrap the absolute yaw into [-180, 180] — crossing the seam then jumps the reported
 * yaw by ~360° in one tick (|delta| &gt; 320 after a small delta, yaw inside ±360), which no mouse
 * can do. This class therefore keeps {@code sentYaw} CONTINUOUS forever: only the DELTA to the
 * goal is wrapped (shortest turn), the absolute value accumulates like a real mouse's does. The
 * one place a rebase is legal is a server teleport, where the server itself redefines the yaw —
 * {@link #resyncAfterTeleport} handles that.
 *
 * <p>The look never leaves as its own packet — it only ever rides the movement packet of the
 * current tick, swapped in while {@code sendMovementPackets} builds its packets and restored
 * right after. Vanilla sends at most one movement packet per tick, and so do we: an extra look
 * packet is a Timer/BadPackets/Post violation by itself. Actions run at the HEAD of the tick (the
 * vanilla order: click, then the movement packet carrying the look), which is exactly what Grim
 * validates — it judges every click against the FOLLOWING movement packet. The attack ray gate
 * ({@link #lookThisTick}) predicts that packet's look with the very formula {@link #beginSend}
 * uses, so a validated hit and the sent look can never disagree.
 *
 * <p>The per-tick step is a human hand model, not a constant-speed lerp: a proportional
 * approach (big errors saturate at the per-tick cap, small errors decelerate exponentially into
 * the target), jerk-limited through a velocity carry-over (a hand cannot change its speed
 * instantly), occasionally overshooting on long committed turns, and quantized to whole mouse
 * counts — the DELTA is a multiple of the sensitivity GCD, exactly what a real mouse produces
 * (quantizing the absolute yaw instead is the classic detectable mistake: it only coincides with
 * the truth while the starting yaw is a multiple of the GCD too).
 *
 * <p>The sprint guard is what makes a 180° silent look legal under Grim's movement simulation:
 * sprinting locks the input to forward, so sprinting while the look points elsewhere is an
 * impossible combination — the moment the packet look diverges from the movement direction past
 * the guard angle, sprint is released (client and server together) and the movement becomes a
 * plain walk, which ANY look can legally produce.
 */
public final class Rotations {

    private static float sentYaw;      // CONTINUOUS — never wrapped (see class doc)
    private static float sentPitch;
    private static boolean haveSent;
    /** One humanized step per tick: the predicted look and the sent look are the same numbers. */
    private static int stepTickStamp = -1;
    private static float[] cachedStep = null;
    private static float wantYaw;
    private static float wantPitch;
    private static boolean aiming;
    private static long aimUntil;
    /** Velocity carry-over: the step actually sent last tick, degrees/tick. */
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

    /** The representative of {@code angle} closest to {@code reference} (differing by k·360°). */
    public static float nearestEquivalent(float angle, float reference) {
        return reference + MathHelper.wrapDegrees(angle - reference);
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
        float[] ang = anglesTo(x, y, z);
        aimAtAngles(ang[0], ang[1], maxTurnPerTick, gcdSnap, sprintGuardDeg);
    }

    /** Same as {@link #aimAt} but the goal is given directly as angles (no point reconstruction). */
    public static void aimAtAngles(float yaw, float pitch, float maxTurnPerTick, boolean gcdSnap, float sprintGuardDeg) {
        if (MinecraftClient.getInstance().player == null) {
            return;
        }
        wantYaw = yaw;
        wantPitch = MathHelper.clamp(pitch, -90f, 90f);
        requestMaxStep = Math.max(5f, maxTurnPerTick);
        requestGcd = gcdSnap;
        requestCone = MathHelper.clamp(sprintGuardDeg, 0f, 200f);
        aiming = true;
        aimUntil = System.currentTimeMillis() + 400L;
        cachedStep = null; // the goal moved — the prediction is recomputed on next demand
    }

    /**
     * Sets the silent look outright — the packet look becomes exactly this, this tick, using the
     * representative closest to the look already sent (so crossing ±180° never jumps 360° on the
     * wire). Used by the elytra course control, where the physical flight and the movement
     * packets must carry the very same look or Grim's elytra simulation sees a lie.
     */
    public static void setSilentLook(float yaw, float pitch) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        if (!haveSent) {
            sentYaw = player.getYaw();
            sentPitch = player.getPitch();
            haveSent = true;
        }
        sentYaw = nearestEquivalent(yaw, sentYaw);
        sentPitch = MathHelper.clamp(pitch, -90f, 90f);
        wantYaw = sentYaw;
        wantPitch = sentPitch;
        aiming = true;
        aimUntil = System.currentTimeMillis() + 400L;
        freezeStepThisTick(player);
    }

    /** True while a module rotation is fresh. */
    public static boolean isAiming() {
        return aiming && System.currentTimeMillis() < aimUntil;
    }

    /** The look the server last received (continuous yaw) — the one attack rays are checked against. */
    public static float sentYaw() {
        return sentYaw;
    }

    public static float sentPitch() {
        return sentPitch;
    }

    public static boolean hasSent() {
        return haveSent;
    }

    /** The yaw step actually sent last tick (degrees) — what neural aim models read. */
    public static float lastStepYaw() {
        return lastYawStep;
    }

    public static float lastStepPitch() {
        return lastPitchStep;
    }

    /**
     * True when this tick's predicted packet step is rotation-quiet: both axes practically still.
     * This is the gate Shard/Vulcan-style windows need — the attack tick itself must contain no
     * rotation spike, judged on the PACKET look, not the camera (a silent aura can be turning
     * hard while the camera sits perfectly still, and the server only ever sees the packet).
     */
    public static boolean isRotationQuiet(float toleranceDeg) {
        float[] predicted = lookThisTick();
        float dy = Math.abs(MathHelper.wrapDegrees(predicted[0] - sentYaw));
        float dp = Math.abs(predicted[1] - sentPitch);
        return dy <= toleranceDeg && dp <= toleranceDeg
                && Math.abs(lastYawStep) <= toleranceDeg * 2.0f
                && Math.abs(lastPitchStep) <= toleranceDeg * 2.0f;
    }

    /** Remaining angular error to the current aim goal, degrees (0 when not aiming). */
    public static double angularError() {
        if (!isAiming() || !haveSent) {
            return 0.0;
        }
        double dy = MathHelper.wrapDegrees(wantYaw - sentYaw);
        double dp = wantPitch - sentPitch;
        return Math.sqrt(dy * dy + dp * dp);
    }

    /**
     * How far the look the server has is from pointing at a world point, in degrees. Stable
     * against aim noise — used to decide whether an attack can land right now.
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
        sentYaw += step[0]; // continuous — wrapping here is the AimModulo360 signature
        float newPitch = MathHelper.clamp(sentPitch + step[1], -90f, 90f);
        lastPitchStep = newPitch - sentPitch;
        lastYawStep = step[0];
        sentPitch = newPitch;

        // Sprint guard: sprinting locks the input to forward, so sprinting while the packet look
        // points away from the movement direction is an impossible state Grim's simulation
        // flags. The moment the silent look diverges past the guard angle, sprint is released —
        // client and server together — and the walk that follows is explainable by strafing
        // under ANY look. This is what makes a 180° silent turn legal instead of flagged.
        if (live && requestCone > 0f && requestCone <= 180f && player.isSprinting()) {
            float divergence = Math.abs(MathHelper.wrapDegrees(sentYaw - player.getYaw()));
            if (divergence > requestCone) {
                player.setSprinting(false);
                player.networkHandler.sendPacket(new ClientCommandC2SPacket(
                        player, ClientCommandC2SPacket.Mode.STOP_SPRINTING));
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
        float goalYaw = live ? wantYaw : player.getYaw();
        float goalPitch = live ? wantPitch : player.getPitch();
        float errYaw = MathHelper.wrapDegrees(goalYaw - sentYaw);
        float errPitch = goalPitch - sentPitch;

        float capYaw = requestMaxStep;
        float capPitch = requestMaxStep * 0.8f; // a hand turns slower vertically than horizontally

        // Exponential approach: the wanted step is a fraction of the remaining error (saturating
        // at the cap on long turns), so the turn decelerates smoothly into the target instead of
        // arriving at full speed and stopping dead — the shape real mouse motion has.
        float desiredYaw = clampAbs(errYaw * 0.46f, capYaw);
        float desiredPitch = clampAbs(errPitch * 0.42f, capPitch);

        if (humanize) {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            // On long committed turns a real hand sometimes swings a bit past and corrects.
            if (live && Math.abs(errYaw) > 28f && random.nextDouble() < 0.10) {
                desiredYaw = clampAbs(desiredYaw * (1.08f + random.nextFloat() * 0.10f), capYaw);
            }
            if (live && Math.abs(errPitch) > 16f && random.nextDouble() < 0.06) {
                desiredPitch = clampAbs(desiredPitch * (1.06f + random.nextFloat() * 0.08f), capPitch);
            }
            // Jerk limit: a hand cannot change its speed instantly — blend toward the wanted
            // step from the velocity actually sent last tick. The blend factor wobbles per tick
            // so no two steps in a row are a perfect linear function of the error.
            float alphaYaw = 0.58f + random.nextFloat() * 0.22f;
            float alphaPitch = 0.52f + random.nextFloat() * 0.22f;
            desiredYaw = lastYawStep + (desiredYaw - lastYawStep) * alphaYaw;
            desiredPitch = lastPitchStep + (desiredPitch - lastPitchStep) * alphaPitch;
            desiredYaw = clampAbs(desiredYaw, capYaw * 1.05f);
            desiredPitch = clampAbs(desiredPitch, capPitch * 1.05f);
        }

        if (requestGcd) {
            float gcd = (float) mouseGcd();
            if (gcd > 1.0e-4f) {
                float qYaw = quantize(desiredYaw, gcd);
                float qPitch = quantize(desiredPitch, gcd);
                // Anti-stall: a real error bigger than half a quantum still moves by one whole
                // count — a mouse at rest does not produce sub-count motion, but a hand that
                // wants to turn does not sit still either.
                if (Math.abs(qYaw) < 1.0e-4f && Math.abs(errYaw) > gcd * 0.75f) {
                    qYaw = Math.signum(errYaw) * gcd;
                }
                if (Math.abs(qPitch) < 1.0e-4f && Math.abs(errPitch) > gcd * 0.75f) {
                    qPitch = Math.signum(errPitch) * gcd;
                }
                // Anti-jitter: inside half a quantum of the goal the hand is holding still —
                // emitting a full count would overshoot and oscillate around the target.
                if (Math.abs(errYaw) <= gcd * 0.5f && Math.abs(qYaw) <= gcd) {
                    qYaw = 0f;
                }
                if (Math.abs(errPitch) <= gcd * 0.5f && Math.abs(qPitch) <= gcd) {
                    qPitch = 0f;
                }
                desiredYaw = qYaw;
                desiredPitch = qPitch;
            }
        }
        return new float[]{desiredYaw, desiredPitch};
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

    /** Freezes this tick at a zero further step: flicks/sets are exact, prediction == sent. */
    private static void freezeStepThisTick(ClientPlayerEntity player) {
        lastYawStep = 0f;
        lastPitchStep = 0f;
        cachedStep = new float[]{0f, 0f};
        stepTickStamp = player.age;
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

    /** Quantizes a DELTA to whole mouse counts — deltas, never absolute angles (see class doc). */
    public static float quantize(float delta, float gcd) {
        if (gcd <= 1.0e-4f) {
            return delta;
        }
        return Math.round(delta / gcd) * gcd;
    }

    /**
     * Sets the look THIS tick's movement packet will carry — instantly, but as a human flick:
     * GCD-quantized and capped, exactly the motion a fast mouse hand makes, on the continuous
     * yaw lattice (the representative nearest the current sent yaw). No extra packet is ever
     * sent; the action that follows in the same tick is validated by Grim against this tick's
     * own movement packet — the vanilla order (click, then the movement packet that carries the
     * look), and the only order that is one movement packet per tick.
     */
    public static void setFlickLook(float yaw, float pitch, float capDeg) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        if (!haveSent) {
            sentYaw = player.getYaw();
            sentPitch = player.getPitch();
            haveSent = true;
        }
        float gcd = (float) mouseGcd();
        float targetYaw = nearestEquivalent(yaw, sentYaw);
        float targetPitch = MathHelper.clamp(pitch, -90f, 90f);
        float dy = targetYaw - sentYaw;
        float dp = targetPitch - sentPitch;
        float yawCap = Math.max(1f, capDeg);
        float pitchCap = Math.max(1f, capDeg * 0.6f);
        float dyStep = quantize(clampAbs(dy, yawCap), gcd);
        float dpStep = quantize(clampAbs(dp, pitchCap), gcd);
        // never stall just short: a real remaining error gets at least one quantum
        if (Math.abs(dyStep) < 1.0e-4f && Math.abs(dy) > gcd * 0.75f) {
            dyStep = Math.signum(dy) * gcd;
        }
        if (Math.abs(dpStep) < 1.0e-4f && Math.abs(dp) > gcd * 0.75f) {
            dpStep = Math.signum(dp) * gcd;
        }
        sentYaw += dyStep;
        sentPitch = MathHelper.clamp(sentPitch + dpStep, -90f, 90f);
        wantYaw = sentYaw;
        wantPitch = sentPitch;
        aiming = true;
        aimUntil = System.currentTimeMillis() + 400L;
        // exactness: no momentum carry-over this tick — the packet will carry exactly the flick
        // that lookThisTick promises, so the ray gate's prediction and the sent look agree
        freezeStepThisTick(player);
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
        float yaw = sentYaw + step[0];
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
     * Re-bases the sent look onto the camera after a server teleport. This is the ONLY legal
     * rebase: the server itself just redefined where the player faces (and Grim exempts the
     * teleport-confirm movement), so adopting the teleported yaw here cannot look like a
     * client-side 360° snap. Called from the position-look handler after vanilla applied it.
     */
    public static void resyncAfterTeleport(ClientPlayerEntity player) {
        if (player == null) {
            return;
        }
        sentYaw = player.getYaw();
        sentPitch = player.getPitch();
        haveSent = true;
        wantYaw = sentYaw;
        wantPitch = sentPitch;
        lastYawStep = 0f;
        lastPitchStep = 0f;
        cachedStep = null;
        stepTickStamp = player.age;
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
