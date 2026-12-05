package net.minecraft.loot.slot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.ContainerComponentModifier;
import net.minecraft.loot.ContainerComponentModifiers;

public class ContentsSlotSource extends TransformSlotSource {
	public static MapCodec<ContentsSlotSource> CODEC;
	private ContainerComponentModifier<?> component;
	public ContentsSlotSource(SlotSource slotSource, ContainerComponentModifier<?> component) { throw new UnsupportedOperationException(); }
	public MapCodec<ContentsSlotSource> getCodec() { throw new UnsupportedOperationException(); }
	protected ItemStream transform(ItemStream stream) { throw new UnsupportedOperationException(); }
	public ContentsSlotSource() {}
}
