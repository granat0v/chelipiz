package net.minecraft.world;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import org.jspecify.annotations.Nullable;
import java.util.function.IntFunction;

public enum Difficulty implements StringIdentifiable {
	PEACEFUL, EASY, NORMAL, HARD;
	Difficulty() {}
	public static StringIdentifiable.EnumCodec<Difficulty> CODEC;
	private static IntFunction<Difficulty> BY_ID;
	public static PacketCodec<ByteBuf, Difficulty> PACKET_CODEC;
	private int id;
	private String name;
	Difficulty(int id, String name) { throw new UnsupportedOperationException(); }
	public int getId() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public Text getTranslatableName() { throw new UnsupportedOperationException(); }
	public Text getInfo() { throw new UnsupportedOperationException(); }
	public static Difficulty byId(int id) { throw new UnsupportedOperationException(); }
	public static Difficulty byName(String name) { throw new UnsupportedOperationException(); }
}
