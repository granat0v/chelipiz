package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.entity.ContainerUser;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import java.util.List;
import java.util.stream.Collectors;

public abstract class ViewerCountManager {
	private static int SCHEDULE_TICK_DELAY;
	private int viewerCount;
	private double maxBlockInteractionRange;
	protected abstract void onContainerOpen(World world, BlockPos pos, BlockState state);
	protected abstract void onContainerClose(World world, BlockPos pos, BlockState state);
	protected abstract void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount, int newViewerCount);
	public abstract boolean isPlayerViewing(PlayerEntity player);
	public void openContainer(LivingEntity user, World world, BlockPos pos, BlockState state, double userInteractionRange) { throw new UnsupportedOperationException(); }
	public void closeContainer(LivingEntity user, World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public List<ContainerUser> getViewingUsers(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean hasViewingUsers(Entity entity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public void updateViewerCount(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public int getViewerCount() { throw new UnsupportedOperationException(); }
	private static void scheduleBlockTick(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
}
