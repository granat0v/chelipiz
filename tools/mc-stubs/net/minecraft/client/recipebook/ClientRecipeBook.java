package net.minecraft.client.recipebook;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.common.collect.Table;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.recipebook.RecipeResultCollection;
import net.minecraft.recipe.NetworkRecipeId;
import net.minecraft.recipe.RecipeDisplayEntry;
import net.minecraft.recipe.book.RecipeBook;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.book.RecipeBookGroup;
import java.util.*;

public class ClientRecipeBook extends RecipeBook {
	private Map<NetworkRecipeId, RecipeDisplayEntry> recipes;
	private Set<NetworkRecipeId> highlightedRecipes;
	private Map<RecipeBookGroup, List<RecipeResultCollection>> resultsByCategory;
	private List<RecipeResultCollection> orderedResults;
	public void add(RecipeDisplayEntry entry) { throw new UnsupportedOperationException(); }
	public void remove(NetworkRecipeId recipeId) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public boolean isHighlighted(NetworkRecipeId recipeId) { throw new UnsupportedOperationException(); }
	public void unmarkHighlighted(NetworkRecipeId recipeId) { throw new UnsupportedOperationException(); }
	public void markHighlighted(NetworkRecipeId recipeId) { throw new UnsupportedOperationException(); }
	public void refresh() { throw new UnsupportedOperationException(); }
	private static Map<RecipeBookCategory, List<List<RecipeDisplayEntry>>> toGroupedMap(Iterable<RecipeDisplayEntry> recipes) { throw new UnsupportedOperationException(); }
	public List<RecipeResultCollection> getOrderedResults() { throw new UnsupportedOperationException(); }
	public List<RecipeResultCollection> getResultsForCategory(RecipeBookGroup category) { throw new UnsupportedOperationException(); }
}
