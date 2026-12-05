package net.minecraft.block.entity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.ContainerUser;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.mob.ShulkerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.*;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.stream.IntStream;

public class ShulkerBoxBlockEntity extends LootableContainerBlockEntity implements SidedInventory {
	public static int COLUMNS;
	public static int ROWS;
	public static int INVENTORY_SIZE;
	public static int OPEN_SPEED;
	public static int MAX_OPEN_PROGRESS;
	public static float OPEN_THRESHOLD;
	public static float OPEN_ANGLE;
	private static int[] AVAILABLE_SLOTS;
	private static Text CONTAINER_NAME_TEXT;
	private DefaultedList<ItemStack> inventory;
	private int viewerCount;
	private ShulkerBoxBlockEntity.AnimationStage animationStage;
	private float animationProgress;
	private float lastAnimationProgress;
	private DyeColor cachedColor;
	public ShulkerBoxBlockEntity(DyeColor color, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public ShulkerBoxBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static void tick(World world, BlockPos pos, BlockState state, ShulkerBoxBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private void updateAnimation(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public AnimationStage getAnimationStage() { throw new UnsupportedOperationException(); }
	public Box getBoundingBox(BlockState state) { throw new UnsupportedOperationException(); }
	private void pushEntities(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public boolean onSyncedBlockEvent(int type, int data) { throw new UnsupportedOperationException(); }
	private static void updateNeighborStates(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void onBlockReplaced(BlockPos pos, BlockState oldState) { throw new UnsupportedOperationException(); }
	public void onOpen(ContainerUser user) { throw new UnsupportedOperationException(); }
	public void onClose(ContainerUser user) { throw new UnsupportedOperationException(); }
	protected Text getContainerName() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public void readInventoryNbt(ReadView readView) { throw new UnsupportedOperationException(); }
	protected DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	protected void setHeldStacks(DefaultedList<ItemStack> inventory) { throw new UnsupportedOperationException(); }
	public int[] getAvailableSlots(Direction side) { throw new UnsupportedOperationException(); }
	public boolean canInsert(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
	public boolean canExtract(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
	public float getAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public DyeColor getColor() { throw new UnsupportedOperationException(); }
	protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public boolean suffocates() { throw new UnsupportedOperationException(); }
	public enum AnimationStage {
		CLOSED, OPENING, OPENED, CLOSING;
	}
	public ShulkerBoxBlockEntity() {}
}
