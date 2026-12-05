package net.minecraft.loot.entry;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import net.minecraft.loot.condition.LootCondition;
import java.util.List;

public class GroupEntry extends CombinedEntry {
	public static MapCodec<GroupEntry> CODEC;
	public GroupEntry(List<LootPoolEntry> children, List<LootCondition> conditions) { throw new UnsupportedOperationException(); }
	public LootPoolEntryType getType() { throw new UnsupportedOperationException(); }
	protected EntryCombiner combine(List<? extends EntryCombiner> terms) { throw new UnsupportedOperationException(); }
	public static GroupEntry.Builder create(LootPoolEntry.Builder<?>... entries) { throw new UnsupportedOperationException(); }
	public static class Builder extends LootPoolEntry.Builder<GroupEntry.Builder> {
		private ImmutableList.Builder<LootPoolEntry> entries;
		public Builder(LootPoolEntry.Builder<?>... entries) { throw new UnsupportedOperationException(); }
		protected GroupEntry.Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public GroupEntry.Builder groupEntry(LootPoolEntry.Builder<?> entry) { throw new UnsupportedOperationException(); }
		public LootPoolEntry build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public GroupEntry() {}
}
