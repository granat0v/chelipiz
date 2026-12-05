package net.minecraft.recipe;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.chars.CharArraySet;
import it.unimi.dsi.fastutil.chars.CharSet;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public final class RawShapedRecipe {
	private static int MAX_GRID_SIZE;
	public static char SPACE;
	public static MapCodec<RawShapedRecipe> CODEC;
	public static PacketCodec<RegistryByteBuf, RawShapedRecipe> PACKET_CODEC;
	private int width;
	private int height;
	private List<Optional<Ingredient>> ingredients;
	private Optional<RawShapedRecipe.Data> data;
	private int ingredientCount;
	private boolean symmetrical;
	public RawShapedRecipe(int width, int height, List<Optional<Ingredient>> ingredients, Optional<RawShapedRecipe.Data> data) { throw new UnsupportedOperationException(); }
	private static RawShapedRecipe create(Integer width, Integer height, List<Optional<Ingredient>> ingredients) { throw new UnsupportedOperationException(); }
	public static RawShapedRecipe create(Map<Character, Ingredient> key, String... pattern) { throw new UnsupportedOperationException(); }
	public static RawShapedRecipe create(Map<Character, Ingredient> key, List<String> pattern) { throw new UnsupportedOperationException(); }
	private static DataResult<RawShapedRecipe> fromData(RawShapedRecipe.Data data) { throw new UnsupportedOperationException(); }
	static String[] removePadding(List<String> pattern) { throw new UnsupportedOperationException(); }
	private static int findFirstSymbol(String line) { throw new UnsupportedOperationException(); }
	private static int findLastSymbol(String line) { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	private boolean matches(CraftingRecipeInput input, boolean mirrored) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public List<Optional<Ingredient>> getIngredients() { throw new UnsupportedOperationException(); }
	public record Data(Map<Character, Ingredient> key, List<String> pattern) {
		private static Codec<List<String>> PATTERN_CODEC;
		private static Codec<Character> KEY_ENTRY_CODEC;
		public static MapCodec<RawShapedRecipe.Data> CODEC;
	}
	public RawShapedRecipe() {}
}
