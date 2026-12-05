package net.minecraft.recipe;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapPostProcessingComponent;
import net.minecraft.item.FilledMapItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapState;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;
import java.util.Map;

public class MapExtendingRecipe extends ShapedRecipe {
	public MapExtendingRecipe(CraftingRecipeCategory category) { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	private static ItemStack findFilledMap(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	public boolean isIgnoredInRecipeBook() { throw new UnsupportedOperationException(); }
	public RecipeSerializer<MapExtendingRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public MapExtendingRecipe() {}
}
