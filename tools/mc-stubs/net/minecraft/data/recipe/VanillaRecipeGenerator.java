package net.minecraft.data.recipe;

import com.google.common.collect.ImmutableList;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.advancement.criterion.TickCriterion;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SuspiciousStewIngredient;
import net.minecraft.data.DataOutput;
import net.minecraft.item.*;
import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.item.equipment.trim.ArmorTrimPatterns;
import net.minecraft.predicate.NumberRange;
import net.minecraft.recipe.*;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class VanillaRecipeGenerator extends RecipeGenerator {
	private static ImmutableList<ItemConvertible> COAL_ORES;
	private static ImmutableList<ItemConvertible> IRON_ORES;
	private static ImmutableList<ItemConvertible> COPPER_ORES;
	private static ImmutableList<ItemConvertible> GOLD_ORES;
	private static ImmutableList<ItemConvertible> DIAMOND_ORES;
	private static ImmutableList<ItemConvertible> LAPIS_ORES;
	private static ImmutableList<ItemConvertible> REDSTONE_ORES;
	private static ImmutableList<ItemConvertible> EMERALD_ORES;
	public VanillaRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) { throw new UnsupportedOperationException(); }
	public void generate() { throw new UnsupportedOperationException(); }
	public static Stream<VanillaRecipeGenerator.SmithingTemplate> streamSmithingTemplates() { throw new UnsupportedOperationException(); }
	private void generateDyedShulkerBoxes() { throw new UnsupportedOperationException(); }
	private void generateDyedBundles() { throw new UnsupportedOperationException(); }
	public static class Provider extends RecipeGenerator.RecipeProvider {
		public Provider(DataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) { throw new UnsupportedOperationException(); }
		protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registries, RecipeExporter exporter) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public Provider() {}
	}
	public record SmithingTemplate(Item template, RegistryKey<ArmorTrimPattern> patternId, RegistryKey<Recipe<?>> recipeId) {
	}
	public VanillaRecipeGenerator() {}
}
