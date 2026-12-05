package net.minecraft.util;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum SwingAnimationType implements StringIdentifiable {
	NONE, WHACK, STAB;
	SwingAnimationType() {}
	private static IntFunction<SwingAnimationType> BY_PACKET_ID;
	public static Codec<SwingAnimationType> CODEC;
	public static PacketCodec<ByteBuf, SwingAnimationType> PACKET_CODEC;
	private int packetId;
	private String name;
	SwingAnimationType(int packetId, String name) { throw new UnsupportedOperationException(); }
	public int getPacketId() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
