package net.minecraft.screen.slot;

import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.AbstractFurnaceScreenHandler;

public class FurnaceFuelSlot extends Slot {
	private AbstractFurnaceScreenHandler handler;
	public FurnaceFuelSlot(AbstractFurnaceScreenHandler handler, Inventory inventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
	public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getMaxItemCount(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean isBucket(ItemStack stack) { throw new UnsupportedOperationException(); }
	public FurnaceFuelSlot() {}
}
