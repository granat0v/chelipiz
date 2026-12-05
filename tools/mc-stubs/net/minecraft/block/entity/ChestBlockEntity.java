package net.minecraft.block.entity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.enums.ChestType;
import net.minecraft.entity.ContainerUser;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.DoubleInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import java.util.List;

public class ChestBlockEntity extends LootableContainerBlockEntity implements LidOpenable {
	private static int INVENTORY_SIZE;
	private static int VIEWER_COUNT_UPDATE_EVENT_TYPE;
	private static Text CONTAINER_NAME_TEXT;
	private DefaultedList<ItemStack> inventory;
	private ChestLidAnimator lidAnimator;
	private ViewerCountManager stateManager;
	public ChestBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) { throw new UnsupportedOperationException(); }
	public ChestBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	protected Text getContainerName() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public static void clientTick(World world, BlockPos pos, BlockState state, ChestBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	static void playSound(World world, BlockPos pos, BlockState state, SoundEvent soundEvent) { throw new UnsupportedOperationException(); }
	public boolean onSyncedBlockEvent(int type, int data) { throw new UnsupportedOperationException(); }
	public void onOpen(ContainerUser user) { throw new UnsupportedOperationException(); }
	public void onClose(ContainerUser user) { throw new UnsupportedOperationException(); }
	public List<ContainerUser> getViewingUsers() { throw new UnsupportedOperationException(); }
	protected DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	protected void setHeldStacks(DefaultedList<ItemStack> inventory) { throw new UnsupportedOperationException(); }
	public float getAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public static int getPlayersLookingInChestCount(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void copyInventory(ChestBlockEntity from, ChestBlockEntity to) { throw new UnsupportedOperationException(); }
	protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public void onScheduledTick() { throw new UnsupportedOperationException(); }
	protected void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount, int newViewerCount) { throw new UnsupportedOperationException(); }
	public ChestBlockEntity() {}
}
