package net.minecraft.client.recipebook;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.recipe.book.RecipeBookCategories;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.book.RecipeBookGroup;
import java.util.List;

public enum RecipeBookType implements RecipeBookGroup {
	CRAFTING, FURNACE, BLAST_FURNACE, SMOKER;
	RecipeBookType() {}
	private List<RecipeBookCategory> categories;
	RecipeBookType(RecipeBookCategory... categories) { throw new UnsupportedOperationException(); }
	public List<RecipeBookCategory> getCategories() { throw new UnsupportedOperationException(); }
}
