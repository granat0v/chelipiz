package net.minecraft.recipe;

import com.google.common.annotations.VisibleForTesting;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.fabricmc.fabric.api.recipe.v1.FabricServerRecipeManager;
import net.minecraft.recipe.display.CuttingRecipeDisplay;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.input.RecipeInput;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.resource.JsonDataLoader;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SinglePreparationResourceReloader;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class ServerRecipeManager extends SinglePreparationResourceReloader<PreparedRecipes> implements RecipeManager, FabricServerRecipeManager {
	private static Logger LOGGER;
	private static Map<RegistryKey<RecipePropertySet>, SoleIngredientGetter> SOLE_INGREDIENT_GETTERS;
	private static ResourceFinder FINDER;
	private RegistryWrapper.WrapperLookup registries;
	private PreparedRecipes preparedRecipes;
	private Map<RegistryKey<RecipePropertySet>, RecipePropertySet> propertySets;
	private CuttingRecipeDisplay.Grouping<StonecuttingRecipe> stonecutterRecipes;
	private List<ServerRecipe> recipes;
	private Map<RegistryKey<Recipe<?>>, List<ServerRecipe>> recipesByKey;
	public ServerRecipeManager(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	protected PreparedRecipes prepare(ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	protected void apply(PreparedRecipes preparedRecipes, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	public void initialize(FeatureSet features) { throw new UnsupportedOperationException(); }
	static List<Ingredient> filterIngredients(FeatureSet features, List<Ingredient> ingredients) { throw new UnsupportedOperationException(); }
	private static boolean isEnabled(FeatureSet features, Ingredient ingredient) { throw new UnsupportedOperationException(); }
	public <I extends RecipeInput, T extends Recipe<I>>Optional<RecipeEntry<T>> getFirstMatch(RecipeType<T> type, I input, World world, RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public <I extends RecipeInput, T extends Recipe<I>>Optional<RecipeEntry<T>> getFirstMatch(RecipeType<T> type, I input, World world, RecipeEntry<T> recipe) { throw new UnsupportedOperationException(); }
	public <I extends RecipeInput, T extends Recipe<I>>Optional<RecipeEntry<T>> getFirstMatch(RecipeType<T> type, I input, World world) { throw new UnsupportedOperationException(); }
	public Optional<RecipeEntry<?>> get(RegistryKey<Recipe<?>> key) { throw new UnsupportedOperationException(); }
	private <T extends Recipe<?>>RecipeEntry<T> get(RecipeType<T> type, RegistryKey<Recipe<?>> key) { throw new UnsupportedOperationException(); }
	public Map<RegistryKey<RecipePropertySet>, RecipePropertySet> getPropertySets() { throw new UnsupportedOperationException(); }
	public CuttingRecipeDisplay.Grouping<StonecuttingRecipe> getStonecutterRecipeForSync() { throw new UnsupportedOperationException(); }
	public RecipePropertySet getPropertySet(RegistryKey<RecipePropertySet> key) { throw new UnsupportedOperationException(); }
	public CuttingRecipeDisplay.Grouping<StonecuttingRecipe> getStonecutterRecipes() { throw new UnsupportedOperationException(); }
	public Collection<RecipeEntry<?>> values() { throw new UnsupportedOperationException(); }
	public ServerRecipe get(NetworkRecipeId id) { throw new UnsupportedOperationException(); }
	public void forEachRecipeDisplay(RegistryKey<Recipe<?>> key, Consumer<RecipeDisplayEntry> action) { throw new UnsupportedOperationException(); }
	protected static RecipeEntry<?> deserialize(RegistryKey<Recipe<?>> key, JsonObject json, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static <I extends RecipeInput, T extends Recipe<I>>MatchGetter<I, T> createCachedMatchGetter(RecipeType<T> type) { throw new UnsupportedOperationException(); }
	private static List<ServerRecipe> collectServerRecipes(Iterable<RecipeEntry<?>> recipeEntries, FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	private static SoleIngredientGetter cookingIngredientGetter(RecipeType<? extends SingleStackRecipe> expectedType) { throw new UnsupportedOperationException(); }
	public interface MatchGetter<I, T> {
		Optional<RecipeEntry<T>> getFirstMatch(I input, ServerWorld world);
	}
	public static class PropertySetBuilder implements Consumer<Recipe<?>> {
		public RegistryKey<RecipePropertySet> propertySetKey;
		private SoleIngredientGetter ingredientGetter;
		private List<Ingredient> ingredients;
		public PropertySetBuilder(RegistryKey<RecipePropertySet> propertySetKey, SoleIngredientGetter ingredientGetter) { throw new UnsupportedOperationException(); }
		public void accept(Recipe<?> recipe) { throw new UnsupportedOperationException(); }
		public RecipePropertySet build(FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
		public PropertySetBuilder() {}
	}
	public record ServerRecipe(RecipeDisplayEntry display, RecipeEntry<?> parent) {
	}
	public interface SoleIngredientGetter {
		Optional<Ingredient> apply(Recipe<?> recipe);
	}
	public ServerRecipeManager() {}
}
