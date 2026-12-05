package net.minecraft.loot.function;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.Products.P1;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.condition.LootConditionConsumingBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Util;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class ConditionalLootFunction implements LootFunction {
	protected List<LootCondition> conditions;
	private Predicate<LootContext> predicate;
	public ConditionalLootFunction(List<LootCondition> conditions) { throw new UnsupportedOperationException(); }
	public abstract LootFunctionType<? extends ConditionalLootFunction> getType();
	protected static <T extends ConditionalLootFunction>P1<Mu<T>, List<LootCondition>> addConditionsField(Instance<T> instance) { throw new UnsupportedOperationException(); }
	public final ItemStack apply(ItemStack itemStack, LootContext lootContext) { throw new UnsupportedOperationException(); }
	protected abstract ItemStack process(ItemStack stack, LootContext context);
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	protected static ConditionalLootFunction.Builder<?> builder(Function<List<LootCondition>, LootFunction> joiner) { throw new UnsupportedOperationException(); }
	public abstract static class Builder<T> implements LootFunction.Builder, LootConditionConsumingBuilder<T> {
		private ImmutableList.Builder<LootCondition> conditionList;
		public T conditionally(LootCondition.Builder builder) { throw new UnsupportedOperationException(); }
		public final T getThisConditionConsumingBuilder() { throw new UnsupportedOperationException(); }
		protected abstract T getThisBuilder();
		protected List<LootCondition> getConditions() { throw new UnsupportedOperationException(); }
	}
	static final class Joiner extends ConditionalLootFunction.Builder<ConditionalLootFunction.Joiner> {
		private Function<List<LootCondition>, LootFunction> joiner;
		public Joiner(Function<List<LootCondition>, LootFunction> joiner) { throw new UnsupportedOperationException(); }
		protected ConditionalLootFunction.Joiner getThisBuilder() { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
		public Joiner() {}
	}
	public ConditionalLootFunction() {}
}
