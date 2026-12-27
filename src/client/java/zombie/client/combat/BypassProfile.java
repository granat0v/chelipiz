package zombie.client.combat;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Tunings for one anticheat/server profile, consumed by every combat system (rotations,
 * crit timing, sprint resets, mace swaps) instead of hard-coded constants scattered through
 * the code. When a new bypass is added it lands HERE as one more profile — the combat logic
 * itself never branches on the anticheat name.
 *
 * <p>Two profiles ship today: {@code None} (no adaptation — fast, direct, for offline/singleplayer
 * and servers without checks) and one combined {@code Grim} profile covering Grim's current
 * generations (new / v2 / v3): instead of three near-identical presets it is tuned to the
 * strictest behaviour observed across them, which is what makes one profile enough — the
 * margins below are the strictest generation's margins, and the looser generations accept
 * anything the strict one accepts.
 */
public final class BypassProfile {

    /** Profile key as drawn in the "Bypass" setting. */
    public final String id;
    /** Max smooth turn of the silent look per tick, degrees. */
    public final float rotMaxStepDeg;
    /** Max step of the instant flick applied on the hit tick itself, degrees. */
    public final float flickCapDeg;
    /** Quantize every rotation step to whole mouse counts (GCD) at this sensitivity. */
    public final boolean gcdSnap;
    /** Packet look may diverge from the camera by at most this many degrees while sprinting; 0 = guard off. */
    public final float sprintGuardDeg;
    /** Momentum blend of rotation steps: 0 = step straight at the goal, 1 = keep the previous step. */
    public final float momentum;
    /** Random aim offset added to the goal every aim request, degrees. */
    public final float aimJitterDeg;
    /** Attack is only allowed past this attack-charge fraction (normal hits). */
    public final float attackCooldownMin;
    /** Attack is only allowed past this attack-charge fraction (critical hits). */
    public final float critCooldownMin;
    /** Angle between the look this tick's packet will carry and the target that still allows a hit, degrees. */
    public final float hitToleranceDeg;
    /** Ticks of prediction used when deciding to jump for a crit (jump apex ~6 ticks). */
    public final int jumpLeadTicks;
    /** Legit sprint-reset hold after a hit, ticks (random between min and max). */
    public final int sprintHoldLegitMin;
    public final int sprintHoldLegitMax;
    /** Ticks between a mace slot swap and the strike that uses it (random between min and max). */
    public final int swapDelayMin;
    public final int swapDelayMax;
    /** Extra minimum spacing between two strikes, ms, on top of the attack cooldown (random range). */
    public final long hitDelayMinMs;
    public final long hitDelayMaxMs;
    /** Fall distance at which the mace smash bonus starts (vanilla: 1.5 blocks). */
    public final double maceMinFall;
    /** Minimum spacing between a crystal placement and the next one, ms (random range). */
    public final long crystalPlaceDelayMinMs;
    public final long crystalPlaceDelayMaxMs;
    /** Minimum spacing between a crystal break and the next one, ms (random range). */
    public final long crystalBreakDelayMinMs;
    public final long crystalBreakDelayMaxMs;

    private BypassProfile(String id, float rotMaxStepDeg, float flickCapDeg, boolean gcdSnap,
                          float sprintGuardDeg, float momentum, float aimJitterDeg,
                          float attackCooldownMin, float critCooldownMin, float hitToleranceDeg,
                          int jumpLeadTicks, int sprintHoldLegitMin, int sprintHoldLegitMax,
                          int swapDelayMin, int swapDelayMax, long hitDelayMinMs, long hitDelayMaxMs,
                          double maceMinFall, long crystalPlaceDelayMinMs, long crystalPlaceDelayMaxMs,
                          long crystalBreakDelayMinMs, long crystalBreakDelayMaxMs) {
        this.id = id;
        this.rotMaxStepDeg = rotMaxStepDeg;
        this.flickCapDeg = flickCapDeg;
        this.gcdSnap = gcdSnap;
        this.sprintGuardDeg = sprintGuardDeg;
        this.momentum = momentum;
        this.aimJitterDeg = aimJitterDeg;
        this.attackCooldownMin = attackCooldownMin;
        this.critCooldownMin = critCooldownMin;
        this.hitToleranceDeg = hitToleranceDeg;
        this.jumpLeadTicks = jumpLeadTicks;
        this.sprintHoldLegitMin = sprintHoldLegitMin;
        this.sprintHoldLegitMax = sprintHoldLegitMax;
        this.swapDelayMin = swapDelayMin;
        this.swapDelayMax = swapDelayMax;
        this.hitDelayMinMs = hitDelayMinMs;
        this.hitDelayMaxMs = hitDelayMaxMs;
        this.maceMinFall = maceMinFall;
        this.crystalPlaceDelayMinMs = crystalPlaceDelayMinMs;
        this.crystalPlaceDelayMaxMs = crystalPlaceDelayMaxMs;
        this.crystalBreakDelayMinMs = crystalBreakDelayMinMs;
        this.crystalBreakDelayMaxMs = crystalBreakDelayMaxMs;
    }

    /** No adaptation: instant flicks, no GCD, loose charge windows — damage over subtlety. */
    public static final BypassProfile NONE = new BypassProfile(
            "None",
            120f, 180f, false, 0f, 0f, 0f,
            0.90f, 0.95f, 30f,
            6, 2, 3,
            1, 1, 0L, 0L,
            1.5, 0L, 0L, 0L, 0L);

    /**
     * Grim (new / v2 / v3 combined): every number sits inside the strictest generation's
     * acceptance — 55°/tick smooth turns with momentum, GCD-quantized steps, sprint released
     * past a 55° camera divergence, hits only at (near-)full charge, and human-scale delays
     * after swaps and between strikes.
     */
    public static final BypassProfile GRIM = new BypassProfile(
            "Grim",
            55f, 70f, true, 55f, 0.65f, 0.12f,
            0.97f, 0.99f, 14f,
            6, 3, 5,
            2, 3, 40L, 90L,
            1.5, 50L, 120L, 30L, 80L);

    /** The profile for a "Bypass" setting value; unknown names fall back to no adaptation. */
    public static BypassProfile of(String mode) {
        return "Grim".equalsIgnoreCase(mode) ? GRIM : NONE;
    }

    public int randSprintHoldTicks() {
        return randInt(sprintHoldLegitMin, sprintHoldLegitMax);
    }

    public int randSwapDelayTicks() {
        return randInt(swapDelayMin, swapDelayMax);
    }

    public long randHitDelayMs() {
        return randLong(hitDelayMinMs, hitDelayMaxMs);
    }

    public long randCrystalPlaceDelayMs() {
        return randLong(crystalPlaceDelayMinMs, crystalPlaceDelayMaxMs);
    }

    public long randCrystalBreakDelayMs() {
        return randLong(crystalBreakDelayMinMs, crystalBreakDelayMaxMs);
    }

    private static int randInt(int min, int max) {
        return min >= max ? min : ThreadLocalRandom.current().nextInt(min, max + 1);
    }

    private static long randLong(long min, long max) {
        return min >= max ? min : ThreadLocalRandom.current().nextLong(min, max + 1L);
    }
}
