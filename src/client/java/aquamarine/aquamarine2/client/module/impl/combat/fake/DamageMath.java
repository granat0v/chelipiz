package aquamarine.aquamarine2.client.module.impl.combat.fake;

/**
 * Vanilla 1.21.11 damage formulas, dependency-free so they read like the game code they mirror
 * ({@code PlayerEntity.attack}, {@code MaceItem}, {@code DamageUtil}, {@code ExplosionBehavior}).
 */
public final class DamageMath {
    /** Netherite: armour, toughness and knockback resistance of a full set. */
    public static final float[] NETHERITE = {20f, 12f, 0.4f};
    public static final float[] DIAMOND = {20f, 8f, 0f};
    public static final float[] IRON = {15f, 0f, 0f};
    public static final float[] NONE = {0f, 0f, 0f};

    private DamageMath() {
    }

    /** {@code PlayerEntity.getAttackCooldownDamageModifier}: 0.2 at no charge, 1.0 when fully charged. */
    public static float cooldownModifier(float progress) {
        return 0.2f + progress * progress * 0.8f;
    }

    /** Sharpness: +0.5 per level +0.5 (scaled by the attack charge by the caller). */
    public static float sharpness(int level) {
        return level > 0 ? 0.5f * level + 0.5f : 0f;
    }

    /** {@code MaceItem.shouldDealAdditionalDamage}. */
    public static boolean maceSmash(double fallDistance, boolean gliding) {
        return fallDistance > 1.5 && !gliding;
    }

    /**
     * {@code MaceItem.getBonusAttackDamage}: 4 per block for the first 3 blocks, 2 per block up to 8, then 1 per block;
     * Density adds 0.5 per level per fallen block. Added before the critical multiplier.
     */
    public static float maceBonus(double fall, int density) {
        double bonus;
        if (fall <= 3.0) {
            bonus = 4.0 * fall;
        } else if (fall <= 8.0) {
            bonus = 12.0 + 2.0 * (fall - 3.0);
        } else {
            bonus = 22.0 + (fall - 8.0);
        }
        return (float) (bonus + 0.5 * density * fall);
    }

    /**
     * {@code DamageUtil.getDamageLeft} with Breach ({@code armor_effectiveness} -0.15 per level).
     */
    public static float afterArmor(float damage, float armor, float toughness, int breach) {
        if (armor <= 0f) {
            return damage;
        }
        float toughnessBase = 2f + toughness / 4f;
        float effective = clamp(armor - damage / toughnessBase, armor * 0.2f, 20f);
        float factor = effective / 25f;
        factor = clamp(factor - 0.15f * breach, 0f, 1f);
        return damage * (1f - factor);
    }

    /** {@code DamageUtil.getInflictedDamage}: enchantment protection factor, capped at 20 (80%). */
    public static float afterProtection(float damage, float epf) {
        return damage * (1f - clamp(epf, 0f, 20f) / 25f);
    }

    /** {@code ExplosionBehavior.calculateDamage}; {@code distance} is already divided by the diameter. */
    public static float explosion(double distance, float power, float exposure) {
        float diameter = power * 2f;
        double e = (1.0 - distance) * exposure;
        return (float) ((e * e + e) / 2.0 * 7.0 * diameter + 1.0);
    }

    /** {@code PlayerEntity.damage} scaling for damage that scales with difficulty (explosions). 0..3 = peaceful..hard. */
    public static float difficulty(float damage, int difficulty) {
        return switch (difficulty) {
            case 0 -> 0f;
            case 1 -> Math.min(damage / 2f + 1f, damage);
            case 3 -> damage * 3f / 2f;
            default -> damage;
        };
    }

    public static float clamp(float v, float min, float max) {
        return v < min ? min : Math.min(v, max);
    }
}
