package net.minecraft.inventory;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeUnlocker;
import net.minecraft.util.collection.DefaultedList;
import org.jspecify.annotations.Nullable;

public class CraftingResultInventory implements Inventory, RecipeUnlocker {
	private static int RESULT_SLOT;
	private static int SIZE;
	private DefaultedList<ItemStack> stacks;
	private RecipeEntry<?> lastRecipe;
	public int size() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public ItemStack getStack(int slot) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void setLastRecipe(RecipeEntry<?> recipe) { throw new UnsupportedOperationException(); }
	public RecipeEntry<?> getLastRecipe() { throw new UnsupportedOperationException(); }
}
