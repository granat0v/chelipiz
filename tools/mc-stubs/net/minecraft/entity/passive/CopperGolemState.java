package net.minecraft.entity.passive;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum CopperGolemState implements StringIdentifiable {
	IDLE, GETTING_ITEM, GETTING_NO_ITEM, DROPPING_ITEM, DROPPING_NO_ITEM;
	CopperGolemState() {}
	public static Codec<CopperGolemState> CODEC;
	private static IntFunction<CopperGolemState> INDEX_MAPPER;
	public static PacketCodec<ByteBuf, CopperGolemState> PACKET_CODEC;
	private String id;
	private int index;
	CopperGolemState(String id, int index) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	private int getIndex() { throw new UnsupportedOperationException(); }
}
