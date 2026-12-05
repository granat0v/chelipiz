package net.minecraft.screen.slot;

import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.CrafterScreenHandler;

public class CrafterInputSlot extends Slot {
	private CrafterScreenHandler crafterScreenHandler;
	public CrafterInputSlot(Inventory inventory, int index, int x, int y, CrafterScreenHandler crafterScreenHandler) { throw new UnsupportedOperationException(); }
	public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public CrafterInputSlot() {}
}
