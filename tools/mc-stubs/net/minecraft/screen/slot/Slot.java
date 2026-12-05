package net.minecraft.screen.slot;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class Slot {
	private int index;
	public Inventory inventory;
	public int id;
	public int x;
	public int y;
	public Slot(Inventory inventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
	public void onQuickTransfer(ItemStack newItem, ItemStack original) { throw new UnsupportedOperationException(); }
	protected void onCrafted(ItemStack stack, int amount) { throw new UnsupportedOperationException(); }
	public void onTake(int amount) { throw new UnsupportedOperationException(); }
	protected void onCrafted(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onTakeItem(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack getStack() { throw new UnsupportedOperationException(); }
	public boolean hasStack() { throw new UnsupportedOperationException(); }
	public void setStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void setStack(ItemStack stack, ItemStack previousStack) { throw new UnsupportedOperationException(); }
	public void setStackNoCallbacks(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public int getMaxItemCount() { throw new UnsupportedOperationException(); }
	public int getMaxItemCount(ItemStack stack) { throw new UnsupportedOperationException(); }
	public Identifier getBackgroundSprite() { throw new UnsupportedOperationException(); }
	public ItemStack takeStack(int amount) { throw new UnsupportedOperationException(); }
	public boolean canTakeItems(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean isEnabled() { throw new UnsupportedOperationException(); }
	public Optional<ItemStack> tryTakeStackRange(int min, int max, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack takeStackRange(int min, int max, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack insertStack(ItemStack stack, int count) { throw new UnsupportedOperationException(); }
	public ItemStack insertStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canTakePartial(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public boolean canBeHighlighted() { throw new UnsupportedOperationException(); }
	public boolean disablesDynamicDisplay() { throw new UnsupportedOperationException(); }
	public Slot() {}
}
