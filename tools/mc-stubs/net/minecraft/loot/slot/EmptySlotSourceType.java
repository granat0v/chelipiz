package net.minecraft.loot.slot;

import com.mojang.serialization.MapCodec;
import net.minecraft.loot.context.LootContext;

public record EmptySlotSourceType() implements SlotSource {
	public static MapCodec<EmptySlotSourceType> CODEC;
	public MapCodec<EmptySlotSourceType> getCodec() { throw new UnsupportedOperationException(); }
	public ItemStream stream(LootContext context) { throw new UnsupportedOperationException(); }
}
