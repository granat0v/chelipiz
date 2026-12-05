package net.minecraft.loot.slot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.inventory.SlotRange;
import net.minecraft.inventory.SlotRanges;
import net.minecraft.inventory.StackReferenceGetter;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootEntityValueSource;
import net.minecraft.util.context.ContextParameter;
import java.util.Set;

public class SlotRangeSlotSource implements SlotSource {
	public static MapCodec<SlotRangeSlotSource> CODEC;
	private LootEntityValueSource<Object> entitySource;
	private SlotRange slotRange;
	public SlotRangeSlotSource(LootEntityValueSource<Object> entitySource, SlotRange slotRange) { throw new UnsupportedOperationException(); }
	public MapCodec<SlotRangeSlotSource> getCodec() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public final ItemStream stream(LootContext context) { throw new UnsupportedOperationException(); }
	public SlotRangeSlotSource() {}
}
