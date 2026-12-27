package zombie.client.combat;

import zombie.client.module.impl.combat.fake.DamageMath;
import net.minecraft.client.MinecraftClient;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.explosion.ExplosionImpl;

/**
 * How much health an end-crystal explosion at {@code source} would take from a living entity,
 * on the vanilla 1.21.11 math: centre distance over the explosion diameter, the real exposure
 * through walls ({@link ExplosionImpl#calculateReceivedDamage}), difficulty scaling, then the
 * entity's armour and toughness, Protection / Blast Protection, Resistance and absorption —
 * the same chain {@code LivingEntity.damage} runs on the server, in the same order the
 * FakePlayer dummy uses for its own explosions ({@link DamageMath}).
 *
 * <p>Returned value is effective HP loss (absorption already subtracted), which is what
 * placement ranking and the "maximal self damage" limit both need. Blast Protection counts
 * 2 EPF per level against explosions here — a deliberately conservative estimate (the data-driven
 * value is higher), so self-damage is never <em>under</em>estimated because of that term.
 */
public final class CrystalDamage {

    /** Vanilla end-crystal explosion power. */
    public static final float CRYSTAL_POWER = 6.0f;

    private CrystalDamage() {
    }

    /** Damage right now, at the entity's current position. */
    public static float damage(LivingEntity entity, Vec3d source) {
        return damage(entity, source, Vec3d.ZERO);
    }

    /**
     * Damage with the entity shifted by {@code offset} (target motion prediction): the distance
     * uses the shifted feet, exposure is sampled at the live bounding box — in the open that is
     * the same box, and behind walls the estimate stays on the safe side for the shooter.
     */
    public static float damage(LivingEntity entity, Vec3d source, Vec3d offset) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (entity == null || client == null || client.world == null || source == null) {
            return 0f;
        }
        if (!entity.isAlive()) {
            return 0f;
        }
        double diameter = CRYSTAL_POWER * 2.0;
        Vec3d feet = new Vec3d(entity.getX(), entity.getY(), entity.getZ()).add(offset);
        double dist = Math.sqrt(feet.squaredDistanceTo(source)) / diameter;
        if (dist > 1.0) {
            return 0f;
        }
        float exposure = ExplosionImpl.calculateReceivedDamage(source, entity);
        float raw = DamageMath.explosion(dist, CRYSTAL_POWER, exposure);
        float scaled = DamageMath.difficulty(raw, client.world.getDifficulty().getId());
        float armor = (float) entity.getAttributeValue(EntityAttributes.ARMOR);
        float toughness = (float) entity.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS);
        float dealt = DamageMath.afterArmor(scaled, armor, toughness, 0);
        dealt = DamageMath.afterProtection(dealt, explosionEpf(entity));
        StatusEffectInstance resistance = entity.getStatusEffect(StatusEffects.RESISTANCE);
        if (resistance != null) {
            dealt *= Math.max(0f, 1.0f - 0.2f * (resistance.getAmplifier() + 1));
        }
        return Math.max(0f, dealt - entity.getAbsorptionAmount());
    }

    /** Health plus absorption — the amount a lethal crystal has to chew through. */
    public static float totalHealth(LivingEntity entity) {
        return entity.getHealth() + entity.getAbsorptionAmount();
    }

    /** Protection EPF over every worn piece; Blast Protection counts double against explosions. */
    private static float explosionEpf(LivingEntity entity) {
        float epf = 0f;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack stack = entity.getEquippedStack(slot);
            if (stack == null || stack.isEmpty()) {
                continue;
            }
            epf += level(stack, Enchantments.PROTECTION);
            epf += 2.0f * level(stack, Enchantments.BLAST_PROTECTION);
        }
        return epf;
    }

    private static int level(ItemStack stack, RegistryKey<Enchantment> key) {
        int level = 0;
        for (var entry : stack.getEnchantments().getEnchantmentEntries()) {
            if (entry.getKey().matchesKey(key)) {
                level += entry.getIntValue();
            }
        }
        return level;
    }
}
