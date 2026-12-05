package net.minecraft.item.consume;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum UseAction implements StringIdentifiable {
	NONE, EAT, DRINK, BLOCK, BOW, TRIDENT, CROSSBOW, SPYGLASS, TOOT_HORN, BRUSH, BUNDLE, SPEAR;
	UseAction() {}
	private static IntFunction<UseAction> BY_ID;
	public static Codec<UseAction> CODEC;
	public static PacketCodec<ByteBuf, UseAction> PACKET_CODEC;
	private int id;
	private String name;
	private boolean noOffset;
	UseAction(int id, String name) { throw new UnsupportedOperationException(); }
	UseAction(int id, String name, boolean noOffset) { throw new UnsupportedOperationException(); }
	public int getId() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public boolean hasNoOffset() { throw new UnsupportedOperationException(); }
}
