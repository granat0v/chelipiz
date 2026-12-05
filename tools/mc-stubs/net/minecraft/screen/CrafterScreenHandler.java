package net.minecraft.screen;

import net.minecraft.block.CrafterBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.screen.slot.CrafterInputSlot;
import net.minecraft.screen.slot.CrafterOutputSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class CrafterScreenHandler extends ScreenHandler implements ScreenHandlerListener {
	protected static int CRAFTER_GRID_SIZE;
	private static int GRID_ROWS;
	private static int GRID_COLS;
	private static int PLAYER_INVENTORY_SIZE;
	private static int TOTAL_SLOT_COUNT;
	private static int PROP_TRIGGERED;
	private static int PROP_COUNT;
	private static int GRID_START_X;
	private static int GRID_START_Y;
	private static int GRID_STEP;
	private static int OUTPUT_X;
	private static int OUTPUT_Y;
	private CraftingResultInventory resultInventory;
	private PropertyDelegate propertyDelegate;
	private PlayerEntity player;
	private RecipeInputInventory inputInventory;
	public CrafterScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public CrafterScreenHandler(int syncId, PlayerInventory playerInventory, RecipeInputInventory inputInventory, PropertyDelegate propertyDelegate) { throw new UnsupportedOperationException(); }
	private void addSlots(PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public void setSlotEnabled(int slot, boolean enabled) { throw new UnsupportedOperationException(); }
	public boolean isSlotDisabled(int slot) { throw new UnsupportedOperationException(); }
	public boolean isTriggered() { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void updateResult() { throw new UnsupportedOperationException(); }
	public Inventory getInputInventory() { throw new UnsupportedOperationException(); }
	public void onSlotUpdate(ScreenHandler handler, int slotId, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onPropertyUpdate(ScreenHandler handler, int property, int value) { throw new UnsupportedOperationException(); }
	public CrafterScreenHandler() {}
}
