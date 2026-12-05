package net.minecraft.block.entity;

import net.minecraft.block.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.screen.HopperScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.BooleanSupplier;

public class HopperBlockEntity extends LootableContainerBlockEntity implements Hopper {
	public static int TRANSFER_COOLDOWN;
	public static int INVENTORY_SIZE;
	private static int[][] AVAILABLE_SLOTS_CACHE;
	private static int DEFAULT_TRANSFER_COOLDOWN;
	private static Text CONTAINER_NAME_TEXT;
	private DefaultedList<ItemStack> inventory;
	private int transferCooldown;
	private long lastTickTime;
	private Direction facing;
	public HopperBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void setCachedState(BlockState state) { throw new UnsupportedOperationException(); }
	protected Text getContainerName() { throw new UnsupportedOperationException(); }
	public static void serverTick(World world, BlockPos pos, BlockState state, HopperBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static boolean insertAndExtract(World world, BlockPos pos, BlockState state, HopperBlockEntity blockEntity, BooleanSupplier booleanSupplier) { throw new UnsupportedOperationException(); }
	private boolean isFull() { throw new UnsupportedOperationException(); }
	private static boolean insert(World world, BlockPos pos, HopperBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static int[] getAvailableSlots(Inventory inv, Direction side) { throw new UnsupportedOperationException(); }
	private static int[] indexArray(int size) { throw new UnsupportedOperationException(); }
	private static boolean isInventoryFull(Inventory inv, Direction direction) { throw new UnsupportedOperationException(); }
	public static boolean extract(World world, Hopper hopper) { throw new UnsupportedOperationException(); }
	private static boolean extract(Hopper hopper, Inventory sourceInventory, int slot, Direction side) { throw new UnsupportedOperationException(); }
	public static boolean extract(Inventory targetInventory, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	public static ItemStack transfer(Inventory from, Inventory to, ItemStack stack, Direction side) { throw new UnsupportedOperationException(); }
	private static boolean canInsert(Inventory inv, ItemStack stack, int slot, Direction side) { throw new UnsupportedOperationException(); }
	private static boolean canExtract(Inventory hopperInventory, Inventory fromInventory, ItemStack stack, int slot, Direction facing) { throw new UnsupportedOperationException(); }
	private static ItemStack transfer(Inventory from, Inventory to, ItemStack stack, int slot, Direction side) { throw new UnsupportedOperationException(); }
	private static Inventory getOutputInventory(World world, BlockPos pos, HopperBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static Inventory getInputInventory(World world, Hopper hopper, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static List<ItemEntity> getInputItemEntities(World world, Hopper hopper) { throw new UnsupportedOperationException(); }
	public static Inventory getInventoryAt(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static Inventory getInventoryAt(World world, BlockPos pos, BlockState state, double x, double y, double z) { throw new UnsupportedOperationException(); }
	private static Inventory getBlockInventoryAt(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private static Inventory getEntityInventoryAt(World world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	private static boolean canMergeItems(ItemStack first, ItemStack second) { throw new UnsupportedOperationException(); }
	public double getHopperX() { throw new UnsupportedOperationException(); }
	public double getHopperY() { throw new UnsupportedOperationException(); }
	public double getHopperZ() { throw new UnsupportedOperationException(); }
	public boolean canBlockFromAbove() { throw new UnsupportedOperationException(); }
	private void setTransferCooldown(int cooldown) { throw new UnsupportedOperationException(); }
	private boolean needsCooldown() { throw new UnsupportedOperationException(); }
	private boolean isDisabled() { throw new UnsupportedOperationException(); }
	protected DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	protected void setHeldStacks(DefaultedList<ItemStack> inventory) { throw new UnsupportedOperationException(); }
	public static void onEntityCollided(World world, BlockPos pos, BlockState state, Entity entity, HopperBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public HopperBlockEntity() {}
}
