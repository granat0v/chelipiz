package net.minecraft.loot.function;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.MathHelper;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SetEnchantmentsLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetEnchantmentsLootFunction> CODEC;
	private Map<RegistryEntry<Enchantment>, LootNumberProvider> enchantments;
	private boolean add;
	public SetEnchantmentsLootFunction(List<LootCondition> conditions, Map<RegistryEntry<Enchantment>, LootNumberProvider> enchantments, boolean add) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetEnchantmentsLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<SetEnchantmentsLootFunction.Builder> {
		private ImmutableMap.Builder<RegistryEntry<Enchantment>, LootNumberProvider> enchantments;
		private boolean add;
		public Builder() { throw new UnsupportedOperationException(); }
		public Builder(boolean add) { throw new UnsupportedOperationException(); }
		protected SetEnchantmentsLootFunction.Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public SetEnchantmentsLootFunction.Builder enchantment(RegistryEntry<Enchantment> enchantment, LootNumberProvider level) { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
	}
	public SetEnchantmentsLootFunction() {}
}
