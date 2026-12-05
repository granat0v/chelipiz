package net.minecraft.data.recipe;

import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.advancement.AdvancementRequirements;
import net.minecraft.advancement.AdvancementRewards;
import net.minecraft.advancement.criterion.RecipeUnlockedCriterion;
import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.SmithingTrimRecipe;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.LinkedHashMap;
import java.util.Map;

public class SmithingTrimRecipeJsonBuilder {
	private RecipeCategory category;
	private Ingredient template;
	private Ingredient base;
	private Ingredient addition;
	private RegistryEntry<ArmorTrimPattern> pattern;
	private Map<String, AdvancementCriterion<?>> criteria;
	public SmithingTrimRecipeJsonBuilder(RecipeCategory category, Ingredient template, Ingredient base, Ingredient addition, RegistryEntry<ArmorTrimPattern> pattern) { throw new UnsupportedOperationException(); }
	public static SmithingTrimRecipeJsonBuilder create(Ingredient template, Ingredient base, Ingredient addition, RegistryEntry<ArmorTrimPattern> pattern, RecipeCategory category) { throw new UnsupportedOperationException(); }
	public SmithingTrimRecipeJsonBuilder criterion(String name, AdvancementCriterion<?> criterion) { throw new UnsupportedOperationException(); }
	public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	private void validate(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public SmithingTrimRecipeJsonBuilder() {}
}
