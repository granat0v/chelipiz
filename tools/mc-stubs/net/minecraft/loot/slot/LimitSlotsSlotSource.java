package net.minecraft.loot.slot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;

public class LimitSlotsSlotSource extends TransformSlotSource {
	public static MapCodec<LimitSlotsSlotSource> CODEC;
	private int limit;
	public LimitSlotsSlotSource(SlotSource slotSource, int limit) { throw new UnsupportedOperationException(); }
	public MapCodec<LimitSlotsSlotSource> getCodec() { throw new UnsupportedOperationException(); }
	protected ItemStream transform(ItemStream stream) { throw new UnsupportedOperationException(); }
	public LimitSlotsSlotSource() {}
}
