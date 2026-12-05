package net.minecraft.recipe;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PotionItem;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.featuretoggle.FeatureSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BrewingRecipeRegistry {
	public static int FUEL_TIME;
	public static BrewingRecipeRegistry EMPTY;
	private List<Ingredient> potionTypes;
	private List<Recipe<Potion>> potionRecipes;
	private List<Recipe<Item>> itemRecipes;
	public BrewingRecipeRegistry(List<Ingredient> potionTypes, List<Recipe<Potion>> potionRecipes, List<Recipe<Item>> itemRecipes) { throw new UnsupportedOperationException(); }
	public boolean isValidIngredient(ItemStack stack) { throw new UnsupportedOperationException(); }
	private boolean isPotionType(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isItemRecipeIngredient(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isPotionRecipeIngredient(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isBrewable(RegistryEntry<Potion> potion) { throw new UnsupportedOperationException(); }
	public boolean hasRecipe(ItemStack input, ItemStack ingredient) { throw new UnsupportedOperationException(); }
	public boolean hasItemRecipe(ItemStack input, ItemStack ingredient) { throw new UnsupportedOperationException(); }
	public boolean hasPotionRecipe(ItemStack input, ItemStack ingredient) { throw new UnsupportedOperationException(); }
	public ItemStack craft(ItemStack ingredient, ItemStack input) { throw new UnsupportedOperationException(); }
	public static BrewingRecipeRegistry create(FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	public static void registerDefaults(Builder builder) { throw new UnsupportedOperationException(); }
	public static class Builder implements FabricBrewingRecipeRegistryBuilder {
		private List<Ingredient> potionTypes;
		private List<Recipe<Potion>> potionRecipes;
		private List<Recipe<Item>> itemRecipes;
		private FeatureSet enabledFeatures;
		public Builder(FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
		private static void assertPotion(Item potionType) { throw new UnsupportedOperationException(); }
		public void registerItemRecipe(Item input, Item ingredient, Item output) { throw new UnsupportedOperationException(); }
		public void registerPotionType(Item item) { throw new UnsupportedOperationException(); }
		public void registerPotionRecipe(RegistryEntry<Potion> input, Item ingredient, RegistryEntry<Potion> output) { throw new UnsupportedOperationException(); }
		public void registerRecipes(Item ingredient, RegistryEntry<Potion> potion) { throw new UnsupportedOperationException(); }
		public BrewingRecipeRegistry build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	record Recipe<T>(RegistryEntry<T> from, Ingredient ingredient, RegistryEntry<T> to) {
	}
	public BrewingRecipeRegistry() {}
}
