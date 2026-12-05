package net.minecraft.data.recipe;

import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.advancement.AdvancementRequirements;
import net.minecraft.advancement.AdvancementRewards;
import net.minecraft.advancement.criterion.RecipeUnlockedCriterion;
import net.minecraft.item.Item;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.SmithingTransformRecipe;
import net.minecraft.recipe.TransmuteRecipeResult;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class SmithingTransformRecipeJsonBuilder {
	private Ingredient template;
	private Ingredient base;
	private Ingredient addition;
	private RecipeCategory category;
	private Item result;
	private Map<String, AdvancementCriterion<?>> criteria;
	public SmithingTransformRecipeJsonBuilder(Ingredient template, Ingredient base, Ingredient addition, RecipeCategory category, Item result) { throw new UnsupportedOperationException(); }
	public static SmithingTransformRecipeJsonBuilder create(Ingredient template, Ingredient base, Ingredient addition, RecipeCategory category, Item result) { throw new UnsupportedOperationException(); }
	public SmithingTransformRecipeJsonBuilder criterion(String name, AdvancementCriterion<?> criterion) { throw new UnsupportedOperationException(); }
	public void offerTo(RecipeExporter exporter, String recipeId) { throw new UnsupportedOperationException(); }
	public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	private void validate(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public SmithingTransformRecipeJsonBuilder() {}
}
