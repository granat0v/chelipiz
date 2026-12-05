package net.minecraft.block.entity;

import net.minecraft.block.BarrelBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.ContainerUser;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import java.util.List;

public class BarrelBlockEntity extends LootableContainerBlockEntity {
	private static int INVENTORY_SIZE;
	private static Text CONTAINER_NAME_TEXT;
	private DefaultedList<ItemStack> inventory;
	private ViewerCountManager stateManager;
	public BarrelBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	protected DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	protected void setHeldStacks(DefaultedList<ItemStack> inventory) { throw new UnsupportedOperationException(); }
	protected Text getContainerName() { throw new UnsupportedOperationException(); }
	protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public void onOpen(ContainerUser user) { throw new UnsupportedOperationException(); }
	public void onClose(ContainerUser user) { throw new UnsupportedOperationException(); }
	public List<ContainerUser> getViewingUsers() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	void setOpen(BlockState state, boolean open) { throw new UnsupportedOperationException(); }
	void playSound(BlockState state, SoundEvent soundEvent) { throw new UnsupportedOperationException(); }
	public BarrelBlockEntity() {}
}
