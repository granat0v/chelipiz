package net.minecraft.util;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.block.MapColor;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.ColorHelper;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntFunction;
import java.util.stream.Collectors;

public enum DyeColor implements StringIdentifiable {
	WHITE, ORANGE, MAGENTA, LIGHT_BLUE, YELLOW, LIME, PINK, GRAY, LIGHT_GRAY, CYAN, PURPLE, BLUE, BROWN, GREEN, RED, BLACK;
	DyeColor() {}
	private static IntFunction<DyeColor> INDEX_MAPPER;
	private static Int2ObjectOpenHashMap<DyeColor> BY_FIREWORK_COLOR;
	public static StringIdentifiable.EnumCodec<DyeColor> CODEC;
	public static PacketCodec<ByteBuf, DyeColor> PACKET_CODEC;
	public static Codec<DyeColor> INDEX_CODEC;
	private int index;
	private String id;
	private MapColor mapColor;
	private int entityColor;
	private int fireworkColor;
	private int signColor;
	DyeColor(int index, String id, int entityColor, MapColor mapColor, int fireworkColor, int signColor) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public String getId() { throw new UnsupportedOperationException(); }
	public int getEntityColor() { throw new UnsupportedOperationException(); }
	public MapColor getMapColor() { throw new UnsupportedOperationException(); }
	public int getFireworkColor() { throw new UnsupportedOperationException(); }
	public int getSignColor() { throw new UnsupportedOperationException(); }
	public static DyeColor byIndex(int index) { throw new UnsupportedOperationException(); }
	public static DyeColor byId(String id, DyeColor fallback) { throw new UnsupportedOperationException(); }
	public static DyeColor byFireworkColor(int color) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public static DyeColor mixColors(ServerWorld world, DyeColor first, DyeColor second) { throw new UnsupportedOperationException(); }
	private static CraftingRecipeInput createColorMixingRecipeInput(DyeColor first, DyeColor second) { throw new UnsupportedOperationException(); }
}
