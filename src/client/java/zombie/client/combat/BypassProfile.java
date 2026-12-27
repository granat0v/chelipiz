package zombie.client.combat;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Every anticheat-facing tuning in one place. Combat modules never hard-code their own
 * numbers: they ask the active profile, so a new bypass is one more preset here and every
 * element — rotations, charge windows, sprint resets, swaps — adapts to it at once.
 *
 * <p>{@code None} is raw speed for offline/singleplayer. {@code Grim} folds Grim's current
 * generations (new / v2 / v3) into a single preset tuned to the strictest of them: every
 * value sits inside that generation's acceptance, and the looser generations accept
 * anything the strict one does.
 */
public final class BypassProfile {

    /** Profile key as drawn in the "Bypass" setting. */
    public final String id;
    /** Max smooth turn of the packet look per tick, degrees. */
    public final float rotMaxStepDeg;
    /** Max flick of the packet look applied on the strike tick itself, degrees. */
    public final float flickCapDeg;
    /** Quantize rotation steps to whole mouse counts (GCD) at the current sensitivity. */
    public final boolean gcdSnap;
    /** Sprint is released once the packet look diverges from the camera past this, degrees; 0 = off. */
    public final float sprintGuardDeg;
    /** Momentum blend of rotation steps: 0 = straight at the goal, 1 = keep the previous step. */
    public final float momentum;
    /** Random aim offset added to every aim request, degrees. */
    public final float aimJitterDeg;
    /** Lowest attack charge a normal strike may leave at. */
    public final float attackCooldownMin;
    /** Lowest attack charge a critical strike may leave at. */
    public final float critCooldownMin;
    /** Lowest attack charge a sweeping (full-charge ground) strike may leave at. */
    public final float sweepCooldownMin;
    /** Angle between this tick's packet look and the target that still allows a strike, degrees. */
    public final float hitToleranceDeg;
    /** Ticks of motion prediction used when deciding to jump for a crit. */
    public final int jumpLeadTicks;
    /** Legit W-tap hold after a hit, ticks (random in range). */
    public final int sprintHoldLegitMin;
    public final int sprintHoldLegitMax;
    /** Ticks between a mace swap and the strike that uses it (random in range). */
    public final int swapDelayMin;
    public final int swapDelayMax;
    /** Extra spacing between two strikes on top of the charge, ms (random in range). */
    public final long hitDelayMinMs;
    public final long hitDelayMaxMs;
    /** Fall distance where the mace smash bonus starts (vanilla: 1.5 blocks). */
    public final double maceMinFall;

    private BypassProfile(String id, float rotMaxStepDeg, float flickCapDeg, boolean gcdSnap,
                          float sprintGuardDeg, float momentum, float aimJitterDeg,
                          float attackCooldownMin, float critCooldownMin, float sweepCooldownMin,
                          float hitToleranceDeg, int jumpLeadTicks,
                          int sprintHoldLegitMin, int sprintHoldLegitMax,
                          int swapDelayMin, int swapDelayMax,
                          long hitDelayMinMs, long hitDelayMaxMs, double maceMinFall) {
        this.id = id;
        this.rotMaxStepDeg = rotMaxStepDeg;
        this.flickCapDeg = flickCapDeg;
        this.gcdSnap = gcdSnap;
        this.sprintGuardDeg = sprintGuardDeg;
        this.momentum = momentum;
        this.aimJitterDeg = aimJitterDeg;
        this.attackCooldownMin = attackCooldownMin;
        this.critCooldownMin = critCooldownMin;
        this.sweepCooldownMin = sweepCooldownMin;
        this.hitToleranceDeg = hitToleranceDeg;
        this.jumpLeadTicks = jumpLeadTicks;
        this.sprintHoldLegitMin = sprintHoldLegitMin;
        this.sprintHoldLegitMax = sprintHoldLegitMax;
        this.swapDelayMin = swapDelayMin;
        this.swapDelayMax = swapDelayMax;
        this.hitDelayMinMs = hitDelayMinMs;
        this.hitDelayMaxMs = hitDelayMaxMs;
        this.maceMinFall = maceMinFall;
    }

    /** No adaptation: instant flicks, no GCD snap, loose charge windows — damage over subtlety. */
    public static final BypassProfile NONE = new BypassProfile(
            "None",
            120f, 180f, false, 0f, 0f, 0f,
            0.90f, 0.95f, 0.90f, 30f,
            6, 2, 3,
            1, 1, 0L, 0L, 1.5);

    /**
     * Grim (new / v2 / v3 combined), tuned to the strictest generation: 55° smooth turns with
     * momentum, GCD-quantized steps, sprint released past a 55° divergence, strikes only at
     * (near-)full charge, human-scale spacing after swaps and between strikes.
     */
    public static final BypassProfile GRIM = new BypassProfile(
            "Grim",
            55f, 70f, true, 55f, 0.65f, 0.12f,
            0.97f, 0.99f, 0.97f, 14f,
            6, 3, 5,
            2, 3, 40L, 90L, 1.5);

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

    private static int randInt(int min, int max) {
        return min >= max ? min : ThreadLocalRandom.current().nextInt(min, max + 1);
    }

    private static long randLong(long min, long max) {
        return min >= max ? min : ThreadLocalRandom.current().nextLong(min, max + 1L);
    }
}
