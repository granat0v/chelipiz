package net.minecraft.component;

import com.mojang.serialization.Codec;
import net.minecraft.enchantment.effect.*;
import net.minecraft.item.CrossbowItem;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Unit;
import java.util.List;
import java.util.function.UnaryOperator;

public interface EnchantmentEffectComponentTypes {
	public static final Codec<ComponentType<?>> COMPONENT_TYPE_CODEC = null;
	public static final Codec<ComponentMap> COMPONENT_MAP_CODEC = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> DAMAGE_PROTECTION = null;
	public static final ComponentType<List<EnchantmentEffectEntry<DamageImmunityEnchantmentEffect>>> DAMAGE_IMMUNITY = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> DAMAGE = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> SMASH_DAMAGE_PER_FALLEN_BLOCK = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> KNOCKBACK = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> ARMOR_EFFECTIVENESS = null;
	public static final ComponentType<List<TargetedEnchantmentEffect<EnchantmentEntityEffect>>> POST_ATTACK = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentEntityEffect>>> POST_PIERCING_ATTACK = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentEntityEffect>>> HIT_BLOCK = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> ITEM_DAMAGE = null;
	public static final ComponentType<List<AttributeEnchantmentEffect>> ATTRIBUTES = null;
	public static final ComponentType<List<TargetedEnchantmentEffect<EnchantmentValueEffect>>> EQUIPMENT_DROPS = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentLocationBasedEffect>>> LOCATION_CHANGED = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentEntityEffect>>> TICK = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> AMMO_USE = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> PROJECTILE_PIERCING = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentEntityEffect>>> PROJECTILE_SPAWNED = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> PROJECTILE_SPREAD = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> PROJECTILE_COUNT = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> TRIDENT_RETURN_ACCELERATION = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> FISHING_TIME_REDUCTION = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> FISHING_LUCK_BONUS = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> BLOCK_EXPERIENCE = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> MOB_EXPERIENCE = null;
	public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> REPAIR_WITH_XP = null;
	public static final ComponentType<EnchantmentValueEffect> CROSSBOW_CHARGE_TIME = null;
	public static final ComponentType<List<CrossbowItem.LoadingSounds>> CROSSBOW_CHARGING_SOUNDS = null;
	public static final ComponentType<List<RegistryEntry<SoundEvent>>> TRIDENT_SOUND = null;
	public static final ComponentType<Unit> PREVENT_EQUIPMENT_DROP = null;
	public static final ComponentType<Unit> PREVENT_ARMOR_CHANGE = null;
	public static final ComponentType<EnchantmentValueEffect> TRIDENT_SPIN_ATTACK_STRENGTH = null;
	static ComponentType<?> getDefault(Registry<ComponentType<?>> registry) { throw new UnsupportedOperationException(); }
	private static <T>ComponentType<T> register(String id, UnaryOperator<ComponentType.Builder<T>> builderOperator) { throw new UnsupportedOperationException(); }
}
