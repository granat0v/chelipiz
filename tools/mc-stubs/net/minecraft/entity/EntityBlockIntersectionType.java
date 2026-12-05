package net.minecraft.entity;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum EntityBlockIntersectionType {
	IN_BLOCK, IN_FLUID, IN_AIR;
	EntityBlockIntersectionType() {}
	private static IntFunction<EntityBlockIntersectionType> BY_ID;
	public static PacketCodec<ByteBuf, EntityBlockIntersectionType> PACKET_CODEC;
	private int id;
	private int color;
	EntityBlockIntersectionType(int id, int color) { throw new UnsupportedOperationException(); }
	public int getColor() { throw new UnsupportedOperationException(); }
}
