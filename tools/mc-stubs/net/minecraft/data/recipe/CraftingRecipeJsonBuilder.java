package net.minecraft.data.recipe;

import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public interface CraftingRecipeJsonBuilder {
	public static final Identifier ROOT = null;
	CraftingRecipeJsonBuilder criterion(String name, AdvancementCriterion<?> criterion);
	CraftingRecipeJsonBuilder group(String group);
	Item getOutputItem();
	void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey);
	default void offerTo(RecipeExporter exporter) { throw new UnsupportedOperationException(); }
	default void offerTo(RecipeExporter exporter, String recipePath) { throw new UnsupportedOperationException(); }
	static Identifier getItemId(ItemConvertible item) { throw new UnsupportedOperationException(); }
	static CraftingRecipeCategory toCraftingCategory(RecipeCategory category) { throw new UnsupportedOperationException(); }
}
