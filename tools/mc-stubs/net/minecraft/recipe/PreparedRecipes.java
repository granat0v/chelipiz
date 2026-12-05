package net.minecraft.recipe;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.recipe.input.RecipeInput;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Stream;

public class PreparedRecipes {
	public static PreparedRecipes EMPTY;
	private Multimap<RecipeType<?>, RecipeEntry<?>> byType;
	private Map<RegistryKey<Recipe<?>>, RecipeEntry<?>> byKey;
	public PreparedRecipes(Multimap<RecipeType<?>, RecipeEntry<?>> byType, Map<RegistryKey<Recipe<?>>, RecipeEntry<?>> byKey) { throw new UnsupportedOperationException(); }
	public static PreparedRecipes of(Iterable<RecipeEntry<?>> recipes) { throw new UnsupportedOperationException(); }
	public <I extends RecipeInput, T extends Recipe<I>>Collection<RecipeEntry<T>> getAll(RecipeType<T> type) { throw new UnsupportedOperationException(); }
	public Collection<RecipeEntry<?>> recipes() { throw new UnsupportedOperationException(); }
	public RecipeEntry<?> get(RegistryKey<Recipe<?>> key) { throw new UnsupportedOperationException(); }
	public <I extends RecipeInput, T extends Recipe<I>>Stream<RecipeEntry<T>> find(RecipeType<T> type, I input, World world) { throw new UnsupportedOperationException(); }
	public PreparedRecipes() {}
}
