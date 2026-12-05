package net.minecraft.data.recipe;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.mojang.datafixers.util.Pair;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.advancement.criterion.EnterBlockCriterion;
import net.minecraft.advancement.criterion.ImpossibleCriterion;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.SuspiciousStewIngredient;
import net.minecraft.component.ComponentChanges;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.data.family.BlockFamilies;
import net.minecraft.data.family.BlockFamily;
import net.minecraft.item.*;
import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.recipe.*;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public abstract class RecipeGenerator {
	protected RegistryWrapper.WrapperLookup registries;
	private RegistryEntryLookup<Item> itemLookup;
	protected RecipeExporter exporter;
	private static Map<BlockFamily.Variant, RecipeGenerator.BlockFamilyRecipeFactory> VARIANT_FACTORIES;
	public RecipeGenerator(RegistryWrapper.WrapperLookup registries, RecipeExporter exporter) { throw new UnsupportedOperationException(); }
	public abstract void generate();
	public void generateFamilies(FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	public void offerSingleOutputShapelessRecipe(ItemConvertible output, ItemConvertible input, String group) { throw new UnsupportedOperationException(); }
	public void offerShapelessRecipe(ItemConvertible output, ItemConvertible input, String group, int outputCount) { throw new UnsupportedOperationException(); }
	public void offerSmelting(List<ItemConvertible> inputs, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, String group) { throw new UnsupportedOperationException(); }
	public void offerBlasting(List<ItemConvertible> inputs, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, String group) { throw new UnsupportedOperationException(); }
	public final <T extends AbstractCookingRecipe>void offerMultipleOptions(RecipeSerializer<T> serializer, AbstractCookingRecipe.RecipeFactory<T> recipeFactory, List<ItemConvertible> inputs, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, String group, String suffix) { throw new UnsupportedOperationException(); }
	public void offerNetheriteUpgradeRecipe(Item input, RecipeCategory category, Item result) { throw new UnsupportedOperationException(); }
	public void offerSmithingTrimRecipe(Item input, RegistryKey<ArmorTrimPattern> pattern, RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public void offer2x2CompactingRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerCompactingRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input, String criterionName) { throw new UnsupportedOperationException(); }
	public void offerCompactingRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerPlanksRecipe2(ItemConvertible output, TagKey<Item> logTag, int count) { throw new UnsupportedOperationException(); }
	public void offerPlanksRecipe(ItemConvertible output, TagKey<Item> logTag, int count) { throw new UnsupportedOperationException(); }
	public void offerBarkBlockRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerBoatRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerChestBoatRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public final CraftingRecipeJsonBuilder createButtonRecipe(ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public CraftingRecipeJsonBuilder createDoorRecipe(ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public final CraftingRecipeJsonBuilder createFenceRecipe(ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public final CraftingRecipeJsonBuilder createFenceGateRecipe(ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public void offerPressurePlateRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public final CraftingRecipeJsonBuilder createPressurePlateRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public void offerSlabRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerShelfRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public CraftingRecipeJsonBuilder createSlabRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public CraftingRecipeJsonBuilder createStairsRecipe(ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public CraftingRecipeJsonBuilder createTrapdoorRecipe(ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public final CraftingRecipeJsonBuilder createSignRecipe(ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public void offerHangingSignRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerDyeableRecipes(List<Item> dyes, List<Item> dyeables, String group, RecipeCategory category) { throw new UnsupportedOperationException(); }
	public void offerDyeablesRecipes(List<Item> dyes, List<Item> dyeables, Item undyed, String group, RecipeCategory category) { throw new UnsupportedOperationException(); }
	public void offerCarpetRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerBedRecipe(ItemConvertible output, ItemConvertible inputWool) { throw new UnsupportedOperationException(); }
	public void offerBannerRecipe(ItemConvertible output, ItemConvertible inputWool) { throw new UnsupportedOperationException(); }
	public void offerStainedGlassDyeingRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerDriedGhast(ItemConvertible output) { throw new UnsupportedOperationException(); }
	public void offerHarness(ItemConvertible output, ItemConvertible wool) { throw new UnsupportedOperationException(); }
	public void offerStainedGlassPaneRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerStainedGlassPaneDyeingRecipe(ItemConvertible output, ItemConvertible inputDye) { throw new UnsupportedOperationException(); }
	public void offerTerracottaDyeingRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerConcretePowderDyeingRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerCandleDyeingRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerWallRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public final CraftingRecipeJsonBuilder getWallRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public void offerPolishedStoneRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public final CraftingRecipeJsonBuilder createCondensingRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public void offerCutCopperRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public final ShapedRecipeJsonBuilder createCutCopperRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public void offerChiseledBlockRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerMosaicRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder createChiseledBlockRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) { throw new UnsupportedOperationException(); }
	public void offerStonecuttingRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerStonecuttingRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input, int count) { throw new UnsupportedOperationException(); }
	public final void offerCrackingRecipe(ItemConvertible output, ItemConvertible input) { throw new UnsupportedOperationException(); }
	public void offerReversibleCompactingRecipes(RecipeCategory reverseCategory, ItemConvertible baseItem, RecipeCategory compactingCategory, ItemConvertible compactItem) { throw new UnsupportedOperationException(); }
	public void offerReversibleCompactingRecipesWithCompactingRecipeGroup(RecipeCategory reverseCategory, ItemConvertible baseItem, RecipeCategory compactingCategory, ItemConvertible compactItem, String compactingId, String compactingGroup) { throw new UnsupportedOperationException(); }
	public void offerReversibleCompactingRecipesWithReverseRecipeGroup(RecipeCategory reverseCategory, ItemConvertible baseItem, RecipeCategory compactingCategory, ItemConvertible compactItem, String reverseId, String reverseGroup) { throw new UnsupportedOperationException(); }
	public final void offerReversibleCompactingRecipes(RecipeCategory reverseCategory, ItemConvertible baseItem, RecipeCategory compactingCategory, ItemConvertible compactItem, String compactingId, String compactingGroup, String reverseId, String reverseGroup) { throw new UnsupportedOperationException(); }
	public void offerSmithingTemplateCopyingRecipe(ItemConvertible template, ItemConvertible resource) { throw new UnsupportedOperationException(); }
	public void offerSmithingTemplateCopyingRecipe(ItemConvertible template, Ingredient resource) { throw new UnsupportedOperationException(); }
	public <T extends AbstractCookingRecipe>void generateCookingRecipes(String cooker, RecipeSerializer<T> serializer, AbstractCookingRecipe.RecipeFactory<T> recipeFactory, int cookingTime) { throw new UnsupportedOperationException(); }
	public final <T extends AbstractCookingRecipe>void offerFoodCookingRecipe(String cooker, RecipeSerializer<T> serializer, AbstractCookingRecipe.RecipeFactory<T> recipeFactory, int cookingTime, ItemConvertible input, ItemConvertible output, float experience) { throw new UnsupportedOperationException(); }
	public void offerWaxingRecipes(FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	public void offerGrateRecipe(Block output, Block input) { throw new UnsupportedOperationException(); }
	public void offerBulbRecipe(Block output, Block input) { throw new UnsupportedOperationException(); }
	public void offerWaxedChiseledCopperRecipe(Block output, Block input) { throw new UnsupportedOperationException(); }
	public void offerSuspiciousStewRecipe(Item input, SuspiciousStewIngredient stewIngredient) { throw new UnsupportedOperationException(); }
	public void generateFamily(BlockFamily family, FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	public final Block getVariantRecipeInput(BlockFamily family, BlockFamily.Variant variant) { throw new UnsupportedOperationException(); }
	public static AdvancementCriterion<EnterBlockCriterion.Conditions> requireEnteringFluid(Block block) { throw new UnsupportedOperationException(); }
	public final AdvancementCriterion<InventoryChangedCriterion.Conditions> conditionsFromItem(NumberRange.IntRange count, ItemConvertible item) { throw new UnsupportedOperationException(); }
	public AdvancementCriterion<InventoryChangedCriterion.Conditions> conditionsFromItem(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public AdvancementCriterion<InventoryChangedCriterion.Conditions> conditionsFromTag(TagKey<Item> tag) { throw new UnsupportedOperationException(); }
	public static AdvancementCriterion<InventoryChangedCriterion.Conditions> conditionsFromPredicates(ItemPredicate.Builder... predicates) { throw new UnsupportedOperationException(); }
	public static AdvancementCriterion<InventoryChangedCriterion.Conditions> conditionsFromItemPredicates(ItemPredicate... predicates) { throw new UnsupportedOperationException(); }
	public static String hasItem(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public static String getItemPath(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public static String getRecipeName(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public static String convertBetween(ItemConvertible to, ItemConvertible from) { throw new UnsupportedOperationException(); }
	public static String getSmeltingItemPath(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public static String getBlastingItemPath(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public Ingredient ingredientFromTag(TagKey<Item> tag) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder createShaped(RecipeCategory category, ItemConvertible output) { throw new UnsupportedOperationException(); }
	public ShapedRecipeJsonBuilder createShaped(RecipeCategory category, ItemConvertible output, int count) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder createShapeless(RecipeCategory category, ItemStack output) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder createShapeless(RecipeCategory category, ItemConvertible output) { throw new UnsupportedOperationException(); }
	public ShapelessRecipeJsonBuilder createShapeless(RecipeCategory category, ItemConvertible output, int count) { throw new UnsupportedOperationException(); }
	interface BlockFamilyRecipeFactory {
		CraftingRecipeJsonBuilder create(RecipeGenerator generator, ItemConvertible output, ItemConvertible input);
	}
	public abstract static class RecipeProvider implements DataProvider {
		private DataOutput output;
		private CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
		public RecipeProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
		public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
		protected abstract RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registries, RecipeExporter exporter);
		public RecipeProvider() {}
	}
	public RecipeGenerator() {}
}
