package net.minecraft.enchantment;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.EnchantableComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.effect.EnchantmentEffectTarget;
import net.minecraft.enchantment.provider.EnchantmentProvider;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.context.LootContext;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Util;
import net.minecraft.util.collection.Weighting;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class EnchantmentHelper {
	public static int getLevel(RegistryEntry<Enchantment> enchantment, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static ItemEnchantmentsComponent apply(ItemStack stack, java.util.function.Consumer<ItemEnchantmentsComponent.Builder> applier) { throw new UnsupportedOperationException(); }
	public static boolean canHaveEnchantments(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static void set(ItemStack stack, ItemEnchantmentsComponent enchantments) { throw new UnsupportedOperationException(); }
	public static ItemEnchantmentsComponent getEnchantments(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static ComponentType<ItemEnchantmentsComponent> getEnchantmentsComponentType(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean hasEnchantments(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static int getItemDamage(ServerWorld world, ItemStack stack, int baseItemDamage) { throw new UnsupportedOperationException(); }
	public static int getAmmoUse(ServerWorld world, ItemStack rangedWeaponStack, ItemStack projectileStack, int baseAmmoUse) { throw new UnsupportedOperationException(); }
	public static int getBlockExperience(ServerWorld world, ItemStack stack, int baseBlockExperience) { throw new UnsupportedOperationException(); }
	public static int getMobExperience(ServerWorld world, Entity attacker, Entity mob, int baseMobExperience) { throw new UnsupportedOperationException(); }
	public static ItemStack getEnchantedBookWith(EnchantmentLevelEntry entry) { throw new UnsupportedOperationException(); }
	public static void forEachEnchantment(ItemStack stack, EnchantmentHelper.Consumer consumer) { throw new UnsupportedOperationException(); }
	public static void forEachEnchantment(ItemStack stack, EquipmentSlot slot, LivingEntity entity, EnchantmentHelper.ContextAwareConsumer contextAwareConsumer) { throw new UnsupportedOperationException(); }
	public static void forEachEnchantment(LivingEntity entity, EnchantmentHelper.ContextAwareConsumer contextAwareConsumer) { throw new UnsupportedOperationException(); }
	public static boolean isInvulnerableTo(ServerWorld world, LivingEntity user, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public static float getProtectionAmount(ServerWorld world, LivingEntity user, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public static float getDamage(ServerWorld world, ItemStack stack, Entity target, DamageSource damageSource, float baseDamage) { throw new UnsupportedOperationException(); }
	public static float getSmashDamagePerFallenBlock(ServerWorld world, ItemStack stack, Entity target, DamageSource damageSource, float baseSmashDamagePerFallenBlock) { throw new UnsupportedOperationException(); }
	public static float getArmorEffectiveness(ServerWorld world, ItemStack stack, Entity user, DamageSource damageSource, float baseArmorEffectiveness) { throw new UnsupportedOperationException(); }
	public static float modifyKnockback(ServerWorld world, ItemStack stack, Entity target, DamageSource damageSource, float baseKnockback) { throw new UnsupportedOperationException(); }
	public static void onTargetDamaged(ServerWorld world, Entity target, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public static void onAttack(ServerWorld world, Entity attacker) { throw new UnsupportedOperationException(); }
	public static void onTargetDamaged(ServerWorld world, Entity target, DamageSource damageSource, ItemStack weapon) { throw new UnsupportedOperationException(); }
	public static void onTargetDamaged(ServerWorld world, Entity target, DamageSource damageSource, ItemStack weapon, java.util.function.Consumer<Item> breakCallback) { throw new UnsupportedOperationException(); }
	public static void applyLocationBasedEffects(ServerWorld world, LivingEntity user) { throw new UnsupportedOperationException(); }
	public static void applyLocationBasedEffects(ServerWorld world, ItemStack stack, LivingEntity user, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public static void removeLocationBasedEffects(LivingEntity user) { throw new UnsupportedOperationException(); }
	public static void removeLocationBasedEffects(ItemStack stack, LivingEntity user, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public static void onTick(ServerWorld world, LivingEntity user) { throw new UnsupportedOperationException(); }
	public static int getEquipmentLevel(RegistryEntry<Enchantment> enchantment, LivingEntity entity) { throw new UnsupportedOperationException(); }
	public static int getProjectileCount(ServerWorld world, ItemStack stack, Entity user, int baseProjectileCount) { throw new UnsupportedOperationException(); }
	public static float getProjectileSpread(ServerWorld world, ItemStack stack, Entity user, float baseProjectileSpread) { throw new UnsupportedOperationException(); }
	public static int getProjectilePiercing(ServerWorld world, ItemStack weaponStack, ItemStack projectileStack) { throw new UnsupportedOperationException(); }
	public static void onProjectileSpawned(ServerWorld world, ItemStack weaponStack, ProjectileEntity projectile, java.util.function.Consumer<Item> onBreak) { throw new UnsupportedOperationException(); }
	public static void onHitBlock(ServerWorld world, ItemStack stack, LivingEntity user, Entity enchantedEntity, EquipmentSlot slot, Vec3d pos, BlockState state, java.util.function.Consumer<Item> onBreak) { throw new UnsupportedOperationException(); }
	public static int getRepairWithExperience(ServerWorld world, ItemStack stack, int baseRepairWithExperience) { throw new UnsupportedOperationException(); }
	public static float getEquipmentDropChance(ServerWorld world, LivingEntity attacker, DamageSource damageSource, float baseEquipmentDropChance) { throw new UnsupportedOperationException(); }
	public static void applyAttributeModifiers(ItemStack stack, AttributeModifierSlot slot, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> attributeModifierConsumer) { throw new UnsupportedOperationException(); }
	public static void applyAttributeModifiers(ItemStack stack, EquipmentSlot slot, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> attributeModifierConsumer) { throw new UnsupportedOperationException(); }
	public static int getFishingLuckBonus(ServerWorld world, ItemStack stack, Entity user) { throw new UnsupportedOperationException(); }
	public static float getFishingTimeReduction(ServerWorld world, ItemStack stack, Entity user) { throw new UnsupportedOperationException(); }
	public static int getTridentReturnAcceleration(ServerWorld world, ItemStack stack, Entity user) { throw new UnsupportedOperationException(); }
	public static float getCrossbowChargeTime(ItemStack stack, LivingEntity user, float baseCrossbowChargeTime) { throw new UnsupportedOperationException(); }
	public static float getTridentSpinAttackStrength(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	public static boolean hasAnyEnchantmentsIn(ItemStack stack, TagKey<Enchantment> tag) { throw new UnsupportedOperationException(); }
	public static boolean hasAnyEnchantmentsWith(ItemStack stack, ComponentType<?> componentType) { throw new UnsupportedOperationException(); }
	public static <T>Optional<T> getEffect(ItemStack stack, ComponentType<List<T>> componentType) { throw new UnsupportedOperationException(); }
	public static <T>Pair<T, Integer> getHighestLevelEffect(ItemStack stack, ComponentType<T> componentType) { throw new UnsupportedOperationException(); }
	public static Optional<EnchantmentEffectContext> chooseEquipmentWith(ComponentType<?> componentType, LivingEntity entity, Predicate<ItemStack> stackPredicate) { throw new UnsupportedOperationException(); }
	public static int calculateRequiredExperienceLevel(Random random, int slotIndex, int bookshelfCount, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static ItemStack enchant(Random random, ItemStack stack, int level, DynamicRegistryManager dynamicRegistryManager, Optional<? extends RegistryEntryList<Enchantment>> enchantments) { throw new UnsupportedOperationException(); }
	public static ItemStack enchant(Random random, ItemStack stack, int level, Stream<RegistryEntry<Enchantment>> possibleEnchantments) { throw new UnsupportedOperationException(); }
	public static List<EnchantmentLevelEntry> generateEnchantments(Random random, ItemStack stack, int level, Stream<RegistryEntry<Enchantment>> possibleEnchantments) { throw new UnsupportedOperationException(); }
	public static void removeConflicts(List<EnchantmentLevelEntry> possibleEntries, EnchantmentLevelEntry pickedEntry) { throw new UnsupportedOperationException(); }
	public static boolean isCompatible(Collection<RegistryEntry<Enchantment>> existing, RegistryEntry<Enchantment> candidate) { throw new UnsupportedOperationException(); }
	public static List<EnchantmentLevelEntry> getPossibleEntries(int level, ItemStack stack, Stream<RegistryEntry<Enchantment>> possibleEnchantments) { throw new UnsupportedOperationException(); }
	public static void applyEnchantmentProvider(ItemStack stack, DynamicRegistryManager registryManager, RegistryKey<EnchantmentProvider> providerKey, LocalDifficulty localDifficulty, Random random) { throw new UnsupportedOperationException(); }
	public interface Consumer {
		void accept(RegistryEntry<Enchantment> enchantment, int level);
	}
	public interface ContextAwareConsumer {
		void accept(RegistryEntry<Enchantment> enchantment, int level, EnchantmentEffectContext context);
	}
}
