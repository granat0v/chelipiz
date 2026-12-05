package net.minecraft.entity.ai.pathing;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.profiler.SampleType;
import net.minecraft.world.chunk.ChunkCache;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PathNodeNavigator {
	private static float TARGET_DISTANCE_MULTIPLIER;
	private PathNode[] successors;
	private int range;
	private PathNodeMaker pathNodeMaker;
	private PathMinHeap minHeap;
	private BooleanSupplier shouldSendDebugData;
	public PathNodeNavigator(PathNodeMaker pathNodeMaker, int range) { throw new UnsupportedOperationException(); }
	public void setShouldSendDebugData(BooleanSupplier shouldSendDebugData) { throw new UnsupportedOperationException(); }
	public void setRange(int range) { throw new UnsupportedOperationException(); }
	public Path findPathToAny(ChunkCache world, MobEntity mob, Set<BlockPos> positions, float followRange, int distance, float rangeMultiplier) { throw new UnsupportedOperationException(); }
	private Path findPathToAny(PathNode startNode, Map<TargetPathNode, BlockPos> positions, float followRange, int distance, float rangeMultiplier) { throw new UnsupportedOperationException(); }
	protected float getDistance(PathNode a, PathNode b) { throw new UnsupportedOperationException(); }
	private float calculateDistances(PathNode node, Set<TargetPathNode> targets) { throw new UnsupportedOperationException(); }
	private Path createPath(PathNode endNode, BlockPos target, boolean reachesTarget) { throw new UnsupportedOperationException(); }
	public PathNodeNavigator() {}
}
