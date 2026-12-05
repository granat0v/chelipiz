package net.minecraft.loot.slot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.ErrorReporter;
import java.util.List;
import java.util.function.Function;

public abstract class CombinedSlotSource implements SlotSource {
	protected List<SlotSource> terms;
	private Function<LootContext, ItemStream> source;
	public CombinedSlotSource(List<SlotSource> terms) { throw new UnsupportedOperationException(); }
	protected static <T extends CombinedSlotSource>MapCodec<T> createCodec(Function<List<SlotSource>, T> termsToSource) { throw new UnsupportedOperationException(); }
	protected static <T extends CombinedSlotSource>Codec<T> createInlineCodec(Function<List<SlotSource>, T> termsToSource) { throw new UnsupportedOperationException(); }
	public abstract MapCodec<? extends CombinedSlotSource> getCodec();
	public ItemStream stream(LootContext context) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public CombinedSlotSource() {}
}
