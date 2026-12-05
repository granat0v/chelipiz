package net.minecraft.recipe;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;

public class MapCloningRecipe extends SpecialCraftingRecipe {
	public MapCloningRecipe(CraftingRecipeCategory category) { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public RecipeSerializer<MapCloningRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public MapCloningRecipe() {}
}
