package net.minecraft.loot.entry;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.util.ErrorReporter;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public class AlternativeEntry extends CombinedEntry {
	public static MapCodec<AlternativeEntry> CODEC;
	public static ErrorReporter.Error UNREACHABLE_ENTRY_ERROR;
	public AlternativeEntry(List<LootPoolEntry> children, List<LootCondition> conditions) { throw new UnsupportedOperationException(); }
	public LootPoolEntryType getType() { throw new UnsupportedOperationException(); }
	protected EntryCombiner combine(List<? extends EntryCombiner> terms) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public static AlternativeEntry.Builder builder(LootPoolEntry.Builder<?>... children) { throw new UnsupportedOperationException(); }
	public static <E>AlternativeEntry.Builder builder(Collection<E> children, Function<E, LootPoolEntry.Builder<?>> toBuilderFunction) { throw new UnsupportedOperationException(); }
	public static class Builder extends LootPoolEntry.Builder<AlternativeEntry.Builder> {
		private ImmutableList.Builder<LootPoolEntry> children;
		public Builder(LootPoolEntry.Builder<?>... children) { throw new UnsupportedOperationException(); }
		protected AlternativeEntry.Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public AlternativeEntry.Builder alternatively(LootPoolEntry.Builder<?> builder) { throw new UnsupportedOperationException(); }
		public LootPoolEntry build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public AlternativeEntry() {}
}
