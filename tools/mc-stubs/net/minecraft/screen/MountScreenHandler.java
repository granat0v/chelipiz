package net.minecraft.screen;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

public abstract class MountScreenHandler extends ScreenHandler {
	protected static int SADDLE_SLOT_INDEX;
	protected static int ARMOR_SLOT_INDEX;
	protected static int INVENTORY_START_INDEX;
	protected static int MIN_INVENTORY_COLUMNS;
	protected Inventory inventory;
	public LivingEntity mount;
	public MountScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, LivingEntity mount) { throw new UnsupportedOperationException(); }
	protected abstract boolean areInventoriesDifferent(Inventory inventory);
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public static int getSlotCount(int columns) { throw new UnsupportedOperationException(); }
	public MountScreenHandler() {}
}
