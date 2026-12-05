package net.minecraft.inventory;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeFinder;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.util.collection.DefaultedList;
import java.util.List;

public class CraftingInventory implements RecipeInputInventory {
	private DefaultedList<ItemStack> stacks;
	private int width;
	private int height;
	private ScreenHandler handler;
	public CraftingInventory(ScreenHandler handler, int width, int height) { throw new UnsupportedOperationException(); }
	public CraftingInventory(ScreenHandler handler, int width, int height, DefaultedList<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public ItemStack getStack(int slot) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public List<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	public void provideRecipeInputs(RecipeFinder finder) { throw new UnsupportedOperationException(); }
	public CraftingInventory() {}
}
