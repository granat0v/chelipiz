package net.minecraft.world.tick;

import net.minecraft.block.Block;
import net.minecraft.fluid.Fluid;
import net.minecraft.util.math.BlockPos;

public interface ScheduledTickView {
	<T>OrderedTick<T> createOrderedTick(BlockPos pos, T type, int delay, TickPriority priority);
	<T>OrderedTick<T> createOrderedTick(BlockPos pos, T type, int delay);
	QueryableTickScheduler<Block> getBlockTickScheduler();
	default void scheduleBlockTick(BlockPos pos, Block block, int delay, TickPriority priority) { throw new UnsupportedOperationException(); }
	default void scheduleBlockTick(BlockPos pos, Block block, int delay) { throw new UnsupportedOperationException(); }
	QueryableTickScheduler<Fluid> getFluidTickScheduler();
	default void scheduleFluidTick(BlockPos pos, Fluid fluid, int delay, TickPriority priority) { throw new UnsupportedOperationException(); }
	default void scheduleFluidTick(BlockPos pos, Fluid fluid, int delay) { throw new UnsupportedOperationException(); }
}
