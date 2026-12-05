package net.minecraft.data.recipe;

import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.advancement.AdvancementRequirements;
import net.minecraft.advancement.AdvancementRewards;
import net.minecraft.advancement.criterion.RecipeUnlockedCriterion;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.*;
import net.minecraft.recipe.book.CookingRecipeCategory;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKey;
import org.jspecify.annotations.Nullable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class CookingRecipeJsonBuilder implements CraftingRecipeJsonBuilder {
	private RecipeCategory category;
	private CookingRecipeCategory cookingCategory;
	private Item output;
	private Ingredient input;
	private float experience;
	private int cookingTime;
	private Map<String, AdvancementCriterion<?>> criteria;
	private String group;
	private AbstractCookingRecipe.RecipeFactory<?> recipeFactory;
	public CookingRecipeJsonBuilder(RecipeCategory category, CookingRecipeCategory cookingCategory, ItemConvertible output, Ingredient input, float experience, int cookingTime, AbstractCookingRecipe.RecipeFactory<?> recipeFactory) { throw new UnsupportedOperationException(); }
	public static <T extends AbstractCookingRecipe>CookingRecipeJsonBuilder create(Ingredient input, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, RecipeSerializer<T> serializer, AbstractCookingRecipe.RecipeFactory<T> recipeFactory) { throw new UnsupportedOperationException(); }
	public static CookingRecipeJsonBuilder createCampfireCooking(Ingredient input, RecipeCategory category, ItemConvertible output, float experience, int cookingTime) { throw new UnsupportedOperationException(); }
	public static CookingRecipeJsonBuilder createBlasting(Ingredient input, RecipeCategory category, ItemConvertible output, float experience, int cookingTime) { throw new UnsupportedOperationException(); }
	public static CookingRecipeJsonBuilder createSmelting(Ingredient input, RecipeCategory category, ItemConvertible output, float experience, int cookingTime) { throw new UnsupportedOperationException(); }
	public static CookingRecipeJsonBuilder createSmoking(Ingredient input, RecipeCategory category, ItemConvertible output, float experience, int cookingTime) { throw new UnsupportedOperationException(); }
	public CookingRecipeJsonBuilder criterion(String string, AdvancementCriterion<?> advancementCriterion) { throw new UnsupportedOperationException(); }
	public CookingRecipeJsonBuilder group(String string) { throw new UnsupportedOperationException(); }
	public Item getOutputItem() { throw new UnsupportedOperationException(); }
	public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	private static CookingRecipeCategory getSmeltingRecipeCategory(ItemConvertible output) { throw new UnsupportedOperationException(); }
	private static CookingRecipeCategory getBlastingRecipeCategory(ItemConvertible output) { throw new UnsupportedOperationException(); }
	private static CookingRecipeCategory getCookingRecipeCategory(RecipeSerializer<? extends AbstractCookingRecipe> serializer, ItemConvertible output) { throw new UnsupportedOperationException(); }
	private void validate(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public CookingRecipeJsonBuilder() {}
}
