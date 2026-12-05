package net.minecraft.inventory;

import net.minecraft.entity.ContainerUser;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public class DoubleInventory implements Inventory {
	private Inventory first;
	private Inventory second;
	public DoubleInventory(Inventory first, Inventory second) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean isPart(Inventory inventory) { throw new UnsupportedOperationException(); }
	public ItemStack getStack(int slot) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getMaxCountPerStack() { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onOpen(ContainerUser user) { throw new UnsupportedOperationException(); }
	public void onClose(ContainerUser user) { throw new UnsupportedOperationException(); }
	public boolean isValid(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public DoubleInventory() {}
}
