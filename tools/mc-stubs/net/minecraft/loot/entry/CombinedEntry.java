package net.minecraft.loot.entry;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.LootChoice;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.ErrorReporter;
import java.util.List;
import java.util.function.Consumer;

public abstract class CombinedEntry extends LootPoolEntry {
	public static ErrorReporter.Error EMPTY_CHILDREN_LIST_ERROR;
	protected List<LootPoolEntry> children;
	private EntryCombiner predicate;
	public CombinedEntry(List<LootPoolEntry> terms, List<LootCondition> conditions) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	protected abstract EntryCombiner combine(List<? extends EntryCombiner> terms);
	public final boolean expand(LootContext lootContext, Consumer<LootChoice> consumer) { throw new UnsupportedOperationException(); }
	public static <T extends CombinedEntry>MapCodec<T> createCodec(CombinedEntry.Factory<T> factory) { throw new UnsupportedOperationException(); }
	public interface Factory<T> {
		T create(List<LootPoolEntry> terms, List<LootCondition> conditions);
	}
	public CombinedEntry() {}
}
