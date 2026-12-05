package net.minecraft.loot.slot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.List;

public class GroupSlotSource extends CombinedSlotSource {
	public static MapCodec<GroupSlotSource> CODEC;
	public static Codec<GroupSlotSource> INLINE_CODEC;
	public GroupSlotSource(List<SlotSource> sources) { throw new UnsupportedOperationException(); }
	public MapCodec<GroupSlotSource> getCodec() { throw new UnsupportedOperationException(); }
	public GroupSlotSource() {}
}
