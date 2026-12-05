package net.minecraft.world.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class SimpleNeighborUpdater implements NeighborUpdater {
	private World world;
	public SimpleNeighborUpdater(World world) { throw new UnsupportedOperationException(); }
	public void replaceWithStateForNeighborUpdate(Direction direction, BlockState neighborState, BlockPos pos, BlockPos neighborPos, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	public void updateNeighbor(BlockPos pos, Block sourceBlock, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	public void updateNeighbor(BlockState state, BlockPos pos, Block sourceBlock, WireOrientation orientation, boolean notify) { throw new UnsupportedOperationException(); }
	public SimpleNeighborUpdater() {}
}
