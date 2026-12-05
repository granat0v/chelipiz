package net.minecraft.recipe;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.CookingRecipeCategory;
import net.minecraft.recipe.book.RecipeBookCategories;
import net.minecraft.recipe.book.RecipeBookCategory;

public class CampfireCookingRecipe extends AbstractCookingRecipe {
	public CampfireCookingRecipe(String group, CookingRecipeCategory category, Ingredient ingredient, ItemStack result, float experience, int cookingTime) { throw new UnsupportedOperationException(); }
	protected Item getCookerItem() { throw new UnsupportedOperationException(); }
	public RecipeSerializer<CampfireCookingRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public RecipeType<CampfireCookingRecipe> getType() { throw new UnsupportedOperationException(); }
	public RecipeBookCategory getRecipeBookCategory() { throw new UnsupportedOperationException(); }
	public CampfireCookingRecipe() {}
}
