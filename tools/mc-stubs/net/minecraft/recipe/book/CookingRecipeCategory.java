package net.minecraft.recipe.book;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum CookingRecipeCategory implements StringIdentifiable {
	FOOD, BLOCKS, MISC;
	CookingRecipeCategory() {}
	private static IntFunction<CookingRecipeCategory> BY_ID;
	public static Codec<CookingRecipeCategory> CODEC;
	public static PacketCodec<ByteBuf, CookingRecipeCategory> PACKET_CODEC;
	private int id;
	private String name;
	CookingRecipeCategory(int id, String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
