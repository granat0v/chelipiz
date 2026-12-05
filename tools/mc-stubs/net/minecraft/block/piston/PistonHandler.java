package net.minecraft.block.piston;

import com.google.common.collect.Lists;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PistonBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import java.util.List;

public class PistonHandler {
	public static int MAX_MOVABLE_BLOCKS;
	private World world;
	private BlockPos posFrom;
	private boolean retracted;
	private BlockPos posTo;
	private Direction motionDirection;
	private List<BlockPos> movedBlocks;
	private List<BlockPos> brokenBlocks;
	private Direction pistonDirection;
	public PistonHandler(World world, BlockPos pos, Direction dir, boolean retracted) { throw new UnsupportedOperationException(); }
	public boolean calculatePush() { throw new UnsupportedOperationException(); }
	public Direction getMotionDirection() { throw new UnsupportedOperationException(); }
	public List<BlockPos> getMovedBlocks() { throw new UnsupportedOperationException(); }
	public List<BlockPos> getBrokenBlocks() { throw new UnsupportedOperationException(); }
	private static boolean isBlockSticky(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean isAdjacentBlockStuck(BlockState state, BlockState adjacentState) { throw new UnsupportedOperationException(); }
	private boolean tryMove(BlockPos pos, Direction dir) { throw new UnsupportedOperationException(); }
	private void setMovedBlocks(int tailSize, int splitPoint) { throw new UnsupportedOperationException(); }
	private boolean tryMoveAdjacentBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
	public PistonHandler() {}
}
