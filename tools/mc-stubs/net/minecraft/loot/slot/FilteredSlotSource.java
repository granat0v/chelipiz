package net.minecraft.loot.slot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.predicate.item.ItemPredicate;

public class FilteredSlotSource extends TransformSlotSource {
	public static MapCodec<FilteredSlotSource> CODEC;
	private ItemPredicate itemFilter;
	public FilteredSlotSource(SlotSource slotSource, ItemPredicate itemFilter) { throw new UnsupportedOperationException(); }
	public MapCodec<FilteredSlotSource> getCodec() { throw new UnsupportedOperationException(); }
	protected ItemStream transform(ItemStream stream) { throw new UnsupportedOperationException(); }
	public FilteredSlotSource() {}
}
