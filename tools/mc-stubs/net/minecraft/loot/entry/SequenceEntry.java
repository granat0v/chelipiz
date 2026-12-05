package net.minecraft.loot.entry;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import net.minecraft.loot.condition.LootCondition;
import java.util.List;

public class SequenceEntry extends CombinedEntry {
	public static MapCodec<SequenceEntry> CODEC;
	public SequenceEntry(List<LootPoolEntry> children, List<LootCondition> conditions) { throw new UnsupportedOperationException(); }
	public LootPoolEntryType getType() { throw new UnsupportedOperationException(); }
	protected EntryCombiner combine(List<? extends EntryCombiner> terms) { throw new UnsupportedOperationException(); }
	public static SequenceEntry.Builder create(LootPoolEntry.Builder<?>... entries) { throw new UnsupportedOperationException(); }
	public static class Builder extends LootPoolEntry.Builder<SequenceEntry.Builder> {
		private ImmutableList.Builder<LootPoolEntry> entries;
		public Builder(LootPoolEntry.Builder<?>... entries) { throw new UnsupportedOperationException(); }
		protected SequenceEntry.Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public SequenceEntry.Builder sequenceEntry(LootPoolEntry.Builder<?> entry) { throw new UnsupportedOperationException(); }
		public LootPoolEntry build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public SequenceEntry() {}
}
