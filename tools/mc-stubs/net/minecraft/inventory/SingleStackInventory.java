package net.minecraft.inventory;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public interface SingleStackInventory extends Inventory {
	ItemStack getStack();
	void setStack(ItemStack stack);
	default ItemStack decreaseStack(int count) { throw new UnsupportedOperationException(); }
	default ItemStack emptyStack() { throw new UnsupportedOperationException(); }
	default int size() { throw new UnsupportedOperationException(); }
	default boolean isEmpty() { throw new UnsupportedOperationException(); }
	default void clear() { throw new UnsupportedOperationException(); }
	default ItemStack getStack(int slot) { throw new UnsupportedOperationException(); }
	default ItemStack removeStack(int slot) { throw new UnsupportedOperationException(); }
	default ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	default void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	interface SingleStackBlockEntityInventory extends SingleStackInventory {
		BlockEntity asBlockEntity();
		default boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	}
}
