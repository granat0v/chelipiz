package net.minecraft.recipe;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeBookCategories;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.display.SlotDisplay;
import net.minecraft.recipe.display.StonecutterRecipeDisplay;
import java.util.List;

public class StonecuttingRecipe extends SingleStackRecipe {
	public StonecuttingRecipe(String group, Ingredient ingredient, ItemStack result) { throw new UnsupportedOperationException(); }
	public RecipeType<StonecuttingRecipe> getType() { throw new UnsupportedOperationException(); }
	public RecipeSerializer<StonecuttingRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public List<RecipeDisplay> getDisplays() { throw new UnsupportedOperationException(); }
	public SlotDisplay createResultDisplay() { throw new UnsupportedOperationException(); }
	public RecipeBookCategory getRecipeBookCategory() { throw new UnsupportedOperationException(); }
	public StonecuttingRecipe() {}
}
