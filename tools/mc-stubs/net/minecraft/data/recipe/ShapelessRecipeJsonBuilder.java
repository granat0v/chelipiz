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
import net.minecraft.recipe.ShapelessRecipe;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.TagKey;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class ShapelessRecipeJsonBuilder implements CraftingRecipeJsonBuilder {
	private RegistryEntryLookup<Item> registryLookup;
	private RecipeCategory category;
	private ItemStack output;
	private List<Ingredient> inputs;
	private Map<String, AdvancementCriterion<?>> criteria;
	private String group;
	public ShapelessRecipeJsonBuilder(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemStack output) { throw new UnsupportedOperationException(); }
	public static ShapelessRecipeJsonBuilder create(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemStack output) { throw new UnsupportedOperationException(); }
	public static ShapelessRecipeJsonBuilder create(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemConvertible output) { throw new UnsupportedOperationException(); }
	public static ShapelessRecipeJsonBuilder create(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemConvertible output, int count) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder input(TagKey<Item> tag) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder input(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder input(ItemConvertible item, int amount) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder input(Ingredient ingredient) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder input(Ingredient ingredient, int amount) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder criterion(String string, AdvancementCriterion<?> advancementCriterion) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder group(String string) { throw new UnsupportedOperationException(); }
	public Item getOutputItem() { throw new UnsupportedOperationException(); }
	public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	private void validate(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder() {}
}
