package net.minecraft.data.recipe;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.advancement.AdvancementRequirements;
import net.minecraft.advancement.AdvancementRewards;
import net.minecraft.advancement.criterion.RecipeUnlockedCriterion;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RawShapedRecipe;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.ShapedRecipe;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.TagKey;
import org.jspecify.annotations.Nullable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ShapedRecipeJsonBuilder implements CraftingRecipeJsonBuilder {
	private RegistryEntryLookup<Item> registryLookup;
	private RecipeCategory category;
	private Item output;
	private int count;
	private List<String> pattern;
	private Map<Character, Ingredient> inputs;
	private Map<String, AdvancementCriterion<?>> criteria;
	private String group;
	private boolean showNotification;
	public ShapedRecipeJsonBuilder(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemConvertible output, int count) { throw new UnsupportedOperationException(); }
	public static ShapedRecipeJsonBuilder create(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemConvertible output) { throw new UnsupportedOperationException(); }
	public static ShapedRecipeJsonBuilder create(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemConvertible output, int count) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder input(Character c, TagKey<Item> tag) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder input(Character c, ItemConvertible item) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder input(Character c, Ingredient ingredient) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder pattern(String patternStr) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder criterion(String string, AdvancementCriterion<?> advancementCriterion) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder group(String string) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder showNotification(boolean showNotification) { throw new UnsupportedOperationException(); }
	public Item getOutputItem() { throw new UnsupportedOperationException(); }
	public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	private RawShapedRecipe validate(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder() {}
}
