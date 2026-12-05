package net.minecraft.world;

import net.minecraft.block.AbstractRedstoneGateBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RedstoneWireBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public interface RedstoneView extends BlockView {
	public static final int MAX_REDSTONE_POWER = 0;
	public static final Direction[] DIRECTIONS = null;
	default int getStrongRedstonePower(BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	default int getReceivedStrongRedstonePower(BlockPos pos) { throw new UnsupportedOperationException(); }
	default int getEmittedRedstonePower(BlockPos pos, Direction direction, boolean onlyFromGate) { throw new UnsupportedOperationException(); }
	default boolean isEmittingRedstonePower(BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	default int getEmittedRedstonePower(BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	default boolean isReceivingRedstonePower(BlockPos pos) { throw new UnsupportedOperationException(); }
	default int getReceivedRedstonePower(BlockPos pos) { throw new UnsupportedOperationException(); }
}
