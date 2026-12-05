package net.minecraft.inventory;

import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.entity.ContainerUser;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import org.jspecify.annotations.Nullable;

public class EnderChestInventory extends SimpleInventory {
	private static int ENDER_CHEST_SIZE;
	private EnderChestBlockEntity activeBlockEntity;
	public EnderChestInventory() { throw new UnsupportedOperationException(); }
	public void setActiveBlockEntity(EnderChestBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public boolean isActiveBlockEntity(EnderChestBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public void readData(ReadView.TypedListReadView<StackWithSlot> list) { throw new UnsupportedOperationException(); }
	public void writeData(WriteView.ListAppender<StackWithSlot> list) { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onOpen(ContainerUser user) { throw new UnsupportedOperationException(); }
	public void onClose(ContainerUser user) { throw new UnsupportedOperationException(); }
}
