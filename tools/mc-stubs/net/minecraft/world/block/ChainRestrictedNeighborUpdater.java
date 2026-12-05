package net.minecraft.world.block;

import com.mojang.logging.LogUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ChainRestrictedNeighborUpdater implements NeighborUpdater {
	private static Logger LOGGER;
	private World world;
	private int maxChainDepth;
	private ArrayDeque<ChainRestrictedNeighborUpdater.Entry> queue;
	private List<ChainRestrictedNeighborUpdater.Entry> pending;
	private int depth;
	private Consumer<BlockPos> neighborUpdateCallback;
	public ChainRestrictedNeighborUpdater(World world, int maxChainDepth) { throw new UnsupportedOperationException(); }
	public void setNeighborUpdateCallback(Consumer<BlockPos> neighborUpdateCallback) { throw new UnsupportedOperationException(); }
	public void replaceWithStateForNeighborUpdate(Direction direction, BlockState neighborState, BlockPos pos, BlockPos neighborPos, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	public void updateNeighbor(BlockPos pos, Block sourceBlock, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	public void updateNeighbor(BlockState state, BlockPos pos, Block sourceBlock, WireOrientation orientation, boolean notify) { throw new UnsupportedOperationException(); }
	public void updateNeighbors(BlockPos pos, Block sourceBlock, Direction except, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	private void enqueue(BlockPos pos, ChainRestrictedNeighborUpdater.Entry entry) { throw new UnsupportedOperationException(); }
	private void runQueuedUpdates() { throw new UnsupportedOperationException(); }
	interface Entry {
		boolean update(World world);
		void runCallback(Consumer<BlockPos> callback);
	}
	record SimpleEntry(BlockPos pos, Block sourceBlock, WireOrientation orientation) implements ChainRestrictedNeighborUpdater.Entry {
		public boolean update(World world) { throw new UnsupportedOperationException(); }
		public void runCallback(Consumer<BlockPos> callback) { throw new UnsupportedOperationException(); }
	}
	static final class SixWayEntry implements ChainRestrictedNeighborUpdater.Entry {
		private BlockPos pos;
		private Block sourceBlock;
		private WireOrientation orientation;
		private Direction except;
		private int currentDirectionIndex;
		public SixWayEntry(BlockPos pos, Block sourceBlock, WireOrientation orientation, Direction except) { throw new UnsupportedOperationException(); }
		public boolean update(World world) { throw new UnsupportedOperationException(); }
		public void runCallback(Consumer<BlockPos> callback) { throw new UnsupportedOperationException(); }
		public SixWayEntry() {}
	}
	record StateReplacementEntry(Direction direction, BlockState neighborState, BlockPos pos, BlockPos neighborPos, int updateFlags, int updateLimit) implements ChainRestrictedNeighborUpdater.Entry {
		public boolean update(World world) { throw new UnsupportedOperationException(); }
		public void runCallback(Consumer<BlockPos> callback) { throw new UnsupportedOperationException(); }
	}
	record StatefulEntry(BlockState state, BlockPos pos, Block sourceBlock, WireOrientation orientation, boolean movedByPiston) implements ChainRestrictedNeighborUpdater.Entry {
		public boolean update(World world) { throw new UnsupportedOperationException(); }
		public void runCallback(Consumer<BlockPos> callback) { throw new UnsupportedOperationException(); }
	}
	public ChainRestrictedNeighborUpdater() {}
}
