package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface BlockEntityTicker<T> {
	void tick(World world, BlockPos pos, BlockState state, T blockEntity);
}
