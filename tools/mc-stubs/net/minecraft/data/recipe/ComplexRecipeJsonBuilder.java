package net.minecraft.data.recipe;

import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import java.util.function.Function;

public class ComplexRecipeJsonBuilder {
	private Function<CraftingRecipeCategory, Recipe<?>> recipeFactory;
	public ComplexRecipeJsonBuilder(Function<CraftingRecipeCategory, Recipe<?>> recipeFactory) { throw new UnsupportedOperationException(); }
	public static ComplexRecipeJsonBuilder create(Function<CraftingRecipeCategory, Recipe<?>> recipeFactory) { throw new UnsupportedOperationException(); }
	public void offerTo(RecipeExporter exporter, String id) { throw new UnsupportedOperationException(); }
	public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public ComplexRecipeJsonBuilder() {}
}
