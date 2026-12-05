package net.minecraft.recipe.book;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class RecipeBookCategories {
	public static RecipeBookCategory CRAFTING_BUILDING_BLOCKS;
	public static RecipeBookCategory CRAFTING_REDSTONE;
	public static RecipeBookCategory CRAFTING_EQUIPMENT;
	public static RecipeBookCategory CRAFTING_MISC;
	public static RecipeBookCategory FURNACE_FOOD;
	public static RecipeBookCategory FURNACE_BLOCKS;
	public static RecipeBookCategory FURNACE_MISC;
	public static RecipeBookCategory BLAST_FURNACE_BLOCKS;
	public static RecipeBookCategory BLAST_FURNACE_MISC;
	public static RecipeBookCategory SMOKER_FOOD;
	public static RecipeBookCategory STONECUTTER;
	public static RecipeBookCategory SMITHING;
	public static RecipeBookCategory CAMPFIRE;
	private static RecipeBookCategory register(String id) { throw new UnsupportedOperationException(); }
	public static RecipeBookCategory registerAndGetDefault(Registry<RecipeBookCategory> registry) { throw new UnsupportedOperationException(); }
}
