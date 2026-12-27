package zombie.client.combat;

import zombie.client.module.impl.combat.fake.DamageMath;

/**
 * Pure strike-timing decisions: vanilla crit conditions, charge projections and the mace
 * smash call. No game state is read here — callers pass the numbers they measured
 * (velocities, fall distance, attack charge), so the same rules serve every present and
 * future PvP function.
 *
 * <p>A crit is timing, not a button: the falling window (jump apex, ~6 ticks after the
 * press) has to land on a (near-)full attack charge. On the ground the caller jumps only
 * when both the predicted range and the projected charge line up at the apex; airborne it
 * waits out the rise when the window is a few ticks away; falling undercharged it spends
 * the hit early only if the target leaves before the charge peaks.
 */
public final class CritLogic {

    /** Ticks from the jump press to the first falling tick (jump velocity 0.42, gravity 0.08). */
    public static final int JUMP_TO_CRIT_TICKS = 6;

    private CritLogic() {
    }

    /** Vanilla crit conditions on raw movement numbers ({@code PlayerEntity.attack}). */
    public static boolean canCritNow(boolean onGround, double velocityY, double fallDistance,
                                     boolean gliding, boolean touchingWater, boolean climbing, boolean hasVehicle) {
        return !onGround
                && velocityY < -0.001
                && fallDistance > 0.0
                && !gliding
                && !touchingWater
                && !climbing
                && !hasVehicle;
    }

    /** Attack charge at or past the threshold the active profile allows for this strike kind. */
    public static boolean cooldownReady(float progress, float minimum) {
        return progress >= minimum;
    }

    /** Charge projected {@code ticks} ahead at {@code perTick} charge per tick. */
    public static float projectedCharge(float progress, float perTick, int ticks) {
        return progress + perTick * Math.max(0, ticks);
    }

    /** Will the charge reach {@code minimum} within {@code ticks} ticks? */
    public static boolean willBeReadyIn(float progress, float perTick, int ticks, float minimum) {
        return projectedCharge(progress, perTick, ticks) >= minimum;
    }

    /** Ticks until the charge reaches {@code minimum} (0 when already there). */
    public static int ticksToReach(float progress, float perTick, float minimum) {
        if (progress >= minimum) {
            return 0;
        }
        float step = Math.max(perTick, 0.001f);
        return (int) Math.ceil((minimum - progress) / step);
    }

    /** Ticks until a rising player starts falling again (gravity 0.08 blocks/tick²). */
    public static int ticksUntilFalling(double velocityY) {
        if (velocityY <= 0.0) {
            return 0;
        }
        return Math.max(1, (int) Math.ceil(velocityY / 0.08));
    }

    /**
     * Damage a mace strike deals, vanilla math: weapon damage scaled by the attack charge
     * plus the smash bonus for the fall (Density included), added before any critical
     * multiplier and NOT scaled by the charge. That is why a smash from a fall is worth
     * throwing even on cooldown: at fall 5 the bonus alone outhits a full-charge flat hit.
     */
    public static float maceExpectedDamage(float baseDamage, float cooldownProgress,
                                           double fallDistance, int densityLevel, boolean smashing) {
        float damage = baseDamage * DamageMath.cooldownModifier(cooldownProgress);
        if (smashing) {
            damage += DamageMath.maceBonus(fallDistance, densityLevel);
        }
        return damage;
    }

    /**
     * Strike the falling mace now, or wait a tick for a bigger fall? Waiting gains fall
     * distance (and a little charge) but risks the target stepping out. Strike now once the
     * smash has started and this tick's damage is within {@code acceptance} of next tick's —
     * 0.85 of next tick's damage in hand beats the gamble for the remaining 15%.
     */
    public static boolean maceHitNow(float expectedNow, float expectedNextTick,
                                     double fallDistance, BypassProfile profile, float acceptance) {
        if (fallDistance < profile.maceMinFall) {
            return false;
        }
        return expectedNow >= acceptance * expectedNextTick;
    }
}
