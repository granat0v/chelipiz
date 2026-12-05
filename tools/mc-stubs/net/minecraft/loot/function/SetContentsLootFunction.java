package net.minecraft.loot.function;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.ContainerComponentModifier;
import net.minecraft.loot.ContainerComponentModifiers;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.entry.LootPoolEntry;
import net.minecraft.loot.entry.LootPoolEntryTypes;
import net.minecraft.util.ErrorReporter;
import java.util.List;
import java.util.stream.Stream;

public class SetContentsLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetContentsLootFunction> CODEC;
	private ContainerComponentModifier<?> component;
	private List<LootPoolEntry> entries;
	public SetContentsLootFunction(List<LootCondition> conditions, ContainerComponentModifier<?> component, List<LootPoolEntry> entries) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetContentsLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public static SetContentsLootFunction.Builder builder(ContainerComponentModifier<?> componentModifier) { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<SetContentsLootFunction.Builder> {
		private ImmutableList.Builder<LootPoolEntry> entries;
		private ContainerComponentModifier<?> componentModifier;
		public Builder(ContainerComponentModifier<?> componentModifier) { throw new UnsupportedOperationException(); }
		protected SetContentsLootFunction.Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public SetContentsLootFunction.Builder withEntry(LootPoolEntry.Builder<?> entryBuilder) { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public SetContentsLootFunction() {}
}
