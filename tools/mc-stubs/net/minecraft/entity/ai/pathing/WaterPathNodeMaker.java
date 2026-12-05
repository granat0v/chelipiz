package net.minecraft.entity.ai.pathing;

import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.chunk.ChunkCache;
import org.jspecify.annotations.Nullable;
import java.util.Map;

public class WaterPathNodeMaker extends PathNodeMaker {
	private static float AIR_PENALTY;
	private boolean canJumpOutOfWater;
	private Long2ObjectMap<PathNodeType> nodePosToType;
	public WaterPathNodeMaker(boolean canJumpOutOfWater) { throw new UnsupportedOperationException(); }
	public void init(ChunkCache cachedWorld, MobEntity entity) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public PathNode getStart() { throw new UnsupportedOperationException(); }
	public TargetPathNode getNode(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public int getSuccessors(PathNode[] successors, PathNode node) { throw new UnsupportedOperationException(); }
	protected boolean hasNotVisited(PathNode node) { throw new UnsupportedOperationException(); }
	private static boolean hasPenalty(PathNode node) { throw new UnsupportedOperationException(); }
	protected PathNode getPassableNode(int x, int y, int z) { throw new UnsupportedOperationException(); }
	protected PathNodeType addPathNodePos(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public PathNodeType getNodeType(PathContext context, int x, int y, int z, MobEntity mob) { throw new UnsupportedOperationException(); }
	public WaterPathNodeMaker() {}
}
