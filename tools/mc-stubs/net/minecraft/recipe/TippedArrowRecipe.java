package net.minecraft.recipe;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;

public class TippedArrowRecipe extends SpecialCraftingRecipe {
	private static int FULL_GRID_SIZE;
	private static int TIPPED_ARROW_OUTPUT_COUNT;
	private static int CENTER_COL;
	private static int CENTER_ROW;
	public TippedArrowRecipe(CraftingRecipeCategory category) { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup wrapperLookup) { throw new UnsupportedOperationException(); }
	public RecipeSerializer<TippedArrowRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public TippedArrowRecipe() {}
}
