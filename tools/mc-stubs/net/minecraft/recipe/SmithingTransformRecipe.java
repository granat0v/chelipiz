package net.minecraft.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.display.SlotDisplay;
import net.minecraft.recipe.display.SmithingRecipeDisplay;
import net.minecraft.recipe.input.SmithingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public class SmithingTransformRecipe implements SmithingRecipe {
	public Optional<Ingredient> template;
	public Ingredient base;
	public Optional<Ingredient> addition;
	public TransmuteRecipeResult result;
	private IngredientPlacement ingredientPlacement;
	public SmithingTransformRecipe(Optional<Ingredient> template, Ingredient base, Optional<Ingredient> addition, TransmuteRecipeResult result) { throw new UnsupportedOperationException(); }
	public ItemStack craft(SmithingRecipeInput input, RegistryWrapper.WrapperLookup wrapperLookup) { throw new UnsupportedOperationException(); }
	public Optional<Ingredient> template() { throw new UnsupportedOperationException(); }
	public Ingredient base() { throw new UnsupportedOperationException(); }
	public Optional<Ingredient> addition() { throw new UnsupportedOperationException(); }
	public RecipeSerializer<SmithingTransformRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public IngredientPlacement getIngredientPlacement() { throw new UnsupportedOperationException(); }
	public List<RecipeDisplay> getDisplays() { throw new UnsupportedOperationException(); }
	public static class Serializer implements RecipeSerializer<SmithingTransformRecipe> {
		private static MapCodec<SmithingTransformRecipe> CODEC;
		public static PacketCodec<RegistryByteBuf, SmithingTransformRecipe> PACKET_CODEC;
		public MapCodec<SmithingTransformRecipe> codec() { throw new UnsupportedOperationException(); }
		public PacketCodec<RegistryByteBuf, SmithingTransformRecipe> packetCodec() { throw new UnsupportedOperationException(); }
	}
	public SmithingTransformRecipe() {}
}
