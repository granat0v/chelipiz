package net.minecraft.recipe.input;

import net.minecraft.item.ItemStack;

public interface RecipeInput {
	ItemStack getStackInSlot(int slot);
	int size();
	default boolean isEmpty() { throw new UnsupportedOperationException(); }
}
