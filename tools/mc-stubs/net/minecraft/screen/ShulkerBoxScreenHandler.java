package net.minecraft.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.ShulkerBoxSlot;
import net.minecraft.screen.slot.Slot;

public class ShulkerBoxScreenHandler extends ScreenHandler {
	private static int SHULKER_ROWS;
	private static int SHULKER_COLS;
	private static int INVENTORY_SIZE;
	private static int SLOT_STEP;
	private static int SHULKER_START_X;
	private static int SHULKER_START_Y;
	private static int PLAYER_SLOTS_X;
	private static int PLAYER_SLOTS_Y;
	private Inventory inventory;
	public ShulkerBoxScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public ShulkerBoxScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ShulkerBoxScreenHandler() {}
}
