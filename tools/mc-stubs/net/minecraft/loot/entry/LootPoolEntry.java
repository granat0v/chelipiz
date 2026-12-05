package net.minecraft.loot.entry;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.Products.P1;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.condition.LootConditionConsumingBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Util;
import java.util.List;
import java.util.function.Predicate;

public abstract class LootPoolEntry implements EntryCombiner {
	protected List<LootCondition> conditions;
	private Predicate<LootContext> conditionPredicate;
	public LootPoolEntry(List<LootCondition> conditions) { throw new UnsupportedOperationException(); }
	protected static <T extends LootPoolEntry>P1<Mu<T>, List<LootCondition>> addConditionsField(Instance<T> instance) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	protected final boolean test(LootContext context) { throw new UnsupportedOperationException(); }
	public abstract LootPoolEntryType getType();
	public abstract static class Builder<T> implements LootConditionConsumingBuilder<T> {
		private ImmutableList.Builder<LootCondition> conditions;
		protected abstract T getThisBuilder();
		public T conditionally(LootCondition.Builder builder) { throw new UnsupportedOperationException(); }
		public final T getThisConditionConsumingBuilder() { throw new UnsupportedOperationException(); }
		protected List<LootCondition> getConditions() { throw new UnsupportedOperationException(); }
		public AlternativeEntry.Builder alternatively(LootPoolEntry.Builder<?> builder) { throw new UnsupportedOperationException(); }
		public GroupEntry.Builder groupEntry(LootPoolEntry.Builder<?> entry) { throw new UnsupportedOperationException(); }
		public SequenceEntry.Builder sequenceEntry(LootPoolEntry.Builder<?> entry) { throw new UnsupportedOperationException(); }
		public abstract LootPoolEntry build();
	}
	public LootPoolEntry() {}
}
