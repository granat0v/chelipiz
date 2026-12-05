package net.minecraft.data.recipe;

import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.advancement.AdvancementRequirements;
import net.minecraft.advancement.AdvancementRewards;
import net.minecraft.advancement.criterion.RecipeUnlockedCriterion;
import net.minecraft.item.Item;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.TransmuteRecipe;
import net.minecraft.recipe.TransmuteRecipeResult;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import org.jspecify.annotations.Nullable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class TransmuteRecipeJsonBuilder implements CraftingRecipeJsonBuilder {
	private RecipeCategory category;
	private RegistryEntry<Item> result;
	private Ingredient input;
	private Ingredient material;
	private Map<String, AdvancementCriterion<?>> criteria;
	private String group;
	public TransmuteRecipeJsonBuilder(RecipeCategory category, RegistryEntry<Item> result, Ingredient input, Ingredient material) { throw new UnsupportedOperationException(); }
	public static TransmuteRecipeJsonBuilder create(RecipeCategory category, Ingredient input, Ingredient material, Item result) { throw new UnsupportedOperationException(); }
	public TransmuteRecipeJsonBuilder criterion(String string, AdvancementCriterion<?> advancementCriterion) { throw new UnsupportedOperationException(); }
	public TransmuteRecipeJsonBuilder group(String string) { throw new UnsupportedOperationException(); }
	public Item getOutputItem() { throw new UnsupportedOperationException(); }
	public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	private void validate(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public TransmuteRecipeJsonBuilder() {}
}
