package net.minecraft.recipe;

import net.minecraft.recipe.book.RecipeBookCategories;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.input.SmithingRecipeInput;
import net.minecraft.world.World;
import java.util.Optional;

public interface SmithingRecipe extends Recipe<SmithingRecipeInput> {
	default RecipeType<SmithingRecipe> getType() { throw new UnsupportedOperationException(); }
	RecipeSerializer<? extends SmithingRecipe> getSerializer();
	default boolean matches(SmithingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	Optional<Ingredient> template();
	Ingredient base();
	Optional<Ingredient> addition();
	default RecipeBookCategory getRecipeBookCategory() { throw new UnsupportedOperationException(); }
}
