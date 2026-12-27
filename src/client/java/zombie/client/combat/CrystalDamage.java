package zombie.client.combat;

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
import zombie.client.module.impl.combat.fake.FakePlayerEntity;

/**
 * What an end crystal explosion does to a real entity, in vanilla 1.21.11 numbers.
 *
 * <p>The crystal is an ordinary explosion of power 6, so the damage is exactly
 * {@code ExplosionImpl.damageEntities}: distance divided by the blast diameter, times the
 * ray-sampled exposure (vanilla's own {@code calculateReceivedDamage}, not a guess), then the
 * difficulty scaling, armour, protection points, Resistance and finally absorption. That is the
 * number the server will subtract — which is what a crystal aura has to rank placements by, not
 * a flat "distance to damage" table.
 *
 * <p>The arithmetic lives in {@link FakePlayerEntity} (same formulas the training dummy applies)
 * so the aura, the dummy and any future PvP function can never drift apart.
 */
public final class CrystalDamage {

    /** {@code EndCrystalEntity} explosions are created with power 6. */
    public static final float POWER = 6.0f;

    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    private CrystalDamage() {
    }

    /** Health actually lost by {@code victim} when a crystal at {@code center} goes off. */
    public static float to(LivingEntity victim, Vec3d center) {
        double diameter = POWER * 2.0;
        double distance = Math.sqrt(victim.squaredDistanceTo(center)) / diameter;
        if (distance > 1.0) {
            return 0f;
        }
        float exposure = ExplosionImpl.calculateReceivedDamage(center, victim);
        if (exposure <= 0f) {
            return 0f;
        }
        float raw = FakePlayerEntity.explosion(distance, POWER, exposure);
        MinecraftClient client = MinecraftClient.getInstance();
        int difficulty = client.world == null ? 2 : client.world.getDifficulty().getId();
        float scaled = FakePlayerEntity.difficulty(raw, difficulty);
        return survived(victim, scaled);
    }

    /** Armour, protection points, Resistance and absorption applied to a scaled explosion. */
    private static float survived(LivingEntity victim, float damage) {
        if (damage <= 0f) {
            return 0f;
        }
        float armor = victim.getArmor();
        float toughness = (float) victim.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS);
        int protection = 0;
        int blastProtection = 0;
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = victim.getEquippedStack(slot);
            if (stack.isEmpty()) {
                continue;
            }
            protection += level(stack, Enchantments.PROTECTION);
            blastProtection += level(stack, Enchantments.BLAST_PROTECTION);
        }
        float epf = protection + blastProtection * 2f;
        float result = FakePlayerEntity.afterArmor(damage, armor, toughness, 0);
        result = FakePlayerEntity.afterProtection(result, epf);

        StatusEffectInstance resistance = victim.getStatusEffect(StatusEffects.RESISTANCE);
        if (resistance != null) {
            float level = resistance.getAmplifier() + 1f;
            result *= Math.max(0f, 1f - 0.2f * level);
        }

        // The crystal has to bite through the golden hearts before it reaches health.
        float absorption = victim.getAbsorptionAmount();
        return Math.max(0f, result - absorption);
    }

    /** Enchantment level on one stack, 0 when it is not enchanted with that key. */
    private static int level(ItemStack stack, RegistryKey<Enchantment> key) {
        for (var entry : stack.getEnchantments().getEnchantmentEntries()) {
            if (entry.getKey().matchesKey(key)) {
                return entry.getIntValue();
            }
        }
        return 0;
    }
}
