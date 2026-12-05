package net.minecraft.client.recipebook;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.recipe.RecipePropertySet;
import net.minecraft.recipe.StonecuttingRecipe;
import net.minecraft.recipe.display.CuttingRecipeDisplay;
import net.minecraft.registry.RegistryKey;
import java.util.Map;

public class ClientRecipeManager implements RecipeManager {
	private Map<RegistryKey<RecipePropertySet>, RecipePropertySet> propertySets;
	private CuttingRecipeDisplay.Grouping<StonecuttingRecipe> recipes;
	public ClientRecipeManager(Map<RegistryKey<RecipePropertySet>, RecipePropertySet> propertySets, CuttingRecipeDisplay.Grouping<StonecuttingRecipe> recipes) { throw new UnsupportedOperationException(); }
	public RecipePropertySet getPropertySet(RegistryKey<RecipePropertySet> key) { throw new UnsupportedOperationException(); }
	public CuttingRecipeDisplay.Grouping<StonecuttingRecipe> getStonecutterRecipes() { throw new UnsupportedOperationException(); }
	public ClientRecipeManager() {}
}
