package net.minecraft.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.recipe.book.CraftingRecipeCategory;

public abstract class SpecialCraftingRecipe implements CraftingRecipe {
	private CraftingRecipeCategory category;
	public SpecialCraftingRecipe(CraftingRecipeCategory category) { throw new UnsupportedOperationException(); }
	public boolean isIgnoredInRecipeBook() { throw new UnsupportedOperationException(); }
	public CraftingRecipeCategory getCategory() { throw new UnsupportedOperationException(); }
	public IngredientPlacement getIngredientPlacement() { throw new UnsupportedOperationException(); }
	public abstract RecipeSerializer<? extends SpecialCraftingRecipe> getSerializer();
	public static class SpecialRecipeSerializer<T> implements RecipeSerializer<T> {
		private MapCodec<T> codec;
		private PacketCodec<RegistryByteBuf, T> packetCodec;
		public SpecialRecipeSerializer(SpecialRecipeSerializer.Factory<T> factory) { throw new UnsupportedOperationException(); }
		public MapCodec<T> codec() { throw new UnsupportedOperationException(); }
		public PacketCodec<RegistryByteBuf, T> packetCodec() { throw new UnsupportedOperationException(); }
		public interface Factory<T> {
			T create(CraftingRecipeCategory category);
		}
		public SpecialRecipeSerializer() {}
	}
	public SpecialCraftingRecipe() {}
}
