package net.minecraft.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeInputProvider;
import net.minecraft.recipe.input.CraftingRecipeInput;
import java.util.List;

public interface RecipeInputInventory extends Inventory, RecipeInputProvider {
	int getWidth();
	int getHeight();
	List<ItemStack> getHeldStacks();
	default CraftingRecipeInput createRecipeInput() { throw new UnsupportedOperationException(); }
	default CraftingRecipeInput.Positioned createPositionedRecipeInput() { throw new UnsupportedOperationException(); }
}
