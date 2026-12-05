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

public class ShapelessRecipe implements CraftingRecipe {
	public String group;
	public CraftingRecipeCategory category;
	public ItemStack result;
	public List<Ingredient> ingredients;
	private IngredientPlacement ingredientPlacement;
	public ShapelessRecipe(String group, CraftingRecipeCategory category, ItemStack result, List<Ingredient> ingredients) { throw new UnsupportedOperationException(); }
	public RecipeSerializer<ShapelessRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public String getGroup() { throw new UnsupportedOperationException(); }
	public CraftingRecipeCategory getCategory() { throw new UnsupportedOperationException(); }
	public IngredientPlacement getIngredientPlacement() { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public List<RecipeDisplay> getDisplays() { throw new UnsupportedOperationException(); }
	public static class Serializer implements RecipeSerializer<ShapelessRecipe> {
		private static MapCodec<ShapelessRecipe> CODEC;
		public static PacketCodec<RegistryByteBuf, ShapelessRecipe> PACKET_CODEC;
		public MapCodec<ShapelessRecipe> codec() { throw new UnsupportedOperationException(); }
		public PacketCodec<RegistryByteBuf, ShapelessRecipe> packetCodec() { throw new UnsupportedOperationException(); }
	}
	public ShapelessRecipe() {}
}
