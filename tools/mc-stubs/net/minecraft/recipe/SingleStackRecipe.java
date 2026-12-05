package net.minecraft.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public abstract class SingleStackRecipe implements Recipe<SingleStackRecipeInput> {
	private Ingredient ingredient;
	private ItemStack result;
	private String group;
	private IngredientPlacement ingredientPlacement;
	public SingleStackRecipe(String group, Ingredient ingredient, ItemStack result) { throw new UnsupportedOperationException(); }
	public abstract RecipeSerializer<? extends SingleStackRecipe> getSerializer();
	public abstract RecipeType<? extends SingleStackRecipe> getType();
	public boolean matches(SingleStackRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public String getGroup() { throw new UnsupportedOperationException(); }
	public Ingredient ingredient() { throw new UnsupportedOperationException(); }
	protected ItemStack result() { throw new UnsupportedOperationException(); }
	public IngredientPlacement getIngredientPlacement() { throw new UnsupportedOperationException(); }
	public ItemStack craft(SingleStackRecipeInput input, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public interface RecipeFactory<T> {
		T create(String group, Ingredient ingredient, ItemStack result);
	}
	public static class Serializer<T> implements RecipeSerializer<T> {
		private MapCodec<T> codec;
		private PacketCodec<RegistryByteBuf, T> packetCodec;
		public Serializer(SingleStackRecipe.RecipeFactory<T> recipeFactory) { throw new UnsupportedOperationException(); }
		public MapCodec<T> codec() { throw new UnsupportedOperationException(); }
		public PacketCodec<RegistryByteBuf, T> packetCodec() { throw new UnsupportedOperationException(); }
		public Serializer() {}
	}
	public SingleStackRecipe() {}
}
