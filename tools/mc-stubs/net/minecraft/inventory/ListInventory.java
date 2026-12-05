package net.minecraft.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import java.util.function.Predicate;

public interface ListInventory extends Inventory {
	DefaultedList<ItemStack> getHeldStacks();
	default int getFilledSlotCount() { throw new UnsupportedOperationException(); }
	default int size() { throw new UnsupportedOperationException(); }
	default void clear() { throw new UnsupportedOperationException(); }
	default boolean isEmpty() { throw new UnsupportedOperationException(); }
	default ItemStack getStack(int slot) { throw new UnsupportedOperationException(); }
	default ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	default ItemStack removeStack(int slot) { throw new UnsupportedOperationException(); }
	default boolean isValid(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	default boolean canAccept(ItemStack stack) { throw new UnsupportedOperationException(); }
	default void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	default void setStackNoMarkDirty(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
}
