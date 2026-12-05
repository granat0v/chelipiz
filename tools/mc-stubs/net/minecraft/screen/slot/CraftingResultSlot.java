package net.minecraft.screen.slot;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.RecipeUnlocker;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

public class CraftingResultSlot extends Slot {
	private RecipeInputInventory input;
	private PlayerEntity player;
	private int amount;
	public CraftingResultSlot(PlayerEntity player, RecipeInputInventory input, Inventory inventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
	public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack takeStack(int amount) { throw new UnsupportedOperationException(); }
	protected void onCrafted(ItemStack stack, int amount) { throw new UnsupportedOperationException(); }
	public void onTake(int amount) { throw new UnsupportedOperationException(); }
	protected void onCrafted(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onTakeItem(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean disablesDynamicDisplay() { throw new UnsupportedOperationException(); }
	private static DefaultedList<ItemStack> copyInput(CraftingRecipeInput recipeInput) { throw new UnsupportedOperationException(); }
	private DefaultedList<ItemStack> getRecipeRemainders(CraftingRecipeInput recipeInput, World world) { throw new UnsupportedOperationException(); }
	public CraftingResultSlot() {}
}
