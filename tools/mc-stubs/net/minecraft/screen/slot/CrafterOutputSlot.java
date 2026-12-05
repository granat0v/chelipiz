package net.minecraft.screen.slot;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import java.util.Optional;

public class CrafterOutputSlot extends Slot {
	public CrafterOutputSlot(Inventory inventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
	public void onQuickTransfer(ItemStack newItem, ItemStack original) { throw new UnsupportedOperationException(); }
	public boolean canTakeItems(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public Optional<ItemStack> tryTakeStackRange(int min, int max, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack takeStackRange(int min, int max, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack insertStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack insertStack(ItemStack stack, int count) { throw new UnsupportedOperationException(); }
	public boolean canTakePartial(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack takeStack(int amount) { throw new UnsupportedOperationException(); }
	public void onTakeItem(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canBeHighlighted() { throw new UnsupportedOperationException(); }
	public boolean disablesDynamicDisplay() { throw new UnsupportedOperationException(); }
	public CrafterOutputSlot() {}
}
