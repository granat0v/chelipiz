package net.minecraft.recipe;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.book.RecipeBookCategories;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.util.collection.DefaultedList;

public interface CraftingRecipe extends Recipe<CraftingRecipeInput> {
	default RecipeType<CraftingRecipe> getType() { throw new UnsupportedOperationException(); }
	RecipeSerializer<? extends CraftingRecipe> getSerializer();
	CraftingRecipeCategory getCategory();
	default DefaultedList<ItemStack> getRecipeRemainders(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	static DefaultedList<ItemStack> collectRecipeRemainders(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	default RecipeBookCategory getRecipeBookCategory() { throw new UnsupportedOperationException(); }
}
