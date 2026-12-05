package net.minecraft.recipe.book;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum CraftingRecipeCategory implements StringIdentifiable {
	BUILDING, REDSTONE, EQUIPMENT, MISC;
	CraftingRecipeCategory() {}
	public static Codec<CraftingRecipeCategory> CODEC;
	public static IntFunction<CraftingRecipeCategory> INDEX_TO_VALUE;
	public static PacketCodec<ByteBuf, CraftingRecipeCategory> PACKET_CODEC;
	private String id;
	private int index;
	CraftingRecipeCategory(String id, int index) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	private int getIndex() { throw new UnsupportedOperationException(); }
}
