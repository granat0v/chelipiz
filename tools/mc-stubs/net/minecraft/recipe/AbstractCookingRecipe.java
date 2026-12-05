package net.minecraft.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.book.CookingRecipeCategory;
import net.minecraft.recipe.display.FurnaceRecipeDisplay;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.display.SlotDisplay;
import java.util.List;

public abstract class AbstractCookingRecipe extends SingleStackRecipe {
	private CookingRecipeCategory category;
	private float experience;
	private int cookingTime;
	public AbstractCookingRecipe(String group, CookingRecipeCategory category, Ingredient ingredient, ItemStack result, float experience, int cookingTime) { throw new UnsupportedOperationException(); }
	public abstract RecipeSerializer<? extends AbstractCookingRecipe> getSerializer();
	public abstract RecipeType<? extends AbstractCookingRecipe> getType();
	public float getExperience() { throw new UnsupportedOperationException(); }
	public int getCookingTime() { throw new UnsupportedOperationException(); }
	public CookingRecipeCategory getCategory() { throw new UnsupportedOperationException(); }
	protected abstract Item getCookerItem();
	public List<RecipeDisplay> getDisplays() { throw new UnsupportedOperationException(); }
	public interface RecipeFactory<T> {
		T create(String group, CookingRecipeCategory category, Ingredient ingredient, ItemStack result, float experience, int cookingTime);
	}
	public static class Serializer<T> implements RecipeSerializer<T> {
		private MapCodec<T> codec;
		private PacketCodec<RegistryByteBuf, T> packetCodec;
		public Serializer(AbstractCookingRecipe.RecipeFactory<T> factory, int defaultCookingTime) { throw new UnsupportedOperationException(); }
		public MapCodec<T> codec() { throw new UnsupportedOperationException(); }
		public PacketCodec<RegistryByteBuf, T> packetCodec() { throw new UnsupportedOperationException(); }
		public Serializer() {}
	}
	public AbstractCookingRecipe() {}
}
