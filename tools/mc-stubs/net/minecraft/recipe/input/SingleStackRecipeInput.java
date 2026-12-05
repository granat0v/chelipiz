package net.minecraft.recipe.input;

import net.minecraft.item.ItemStack;

public record SingleStackRecipeInput(ItemStack item) implements RecipeInput {
	public ItemStack getStackInSlot(int slot) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
}
