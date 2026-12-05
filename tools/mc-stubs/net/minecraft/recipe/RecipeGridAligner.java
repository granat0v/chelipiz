package net.minecraft.recipe;

import net.minecraft.util.math.MathHelper;
import java.util.Iterator;

public interface RecipeGridAligner {
	static <T>void alignRecipeToGrid(int width, int height, Recipe<?> recipe, Iterable<T> slots, RecipeGridAligner.Filler<T> filler) { throw new UnsupportedOperationException(); }
	static <T>void alignRecipeToGrid(int gridWidth, int gridHeight, int recipeWidth, int recipeHeight, Iterable<T> slots, RecipeGridAligner.Filler<T> filler) { throw new UnsupportedOperationException(); }
	interface Filler<T> {
		void addItemToSlot(T slot, int index, int x, int y);
	}
}
