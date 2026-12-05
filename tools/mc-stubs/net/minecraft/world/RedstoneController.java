package net.minecraft.world;

import net.minecraft.block.BlockState;
import net.minecraft.block.RedstoneWireBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.block.WireOrientation;
import org.jspecify.annotations.Nullable;

public abstract class RedstoneController {
	protected RedstoneWireBlock wire;
	public RedstoneController(RedstoneWireBlock wire) { throw new UnsupportedOperationException(); }
	public abstract void update(World world, BlockPos pos, BlockState state, WireOrientation orientation, boolean blockAdded);
	protected int getStrongPowerAt(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected int getWirePowerAt(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected int calculateWirePowerAt(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public RedstoneController() {}
}
