package net.minecraft.recipe;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public interface RecipeType<T> {
	public static final RecipeType<CraftingRecipe> CRAFTING = null;
	public static final RecipeType<SmeltingRecipe> SMELTING = null;
	public static final RecipeType<BlastingRecipe> BLASTING = null;
	public static final RecipeType<SmokingRecipe> SMOKING = null;
	public static final RecipeType<CampfireCookingRecipe> CAMPFIRE_COOKING = null;
	public static final RecipeType<StonecuttingRecipe> STONECUTTING = null;
	public static final RecipeType<SmithingRecipe> SMITHING = null;
	static <T extends Recipe<?>>RecipeType<T> register(String id) { throw new UnsupportedOperationException(); }
}
