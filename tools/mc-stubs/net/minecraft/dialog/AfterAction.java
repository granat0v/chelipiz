package net.minecraft.dialog;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum AfterAction implements StringIdentifiable {
	CLOSE, NONE, WAIT_FOR_RESPONSE;
	AfterAction() {}
	public static IntFunction<AfterAction> INDEX_MAPPER;
	public static StringIdentifiable.EnumCodec<AfterAction> CODEC;
	public static PacketCodec<ByteBuf, AfterAction> PACKET_CODEC;
	private int index;
	private String id;
	AfterAction(int index, String id) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public boolean canUnpause() { throw new UnsupportedOperationException(); }
}
