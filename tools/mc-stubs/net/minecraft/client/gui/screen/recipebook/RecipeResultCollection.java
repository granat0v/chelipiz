package net.minecraft.client.gui.screen.recipebook;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.recipe.NetworkRecipeId;
import net.minecraft.recipe.RecipeDisplayEntry;
import net.minecraft.recipe.RecipeFinder;
import net.minecraft.recipe.display.RecipeDisplay;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public class RecipeResultCollection {
	public static RecipeResultCollection EMPTY;
	private List<RecipeDisplayEntry> entries;
	private Set<NetworkRecipeId> craftableRecipes;
	private Set<NetworkRecipeId> displayableRecipes;
	public RecipeResultCollection(List<RecipeDisplayEntry> entries) { throw new UnsupportedOperationException(); }
	public void populateRecipes(RecipeFinder finder, Predicate<RecipeDisplay> displayablePredicate) { throw new UnsupportedOperationException(); }
	public boolean isCraftable(NetworkRecipeId recipeId) { throw new UnsupportedOperationException(); }
	public boolean hasCraftableRecipes() { throw new UnsupportedOperationException(); }
	public boolean hasDisplayableRecipes() { throw new UnsupportedOperationException(); }
	public List<RecipeDisplayEntry> getAllRecipes() { throw new UnsupportedOperationException(); }
	public List<RecipeDisplayEntry> filter(RecipeResultCollection.RecipeFilterMode filterMode) { throw new UnsupportedOperationException(); }
	public enum RecipeFilterMode {
		ANY, CRAFTABLE, NOT_CRAFTABLE;
	}
	public RecipeResultCollection() {}
}
