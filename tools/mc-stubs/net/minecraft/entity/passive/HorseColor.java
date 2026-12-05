package net.minecraft.entity.passive;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum HorseColor implements StringIdentifiable {
	WHITE, CREAMY, CHESTNUT, BROWN, BLACK, GRAY, DARK_BROWN;
	HorseColor() {}
	public static Codec<HorseColor> CODEC;
	private static IntFunction<HorseColor> INDEX_MAPPER;
	public static PacketCodec<ByteBuf, HorseColor> PACKET_CODEC;
	private int index;
	private String id;
	HorseColor(int index, String id) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public static HorseColor byIndex(int index) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
