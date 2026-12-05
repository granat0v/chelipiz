package net.minecraft.entity.ai.pathing;

import it.unimi.dsi.fastutil.HashCommon;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.jspecify.annotations.Nullable;

public class PathNodeTypeCache {
	private static int CACHE_SIZE;
	private static int CACHE_MASK;
	private long[] positions;
	private PathNodeType[] cache;
	public PathNodeType add(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private PathNodeType get(int index, long pos) { throw new UnsupportedOperationException(); }
	private PathNodeType compute(BlockView world, BlockPos pos, int index, long longPos) { throw new UnsupportedOperationException(); }
	public void invalidate(BlockPos pos) { throw new UnsupportedOperationException(); }
	private static int hash(long pos) { throw new UnsupportedOperationException(); }
}
