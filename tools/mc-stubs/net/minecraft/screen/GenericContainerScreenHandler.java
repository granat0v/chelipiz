package net.minecraft.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

public class GenericContainerScreenHandler extends ScreenHandler {
	private static int COLUMNS;
	private static int SLOT_STEP;
	private static int PLAYER_INVENTORY_TOP_OFFSET;
	private Inventory inventory;
	private int rows;
	public GenericContainerScreenHandler(ScreenHandlerType<?> type, int syncId, PlayerInventory playerInventory, int rows) { throw new UnsupportedOperationException(); }
	public static GenericContainerScreenHandler createGeneric9x1(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public static GenericContainerScreenHandler createGeneric9x2(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public static GenericContainerScreenHandler createGeneric9x3(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public static GenericContainerScreenHandler createGeneric9x4(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public static GenericContainerScreenHandler createGeneric9x5(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public static GenericContainerScreenHandler createGeneric9x6(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public static GenericContainerScreenHandler createGeneric9x3(int syncId, PlayerInventory playerInventory, Inventory inventory) { throw new UnsupportedOperationException(); }
	public static GenericContainerScreenHandler createGeneric9x6(int syncId, PlayerInventory playerInventory, Inventory inventory) { throw new UnsupportedOperationException(); }
	public GenericContainerScreenHandler(ScreenHandlerType<?> type, int syncId, PlayerInventory playerInventory, Inventory inventory, int rows) { throw new UnsupportedOperationException(); }
	private void addInventorySlots(Inventory inventory, int left, int top) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public Inventory getInventory() { throw new UnsupportedOperationException(); }
	public int getRows() { throw new UnsupportedOperationException(); }
	public GenericContainerScreenHandler() {}
}
