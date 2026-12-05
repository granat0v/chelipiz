package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.Generic3x3ContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class DispenserBlockEntity extends LootableContainerBlockEntity {
	public static int INVENTORY_SIZE;
	private static Text CONTAINER_NAME_TEXT;
	private DefaultedList<ItemStack> inventory;
	public DispenserBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) { throw new UnsupportedOperationException(); }
	public DispenserBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public int chooseNonEmptySlot(Random random) { throw new UnsupportedOperationException(); }
	public ItemStack addToFirstFreeSlot(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected Text getContainerName() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	protected void setHeldStacks(DefaultedList<ItemStack> newInventory) { throw new UnsupportedOperationException(); }
	protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public DispenserBlockEntity() {}
}
