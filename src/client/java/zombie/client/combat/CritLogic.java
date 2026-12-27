package zombie.client.combat;

import zombie.client.module.impl.combat.fake.FakePlayerEntity;

/**
 * Pure decisions for smart critical hits and the mace smash. No Minecraft state is read here —
 * callers pass the numbers they measured (velocities, fall distance, attack charge), so the
 * rules stay readable and identical wherever a future PvP function needs them.
 *
 * <p>The crit rule is vanilla's ({@code PlayerEntity.attack}): falling ({@code fallDistance > 0},
 * downward velocity), not on the ground, not gliding, not in water or climbing, not riding.
 * The "smart" part is timing around it: charge must be (near-)full <em>inside</em> the falling
 * window, so the caller jumps early enough that the apex and the full charge land together —
 * on the ground, in a jump, while falling onto someone, or already airborne when the target
 * walks in.
 */
public final class CritLogic {

    /** Ticks from the jump press to the first falling tick (jump velocity 0.42 vs gravity 0.08). */
    public static final int JUMP_TO_CRIT_TICKS = 6;

    private CritLogic() {
    }

    /** Vanilla crit conditions on raw movement numbers. */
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

    /** Attack charge at or past the profile's minimum. */
    public static boolean cooldownReady(float progress, float minimum) {
        return progress >= minimum;
    }

    /** Charge projected {@code ticks} ahead, at {@code perTick} charge per tick. */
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
     * Damage a mace strike would deal right now or one tick later, vanilla math: weapon damage
     * scaled by the attack charge, plus the smash bonus for the fall (Density included), which
     * is added before any critical multiplier and is NOT scaled by the charge. That is why a
     * smash from a fall is worth throwing even on cooldown: at fall 5 the bonus alone outhits a
     * fully charged flat-ground hit.
     */
    public static float maceExpectedDamage(float baseDamage, float cooldownProgress,
                                           double fallDistance, int densityLevel, boolean smashing) {
        float damage = baseDamage * FakePlayerEntity.cooldownModifier(cooldownProgress);
        if (smashing) {
            damage += FakePlayerEntity.maceBonus(fallDistance, densityLevel);
        }
        return damage;
    }

    /**
     * Strike the falling mace now, or wait a tick for a bigger fall? Waiting gains fall distance
     * (and a little charge) but risks the target stepping out. Strike now once the smash has
     * started and the expected damage is within {@code acceptance} of next tick's — 0.85 of next
     * tick's damage in hand beats the gamble for the remaining 15%.
     */
    public static boolean maceHitNow(float expectedNow, float expectedNextTick,
                                     double fallDistance, BypassProfile profile, float acceptance) {
        if (fallDistance < profile.maceMinFall) {
            return false;
        }
        return expectedNow >= acceptance * expectedNextTick;
    }
}
