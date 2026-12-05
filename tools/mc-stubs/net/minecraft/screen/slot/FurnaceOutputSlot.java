package net.minecraft.screen.slot;

import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;

public class FurnaceOutputSlot extends Slot {
	private PlayerEntity player;
	private int amount;
	public FurnaceOutputSlot(PlayerEntity player, Inventory inventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
	public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack takeStack(int amount) { throw new UnsupportedOperationException(); }
	public void onTakeItem(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void onCrafted(ItemStack stack, int amount) { throw new UnsupportedOperationException(); }
	protected void onCrafted(ItemStack stack) { throw new UnsupportedOperationException(); }
	public FurnaceOutputSlot() {}
}
