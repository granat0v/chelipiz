package net.minecraft.block.pattern;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.MoreObjects;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public class BlockPattern {
	private Predicate<CachedBlockPosition>[][][] pattern;
	private int depth;
	private int height;
	private int width;
	public BlockPattern(Predicate<CachedBlockPosition>[][][] pattern) { throw new UnsupportedOperationException(); }
	public int getDepth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public Predicate<CachedBlockPosition>[][][] getPattern() { throw new UnsupportedOperationException(); }
	public BlockPattern.Result testTransform(WorldView world, BlockPos frontTopLeft, Direction forwards, Direction up) { throw new UnsupportedOperationException(); }
	private BlockPattern.Result testTransform(BlockPos frontTopLeft, Direction forwards, Direction up, LoadingCache<BlockPos, CachedBlockPosition> cache) { throw new UnsupportedOperationException(); }
	public BlockPattern.Result searchAround(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static LoadingCache<BlockPos, CachedBlockPosition> makeCache(WorldView world, boolean forceLoad) { throw new UnsupportedOperationException(); }
	protected static BlockPos translate(BlockPos pos, Direction forwards, Direction up, int offsetLeft, int offsetDown, int offsetForwards) { throw new UnsupportedOperationException(); }
	static class BlockStateCacheLoader extends CacheLoader<BlockPos, CachedBlockPosition> {
		private WorldView world;
		private boolean forceLoad;
		public BlockStateCacheLoader(WorldView world, boolean forceLoad) { throw new UnsupportedOperationException(); }
		public CachedBlockPosition load(BlockPos blockPos) { throw new UnsupportedOperationException(); }
		public BlockStateCacheLoader() {}
	}
	public static class Result {
		private BlockPos frontTopLeft;
		private Direction forwards;
		private Direction up;
		private LoadingCache<BlockPos, CachedBlockPosition> cache;
		private int width;
		private int height;
		private int depth;
		public Result(BlockPos frontTopLeft, Direction forwards, Direction up, LoadingCache<BlockPos, CachedBlockPosition> cache, int width, int height, int depth) { throw new UnsupportedOperationException(); }
		public BlockPos getFrontTopLeft() { throw new UnsupportedOperationException(); }
		public Direction getForwards() { throw new UnsupportedOperationException(); }
		public Direction getUp() { throw new UnsupportedOperationException(); }
		public int getWidth() { throw new UnsupportedOperationException(); }
		public int getHeight() { throw new UnsupportedOperationException(); }
		public int getDepth() { throw new UnsupportedOperationException(); }
		public CachedBlockPosition translate(int offsetLeft, int offsetDown, int offsetForwards) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public Result() {}
	}
	public BlockPattern() {}
}
