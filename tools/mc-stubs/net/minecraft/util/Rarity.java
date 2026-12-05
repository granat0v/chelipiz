package net.minecraft.util;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum Rarity implements StringIdentifiable {
	COMMON, UNCOMMON, RARE, EPIC;
	Rarity() {}
	public static Codec<Rarity> CODEC;
	public static IntFunction<Rarity> ID_TO_VALUE;
	public static PacketCodec<ByteBuf, Rarity> PACKET_CODEC;
	private int index;
	private String name;
	private Formatting formatting;
	Rarity(int index, String name, Formatting formatting) { throw new UnsupportedOperationException(); }
	public Formatting getFormatting() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
