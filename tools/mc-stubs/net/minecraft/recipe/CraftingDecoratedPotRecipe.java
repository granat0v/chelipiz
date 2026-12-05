package net.minecraft.recipe;

import net.minecraft.block.entity.DecoratedPotBlockEntity;
import net.minecraft.block.entity.Sherds;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.world.World;

public class CraftingDecoratedPotRecipe extends SpecialCraftingRecipe {
	public CraftingDecoratedPotRecipe(CraftingRecipeCategory category) { throw new UnsupportedOperationException(); }
	private static ItemStack getBack(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	private static ItemStack getLeft(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	private static ItemStack getRight(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	private static ItemStack getFront(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public RecipeSerializer<CraftingDecoratedPotRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public CraftingDecoratedPotRecipe() {}
}
