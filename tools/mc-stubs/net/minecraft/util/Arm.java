package net.minecraft.util;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum Arm implements StringIdentifiable {
	LEFT, RIGHT;
	Arm() {}
	public static Codec<Arm> CODEC;
	private static IntFunction<Arm> BY_ID;
	public static PacketCodec<ByteBuf, Arm> PACKET_CODEC;
	private int id;
	private String name;
	private Text text;
	Arm(int id, String name, String translationKey) { throw new UnsupportedOperationException(); }
	public Arm getOpposite() { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
