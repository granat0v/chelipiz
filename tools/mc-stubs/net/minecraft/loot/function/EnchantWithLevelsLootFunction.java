package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class EnchantWithLevelsLootFunction extends ConditionalLootFunction {
	public static MapCodec<EnchantWithLevelsLootFunction> CODEC;
	private LootNumberProvider levels;
	private Optional<RegistryEntryList<Enchantment>> options;
	public EnchantWithLevelsLootFunction(List<LootCondition> conditions, LootNumberProvider levels, Optional<RegistryEntryList<Enchantment>> options) { throw new UnsupportedOperationException(); }
	public LootFunctionType<EnchantWithLevelsLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static Builder builder(RegistryWrapper.WrapperLookup registries, LootNumberProvider levels) { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<Builder> {
		private LootNumberProvider levels;
		private Optional<RegistryEntryList<Enchantment>> options;
		public Builder(LootNumberProvider levels) { throw new UnsupportedOperationException(); }
		protected Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public Builder options(RegistryEntryList<Enchantment> options) { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public EnchantWithLevelsLootFunction() {}
}
