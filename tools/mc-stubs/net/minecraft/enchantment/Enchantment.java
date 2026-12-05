package net.minecraft.enchantment;

import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.enchantment.effect.AttributeEnchantmentEffect;
import net.minecraft.enchantment.effect.DamageImmunityEnchantmentEffect;
import net.minecraft.enchantment.effect.EnchantmentEffectEntry;
import net.minecraft.enchantment.effect.EnchantmentEffectTarget;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.enchantment.effect.EnchantmentLocationBasedEffect;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.enchantment.effect.TargetedEnchantmentEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.entry.RegistryFixedCodec;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.apache.commons.lang3.mutable.MutableFloat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;

public record Enchantment(Text description, Enchantment.Definition definition, RegistryEntryList<Enchantment> exclusiveSet, ComponentMap effects) {
	public static int MAX_LEVEL;
	public static Codec<Enchantment> CODEC;
	public static Codec<RegistryEntry<Enchantment>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<Enchantment>> ENTRY_PACKET_CODEC;
	public static Enchantment.Cost constantCost(int base) { throw new UnsupportedOperationException(); }
	public static Enchantment.Cost leveledCost(int base, int perLevel) { throw new UnsupportedOperationException(); }
	public static Enchantment.Definition definition(RegistryEntryList<Item> supportedItems, RegistryEntryList<Item> primaryItems, int weight, int maxLevel, Enchantment.Cost minCost, Enchantment.Cost maxCost, int anvilCost, AttributeModifierSlot... slots) { throw new UnsupportedOperationException(); }
	public static Enchantment.Definition definition(RegistryEntryList<Item> supportedItems, int weight, int maxLevel, Enchantment.Cost minCost, Enchantment.Cost maxCost, int anvilCost, AttributeModifierSlot... slots) { throw new UnsupportedOperationException(); }
	public Map<EquipmentSlot, ItemStack> getEquipment(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public RegistryEntryList<Item> getApplicableItems() { throw new UnsupportedOperationException(); }
	public boolean slotMatches(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean isPrimaryItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isSupportedItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getWeight() { throw new UnsupportedOperationException(); }
	public int getAnvilCost() { throw new UnsupportedOperationException(); }
	public int getMinLevel() { throw new UnsupportedOperationException(); }
	public int getMaxLevel() { throw new UnsupportedOperationException(); }
	public int getMinPower(int level) { throw new UnsupportedOperationException(); }
	public int getMaxPower(int level) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static boolean canBeCombined(RegistryEntry<Enchantment> first, RegistryEntry<Enchantment> second) { throw new UnsupportedOperationException(); }
	public static Text getName(RegistryEntry<Enchantment> enchantment, int level) { throw new UnsupportedOperationException(); }
	public boolean isAcceptableItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public <T>List<T> getEffect(ComponentType<List<T>> type) { throw new UnsupportedOperationException(); }
	public boolean hasDamageImmunityTo(ServerWorld world, int level, Entity user, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void modifyDamageProtection(ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat damageProtection) { throw new UnsupportedOperationException(); }
	public void modifyItemDamage(ServerWorld world, int level, ItemStack stack, MutableFloat itemDamage) { throw new UnsupportedOperationException(); }
	public void modifyAmmoUse(ServerWorld world, int level, ItemStack projectileStack, MutableFloat ammoUse) { throw new UnsupportedOperationException(); }
	public void modifyProjectilePiercing(ServerWorld world, int level, ItemStack stack, MutableFloat projectilePiercing) { throw new UnsupportedOperationException(); }
	public void modifyBlockExperience(ServerWorld world, int level, ItemStack stack, MutableFloat blockExperience) { throw new UnsupportedOperationException(); }
	public void modifyMobExperience(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat mobExperience) { throw new UnsupportedOperationException(); }
	public void modifyRepairWithExperience(ServerWorld world, int level, ItemStack stack, MutableFloat repairWithExperience) { throw new UnsupportedOperationException(); }
	public void modifyTridentReturnAcceleration(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat tridentReturnAcceleration) { throw new UnsupportedOperationException(); }
	public void modifyTridentSpinAttackStrength(Random random, int level, MutableFloat tridentSpinAttackStrength) { throw new UnsupportedOperationException(); }
	public void modifyFishingTimeReduction(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat fishingTimeReduction) { throw new UnsupportedOperationException(); }
	public void modifyFishingLuckBonus(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat fishingLuckBonus) { throw new UnsupportedOperationException(); }
	public void modifyDamage(ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat damage) { throw new UnsupportedOperationException(); }
	public void modifySmashDamagePerFallenBlock(ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat smashDamagePerFallenBlock) { throw new UnsupportedOperationException(); }
	public void modifyKnockback(ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat knockback) { throw new UnsupportedOperationException(); }
	public void modifyArmorEffectiveness(ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat armorEffectiveness) { throw new UnsupportedOperationException(); }
	public void onTargetDamaged(ServerWorld world, int level, EnchantmentEffectContext context, EnchantmentEffectTarget target, Entity user, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public static void applyTargetedEffect(TargetedEnchantmentEffect<EnchantmentEntityEffect> effect, ServerWorld world, int level, EnchantmentEffectContext context, Entity user, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void onPiercingAttack(ServerWorld world, int level, EnchantmentEffectContext context, Entity attacker) { throw new UnsupportedOperationException(); }
	public void modifyProjectileCount(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat projectileCount) { throw new UnsupportedOperationException(); }
	public void modifyProjectileSpread(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat projectileSpread) { throw new UnsupportedOperationException(); }
	public void modifyCrossbowChargeTime(Random random, int level, MutableFloat crossbowChargeTime) { throw new UnsupportedOperationException(); }
	public void modifyValue(ComponentType<EnchantmentValueEffect> type, Random random, int level, MutableFloat value) { throw new UnsupportedOperationException(); }
	public void onTick(ServerWorld world, int level, EnchantmentEffectContext context, Entity user) { throw new UnsupportedOperationException(); }
	public void onProjectileSpawned(ServerWorld world, int level, EnchantmentEffectContext context, Entity user) { throw new UnsupportedOperationException(); }
	public void onHitBlock(ServerWorld world, int level, EnchantmentEffectContext context, Entity enchantedEntity, Vec3d pos, BlockState state) { throw new UnsupportedOperationException(); }
	public final void modifyValue(ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> type, ServerWorld world, int level, ItemStack stack, MutableFloat value) { throw new UnsupportedOperationException(); }
	public final void modifyValue(ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> type, ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat value) { throw new UnsupportedOperationException(); }
	public final void modifyValue(ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> type, ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat value) { throw new UnsupportedOperationException(); }
	public static LootContext createEnchantedDamageLootContext(ServerWorld world, int level, Entity entity, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public static LootContext createEnchantedItemLootContext(ServerWorld world, int level, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static LootContext createEnchantedLocationLootContext(ServerWorld world, int level, Entity entity, boolean enchantmentActive) { throw new UnsupportedOperationException(); }
	public static LootContext createEnchantedEntityLootContext(ServerWorld world, int level, Entity entity, Vec3d pos) { throw new UnsupportedOperationException(); }
	public static LootContext createHitBlockLootContext(ServerWorld world, int level, Entity entity, Vec3d pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static <T>void applyEffects(List<EnchantmentEffectEntry<T>> entries, LootContext lootContext, Consumer<T> effectConsumer) { throw new UnsupportedOperationException(); }
	public void applyLocationBasedEffects(ServerWorld world, int level, EnchantmentEffectContext context, LivingEntity user) { throw new UnsupportedOperationException(); }
	public void removeLocationBasedEffects(int level, EnchantmentEffectContext context, LivingEntity user) { throw new UnsupportedOperationException(); }
	public static Enchantment.Builder builder(Enchantment.Definition definition) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Enchantment.Definition definition;
		private RegistryEntryList<Enchantment> exclusiveSet;
		private Map<ComponentType<?>, List<?>> effectLists;
		private ComponentMap.Builder effectMap;
		public Builder(Enchantment.Definition properties) { throw new UnsupportedOperationException(); }
		public Enchantment.Builder exclusiveSet(RegistryEntryList<Enchantment> exclusiveSet) { throw new UnsupportedOperationException(); }
		public <E>Enchantment.Builder addEffect(ComponentType<List<EnchantmentEffectEntry<E>>> effectType, E effect, LootCondition.Builder requirements) { throw new UnsupportedOperationException(); }
		public <E>Enchantment.Builder addEffect(ComponentType<List<EnchantmentEffectEntry<E>>> effectType, E effect) { throw new UnsupportedOperationException(); }
		public <E>Enchantment.Builder addEffect(ComponentType<List<TargetedEnchantmentEffect<E>>> type, EnchantmentEffectTarget enchanted, EnchantmentEffectTarget affected, E effect, LootCondition.Builder requirements) { throw new UnsupportedOperationException(); }
		public <E>Enchantment.Builder addEffect(ComponentType<List<TargetedEnchantmentEffect<E>>> type, EnchantmentEffectTarget enchanted, EnchantmentEffectTarget affected, E effect) { throw new UnsupportedOperationException(); }
		public Enchantment.Builder addEffect(ComponentType<List<AttributeEnchantmentEffect>> type, AttributeEnchantmentEffect effect) { throw new UnsupportedOperationException(); }
		public <E>Enchantment.Builder addNonListEffect(ComponentType<E> type, E effect) { throw new UnsupportedOperationException(); }
		public Enchantment.Builder addEffect(ComponentType<Unit> type) { throw new UnsupportedOperationException(); }
		private <E>List<E> getEffectsList(ComponentType<List<E>> type) { throw new UnsupportedOperationException(); }
		public Enchantment build(Identifier id) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public record Cost(int base, int perLevelAboveFirst) {
		public static Codec<Enchantment.Cost> CODEC;
		public int forLevel(int level) { throw new UnsupportedOperationException(); }
	}
	public record Definition(RegistryEntryList<Item> supportedItems, Optional<RegistryEntryList<Item>> primaryItems, int weight, int maxLevel, Enchantment.Cost minCost, Enchantment.Cost maxCost, int anvilCost, List<AttributeModifierSlot> slots) {
		public static MapCodec<Enchantment.Definition> CODEC;
	}
}
