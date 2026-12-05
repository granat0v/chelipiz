package net.minecraft.entity.ai.pathing;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.chunk.ChunkCache;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class BirdPathNodeMaker extends LandPathNodeMaker {
	private static float SMALL_ENTITY_SIZE_THRESHOLD;
	private static float ESCAPE_BOX_EXPANSION;
	private static int ESCAPE_RANDOM_POSITIONS_COUNT;
	private Long2ObjectMap<PathNodeType> pathNodes;
	public void init(ChunkCache cachedWorld, MobEntity entity) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public PathNode getStart() { throw new UnsupportedOperationException(); }
	protected boolean canPathThrough(BlockPos pos) { throw new UnsupportedOperationException(); }
	public TargetPathNode getNode(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public int getSuccessors(PathNode[] successors, PathNode node) { throw new UnsupportedOperationException(); }
	private boolean isPassable(PathNode node) { throw new UnsupportedOperationException(); }
	private boolean unvisited(PathNode node) { throw new UnsupportedOperationException(); }
	protected PathNode getPassableNode(int x, int y, int z) { throw new UnsupportedOperationException(); }
	protected PathNodeType getNodeType(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) { throw new UnsupportedOperationException(); }
	private Iterable<BlockPos> getPotentialEscapePositions(MobEntity entity) { throw new UnsupportedOperationException(); }
}
