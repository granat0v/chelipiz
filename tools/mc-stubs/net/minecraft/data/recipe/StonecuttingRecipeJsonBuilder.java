package net.minecraft.data.recipe;

import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.advancement.AdvancementRequirements;
import net.minecraft.advancement.AdvancementRewards;
import net.minecraft.advancement.criterion.RecipeUnlockedCriterion;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.SingleStackRecipe;
import net.minecraft.recipe.StonecuttingRecipe;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKey;
import org.jspecify.annotations.Nullable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class StonecuttingRecipeJsonBuilder implements CraftingRecipeJsonBuilder {
	private RecipeCategory category;
	private Item output;
	private Ingredient input;
	private int count;
	private Map<String, AdvancementCriterion<?>> criteria;
	private String group;
	private SingleStackRecipe.RecipeFactory<?> recipeFactory;
	public StonecuttingRecipeJsonBuilder(RecipeCategory category, SingleStackRecipe.RecipeFactory<?> recipeFactory, Ingredient input, ItemConvertible output, int count) { throw new UnsupportedOperationException(); }
	public static StonecuttingRecipeJsonBuilder createStonecutting(Ingredient input, RecipeCategory category, ItemConvertible output) { throw new UnsupportedOperationException(); }
	public static StonecuttingRecipeJsonBuilder createStonecutting(Ingredient input, RecipeCategory category, ItemConvertible output, int count) { throw new UnsupportedOperationException(); }
	public StonecuttingRecipeJsonBuilder criterion(String string, AdvancementCriterion<?> advancementCriterion) { throw new UnsupportedOperationException(); }
	public StonecuttingRecipeJsonBuilder group(String string) { throw new UnsupportedOperationException(); }
	public Item getOutputItem() { throw new UnsupportedOperationException(); }
	public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	private void validate(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public StonecuttingRecipeJsonBuilder() {}
}
