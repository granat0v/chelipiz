package net.minecraft.entity.ai.pathing;

import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.chunk.ChunkCache;
import org.jspecify.annotations.Nullable;

public class AmphibiousPathNodeMaker extends LandPathNodeMaker {
	private static float WALKABLE_PENALTY_IN_WATER;
	private static float WATER_BORDER_PENALTY;
	private boolean penalizeDeepWater;
	private float oldWalkablePenalty;
	private float oldWaterBorderPenalty;
	public AmphibiousPathNodeMaker(boolean penalizeDeepWater) { throw new UnsupportedOperationException(); }
	public void init(ChunkCache cachedWorld, MobEntity entity) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public PathNode getStart() { throw new UnsupportedOperationException(); }
	public TargetPathNode getNode(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public int getSuccessors(PathNode[] successors, PathNode node) { throw new UnsupportedOperationException(); }
	private boolean isValidAquaticAdjacentSuccessor(PathNode node, PathNode successor) { throw new UnsupportedOperationException(); }
	protected boolean isAmphibious() { throw new UnsupportedOperationException(); }
	public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public AmphibiousPathNodeMaker() {}
}
