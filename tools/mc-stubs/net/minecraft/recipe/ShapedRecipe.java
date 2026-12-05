package net.minecraft.recipe;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.display.ShapedCraftingRecipeDisplay;
import net.minecraft.recipe.display.SlotDisplay;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public class ShapedRecipe implements CraftingRecipe {
	public RawShapedRecipe raw;
	public ItemStack result;
	public String group;
	public CraftingRecipeCategory category;
	public boolean showNotification;
	private IngredientPlacement ingredientPlacement;
	public ShapedRecipe(String group, CraftingRecipeCategory category, RawShapedRecipe raw, ItemStack result, boolean showNotification) { throw new UnsupportedOperationException(); }
	public ShapedRecipe(String group, CraftingRecipeCategory category, RawShapedRecipe raw, ItemStack result) { throw new UnsupportedOperationException(); }
	public RecipeSerializer<? extends ShapedRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public String getGroup() { throw new UnsupportedOperationException(); }
	public CraftingRecipeCategory getCategory() { throw new UnsupportedOperationException(); }
	public List<Optional<Ingredient>> getIngredients() { throw new UnsupportedOperationException(); }
	public IngredientPlacement getIngredientPlacement() { throw new UnsupportedOperationException(); }
	public boolean showNotification() { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public List<RecipeDisplay> getDisplays() { throw new UnsupportedOperationException(); }
	public static class Serializer implements RecipeSerializer<ShapedRecipe> {
		public static MapCodec<ShapedRecipe> CODEC;
		public static PacketCodec<RegistryByteBuf, ShapedRecipe> PACKET_CODEC;
		public MapCodec<ShapedRecipe> codec() { throw new UnsupportedOperationException(); }
		public PacketCodec<RegistryByteBuf, ShapedRecipe> packetCodec() { throw new UnsupportedOperationException(); }
		private static ShapedRecipe read(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		private static void write(RegistryByteBuf buf, ShapedRecipe recipe) { throw new UnsupportedOperationException(); }
	}
	public ShapedRecipe() {}
}
