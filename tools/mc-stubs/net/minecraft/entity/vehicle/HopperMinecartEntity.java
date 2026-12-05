package net.minecraft.entity.vehicle;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.Hopper;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.block.enums.RailShape;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.screen.HopperScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class HopperMinecartEntity extends StorageMinecartEntity implements Hopper {
	private static int INVENTORY_SIZE;
	private static int DEFAULT_BLOCK_OFFSET;
	private static double HOPPER_Y_OFFSET;
	private static double ITEM_PICKUP_EXPAND;
	private boolean enabled;
	private boolean hopperTicked;
	public HopperMinecartEntity(EntityType<? extends HopperMinecartEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public BlockState getDefaultContainedBlock() { throw new UnsupportedOperationException(); }
	public int getDefaultBlockOffset() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public void onActivatorRail(ServerWorld serverWorld, int x, int y, int z, boolean powered) { throw new UnsupportedOperationException(); }
	public boolean isEnabled() { throw new UnsupportedOperationException(); }
	public void setEnabled(boolean enabled) { throw new UnsupportedOperationException(); }
	public double getHopperX() { throw new UnsupportedOperationException(); }
	public double getHopperY() { throw new UnsupportedOperationException(); }
	public double getHopperZ() { throw new UnsupportedOperationException(); }
	public boolean canBlockFromAbove() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected double moveAlongTrack(BlockPos pos, RailShape shape, double remainingMovement) { throw new UnsupportedOperationException(); }
	private void tickHopper() { throw new UnsupportedOperationException(); }
	public boolean canOperate() { throw new UnsupportedOperationException(); }
	protected Item asItem() { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public ScreenHandler getScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public HopperMinecartEntity() {}
}
