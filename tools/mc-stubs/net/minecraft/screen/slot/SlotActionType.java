package net.minecraft.screen.slot;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum SlotActionType {
	PICKUP, QUICK_MOVE, SWAP, CLONE, THROW, QUICK_CRAFT, PICKUP_ALL;
	SlotActionType() {}
	private static IntFunction<SlotActionType> INDEX_MAPPER;
	public static PacketCodec<ByteBuf, SlotActionType> PACKET_CODEC;
	private int index;
	SlotActionType(int index) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
}
