package net.minecraft.loot.function;

import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BlockStateComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.state.property.Property;
import net.minecraft.util.context.ContextParameter;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class CopyStateLootFunction extends ConditionalLootFunction {
	public static MapCodec<CopyStateLootFunction> CODEC;
	private RegistryEntry<Block> block;
	private Set<Property<?>> properties;
	public CopyStateLootFunction(List<LootCondition> conditions, RegistryEntry<Block> block, List<String> propertyNames) { throw new UnsupportedOperationException(); }
	public CopyStateLootFunction(List<LootCondition> conditions, RegistryEntry<Block> block, Set<Property<?>> properties) { throw new UnsupportedOperationException(); }
	public LootFunctionType<CopyStateLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>BlockStateComponent copyProperty(BlockStateComponent component, BlockState state, Property<T> property) { throw new UnsupportedOperationException(); }
	public static Builder builder(Block block) { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<Builder> {
		private RegistryEntry<Block> block;
		private ImmutableSet.Builder<Property<?>> properties;
		public Builder(RegistryEntry<Block> block) { throw new UnsupportedOperationException(); }
		public Builder addProperty(Property<?> property) { throw new UnsupportedOperationException(); }
		protected Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public CopyStateLootFunction() {}
}
