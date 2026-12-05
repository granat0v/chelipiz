package net.minecraft.screen;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.ForgingSlotsManager;
import net.minecraft.screen.slot.Slot;
import org.jspecify.annotations.Nullable;

public abstract class ForgingScreenHandler extends ScreenHandler {
	private static int PLAYER_INVENTORY_SIZE;
	private static int HOTBAR_SIZE;
	protected ScreenHandlerContext context;
	protected PlayerEntity player;
	protected Inventory input;
	protected CraftingResultInventory output;
	private int resultSlotIndex;
	protected boolean canTakeOutput(PlayerEntity player, boolean present) { throw new UnsupportedOperationException(); }
	protected abstract void onTakeOutput(PlayerEntity player, ItemStack stack);
	protected abstract boolean canUse(BlockState state);
	public ForgingScreenHandler(ScreenHandlerType<?> type, int syncId, PlayerInventory playerInventory, ScreenHandlerContext context, ForgingSlotsManager forgingSlotsManager) { throw new UnsupportedOperationException(); }
	private void addInputSlots(ForgingSlotsManager forgingSlotsManager) { throw new UnsupportedOperationException(); }
	private void addResultSlot(ForgingSlotsManager forgingSlotsManager) { throw new UnsupportedOperationException(); }
	public abstract void updateResult();
	private SimpleInventory createInputInventory(int size) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	protected boolean isValidIngredient(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getResultSlotIndex() { throw new UnsupportedOperationException(); }
	private int getPlayerInventoryStartIndex() { throw new UnsupportedOperationException(); }
	private int getPlayerInventoryEndIndex() { throw new UnsupportedOperationException(); }
	private int getPlayerHotbarStartIndex() { throw new UnsupportedOperationException(); }
	private int getPlayerHotbarEndIndex() { throw new UnsupportedOperationException(); }
	public ForgingScreenHandler() {}
}
