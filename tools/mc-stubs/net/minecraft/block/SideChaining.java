package net.minecraft.block;

import net.minecraft.block.enums.SideChainPart;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldAccess;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public interface SideChaining {
	SideChainPart getSideChainPart(BlockState state);
	BlockState withSideChainPart(BlockState state, SideChainPart sideChainPart);
	Direction getFacing(BlockState state);
	boolean canChainWith(BlockState state);
	int getMaxSideChainLength();
	default List<BlockPos> getPositionsInChain(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void forEachNeighborTowards(IntFunction<SideChaining.Neighbor> neighborGetter, SideChainPart part, Consumer<BlockPos> posConsumer) { throw new UnsupportedOperationException(); }
	default void disconnectNeighbors(WorldAccess world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	default void connectNeighbors(WorldAccess world, BlockPos pos, BlockState state, BlockState oldState) { throw new UnsupportedOperationException(); }
	private boolean canAddChainLength(int chainLength, int toAdd) { throw new UnsupportedOperationException(); }
	private boolean isAlreadyConnected(BlockState state, BlockState oldState) { throw new UnsupportedOperationException(); }
	private SideChaining.Neighbors getNeighbors(WorldAccess world, BlockPos pos, Direction facing) { throw new UnsupportedOperationException(); }
	default void setSideChainPart(WorldAccess world, BlockPos pos, SideChainPart part) { throw new UnsupportedOperationException(); }
	public record EmptyNeighbor(BlockPos pos) implements SideChaining.Neighbor {
		public boolean isChained() { throw new UnsupportedOperationException(); }
		public boolean isNotCenter() { throw new UnsupportedOperationException(); }
		public boolean isCenterOr(SideChainPart part) { throw new UnsupportedOperationException(); }
	}
	public interface Neighbor {
		BlockPos pos();
		boolean isChained();
		boolean isNotCenter();
		boolean isCenterOr(SideChainPart part);
		default void connectToRight() { throw new UnsupportedOperationException(); }
		default void connectToLeft() { throw new UnsupportedOperationException(); }
		default void disconnectFromRight() { throw new UnsupportedOperationException(); }
		default void disconnectFromLeft() { throw new UnsupportedOperationException(); }
	}
	public record Neighbors(SideChaining block, WorldAccess world, Direction facing, BlockPos center, Map<BlockPos, SideChaining.Neighbor> cache) {
		private boolean canChainWith(BlockState state) { throw new UnsupportedOperationException(); }
		private SideChaining.Neighbor createNeighbor(BlockPos pos) { throw new UnsupportedOperationException(); }
		private SideChaining.Neighbor getOrCreateNeighbor(Direction direction, Integer distance) { throw new UnsupportedOperationException(); }
		public SideChaining.Neighbor getLeftNeighbor(int distance) { throw new UnsupportedOperationException(); }
		public SideChaining.Neighbor getRightNeighbor(int distance) { throw new UnsupportedOperationException(); }
		public SideChaining.Neighbor getLeftNeighbor() { throw new UnsupportedOperationException(); }
		public SideChaining.Neighbor getRightNeighbor() { throw new UnsupportedOperationException(); }
	}
	public record SideChainNeighbor(WorldAccess level, SideChaining block, BlockPos pos, SideChainPart part) implements SideChaining.Neighbor {
		public boolean isChained() { throw new UnsupportedOperationException(); }
		public boolean isNotCenter() { throw new UnsupportedOperationException(); }
		public boolean isCenterOr(SideChainPart part) { throw new UnsupportedOperationException(); }
		public void connectToRight() { throw new UnsupportedOperationException(); }
		public void connectToLeft() { throw new UnsupportedOperationException(); }
		public void disconnectFromRight() { throw new UnsupportedOperationException(); }
		public void disconnectFromLeft() { throw new UnsupportedOperationException(); }
	}
}
