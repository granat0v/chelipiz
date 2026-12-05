package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.util.ErrorReporter;
import java.util.List;
import java.util.Optional;

public class FilteredLootFunction extends ConditionalLootFunction {
	public static MapCodec<FilteredLootFunction> CODEC;
	private ItemPredicate itemFilter;
	private Optional<LootFunction> onPass;
	private Optional<LootFunction> onFail;
	public FilteredLootFunction(List<LootCondition> conditions, ItemPredicate itemFilter, Optional<LootFunction> onPass, Optional<LootFunction> onFail) { throw new UnsupportedOperationException(); }
	public LootFunctionType<FilteredLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public static Builder builder(ItemPredicate itemFilter) { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<Builder> {
		private ItemPredicate itemFilter;
		private Optional<LootFunction> onPass;
		private Optional<LootFunction> onFail;
		public Builder(ItemPredicate itemFilter) { throw new UnsupportedOperationException(); }
		protected Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public Builder onPass(Optional<LootFunction> onPass) { throw new UnsupportedOperationException(); }
		public Builder onFail(Optional<LootFunction> onFail) { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public FilteredLootFunction() {}
}
