package net.minecraft.block.enums;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum TestBlockMode implements StringIdentifiable {
	START, LOG, FAIL, ACCEPT;
	TestBlockMode() {}
	private static IntFunction<TestBlockMode> INDEX_MAPPER;
	public static Codec<TestBlockMode> CODEC;
	public static PacketCodec<ByteBuf, TestBlockMode> PACKET_CODEC;
	private int index;
	private String id;
	private Text name;
	private Text info;
	TestBlockMode(int index, String id) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public Text getInfo() { throw new UnsupportedOperationException(); }
}
