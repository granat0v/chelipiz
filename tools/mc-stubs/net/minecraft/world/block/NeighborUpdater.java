package net.minecraft.world.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;
import java.util.Locale;

public interface NeighborUpdater {
	public static final Direction[] UPDATE_ORDER = null;
	void replaceWithStateForNeighborUpdate(Direction direction, BlockState neighborState, BlockPos pos, BlockPos neighborPos, int flags, int maxUpdateDepth);
	void updateNeighbor(BlockPos pos, Block sourceBlock, WireOrientation orientation);
	void updateNeighbor(BlockState state, BlockPos pos, Block sourceBlock, WireOrientation orientation, boolean notify);
	default void updateNeighbors(BlockPos pos, Block sourceBlock, Direction except, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	static void replaceWithStateForNeighborUpdate(WorldAccess world, Direction direction, BlockPos pos, BlockPos neighborPos, BlockState neighborState, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	static void tryNeighborUpdate(World world, BlockState state, BlockPos pos, Block sourceBlock, WireOrientation orientation, boolean notify) { throw new UnsupportedOperationException(); }
}
