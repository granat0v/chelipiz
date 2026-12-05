package net.minecraft.loot.function;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.context.ContextParameter;
import java.util.List;
import java.util.Set;

public class EnchantedCountIncreaseLootFunction extends ConditionalLootFunction {
	public static int NO_LIMIT;
	public static MapCodec<EnchantedCountIncreaseLootFunction> CODEC;
	private RegistryEntry<Enchantment> enchantment;
	private LootNumberProvider count;
	private int limit;
	public EnchantedCountIncreaseLootFunction(List<LootCondition> conditions, RegistryEntry<Enchantment> enchantment, LootNumberProvider count, int limit) { throw new UnsupportedOperationException(); }
	public LootFunctionType<EnchantedCountIncreaseLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	private boolean hasLimit() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static EnchantedCountIncreaseLootFunction.Builder builder(RegistryWrapper.WrapperLookup registries, LootNumberProvider count) { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<Builder> {
		private RegistryEntry<Enchantment> enchantment;
		private LootNumberProvider count;
		private int limit;
		public Builder(RegistryEntry<Enchantment> enchantment, LootNumberProvider count) { throw new UnsupportedOperationException(); }
		protected Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public Builder withLimit(int limit) { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public EnchantedCountIncreaseLootFunction() {}
}
