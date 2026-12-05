package net.minecraft.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.recipe.display.SlotDisplay;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class TransmuteRecipe implements CraftingRecipe {
	public String group;
	public CraftingRecipeCategory category;
	public Ingredient input;
	public Ingredient material;
	public TransmuteRecipeResult result;
	private IngredientPlacement ingredientPlacement;
	public TransmuteRecipe(String group, CraftingRecipeCategory category, Ingredient input, Ingredient material, TransmuteRecipeResult result) { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput craftingInput, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput craftingInput, RegistryWrapper.WrapperLookup wrapperLookup) { throw new UnsupportedOperationException(); }
	public List<RecipeDisplay> getDisplays() { throw new UnsupportedOperationException(); }
	public RecipeSerializer<TransmuteRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public String getGroup() { throw new UnsupportedOperationException(); }
	public IngredientPlacement getIngredientPlacement() { throw new UnsupportedOperationException(); }
	public CraftingRecipeCategory getCategory() { throw new UnsupportedOperationException(); }
	public static class Serializer implements RecipeSerializer<TransmuteRecipe> {
		private static MapCodec<TransmuteRecipe> CODEC;
		public static PacketCodec<RegistryByteBuf, TransmuteRecipe> PACKET_CODEC;
		public MapCodec<TransmuteRecipe> codec() { throw new UnsupportedOperationException(); }
		public PacketCodec<RegistryByteBuf, TransmuteRecipe> packetCodec() { throw new UnsupportedOperationException(); }
	}
	public TransmuteRecipe() {}
}
