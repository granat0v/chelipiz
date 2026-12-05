package net.minecraft.recipe;

import net.minecraft.item.ItemStack;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.collection.DefaultedList;
import org.jspecify.annotations.Nullable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Optional;

public class RecipeCache {
	private RecipeCache.CachedRecipe[] cache;
	private WeakReference< ServerRecipeManager> recipeManagerRef;
	public RecipeCache(int size) { throw new UnsupportedOperationException(); }
	public Optional<RecipeEntry<CraftingRecipe>> getRecipe(ServerWorld world, CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	private void validateRecipeManager(ServerWorld world) { throw new UnsupportedOperationException(); }
	private Optional<RecipeEntry<CraftingRecipe>> getAndCacheRecipe(CraftingRecipeInput input, ServerWorld world) { throw new UnsupportedOperationException(); }
	private void sendToFront(int index) { throw new UnsupportedOperationException(); }
	private void cache(CraftingRecipeInput input, RecipeEntry<CraftingRecipe> recipe) { throw new UnsupportedOperationException(); }
	record CachedRecipe(DefaultedList<ItemStack> key, int width, int height, RecipeEntry<CraftingRecipe> value) {
		public boolean matches(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	}
	public RecipeCache() {}
}
