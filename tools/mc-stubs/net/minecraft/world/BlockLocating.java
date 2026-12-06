package net.minecraft.world;

import com.google.common.annotations.VisibleForTesting;
import org.apache.commons.lang3.tuple.Pair;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntStack;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import java.util.Optional;
import java.util.function.Predicate;

public class BlockLocating {
	public static BlockLocating.Rectangle getLargestRectangle(BlockPos center, Direction.Axis primaryAxis, int primaryMaxBlocks, Direction.Axis secondaryAxis, int secondaryMaxBlocks, Predicate<BlockPos> predicate) { throw new UnsupportedOperationException(); }
	private static int moveWhile(Predicate<BlockPos> predicate, BlockPos.Mutable pos, Direction direction, int max) { throw new UnsupportedOperationException(); }
	static Pair<BlockLocating.IntBounds, Integer> findLargestRectangle(int[] heights) { throw new UnsupportedOperationException(); }
	public static Optional<BlockPos> findColumnEnd(BlockView world, BlockPos pos, Block intermediateBlock, Direction direction, Block endBlock) { throw new UnsupportedOperationException(); }
	public static class IntBounds {
		public int min;
		public int max;
		public IntBounds(int min, int max) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public IntBounds() {}
	}
	public static class Rectangle {
		public BlockPos lowerLeft;
		public int width;
		public int height;
		public Rectangle(BlockPos lowerLeft, int width, int height) { throw new UnsupportedOperationException(); }
		public Rectangle() {}
	}
}
