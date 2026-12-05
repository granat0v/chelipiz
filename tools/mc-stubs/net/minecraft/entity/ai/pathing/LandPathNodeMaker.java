package net.minecraft.entity.ai.pathing;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import net.minecraft.block.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.chunk.ChunkCache;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.Set;

public class LandPathNodeMaker extends PathNodeMaker {
	public static double Y_OFFSET;
	private static double MIN_STEP_HEIGHT;
	private Long2ObjectMap<PathNodeType> nodeTypes;
	private Object2BooleanMap<Box> collidedBoxes;
	private PathNode[] successors;
	public void init(ChunkCache cachedWorld, MobEntity entity) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public PathNode getStart() { throw new UnsupportedOperationException(); }
	protected PathNode getStart(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canPathThrough(BlockPos pos) { throw new UnsupportedOperationException(); }
	public TargetPathNode getNode(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public int getSuccessors(PathNode[] successors, PathNode node) { throw new UnsupportedOperationException(); }
	protected boolean isValidAdjacentSuccessor(PathNode node, PathNode successor) { throw new UnsupportedOperationException(); }
	protected boolean isValidDiagonalSuccessor(PathNode xNode, PathNode zNode, PathNode xDiagNode) { throw new UnsupportedOperationException(); }
	protected boolean isValidDiagonalSuccessor(PathNode node) { throw new UnsupportedOperationException(); }
	private static boolean isBlocked(PathNodeType nodeType) { throw new UnsupportedOperationException(); }
	private boolean isBlocked(PathNode node) { throw new UnsupportedOperationException(); }
	protected double getFeetY(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static double getFeetY(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean isAmphibious() { throw new UnsupportedOperationException(); }
	protected PathNode getPathNode(int x, int y, int z, int maxYStep, double lastFeetY, Direction direction, PathNodeType nodeType) { throw new UnsupportedOperationException(); }
	private double getStepHeight() { throw new UnsupportedOperationException(); }
	private PathNode getNodeWith(int x, int y, int z, PathNodeType type, float penalty) { throw new UnsupportedOperationException(); }
	private PathNode getBlockedNode(int x, int y, int z) { throw new UnsupportedOperationException(); }
	private PathNode getNodeWith(int x, int y, int z, PathNodeType type) { throw new UnsupportedOperationException(); }
	private PathNode getJumpOnTopNode(int x, int y, int z, int maxYStep, double lastFeetY, Direction direction, PathNodeType nodeType, BlockPos.Mutable mutablePos) { throw new UnsupportedOperationException(); }
	private PathNode getNonWaterNodeBelow(int x, int y, int z, PathNode node) { throw new UnsupportedOperationException(); }
	private PathNode getOpenNode(int x, int y, int z) { throw new UnsupportedOperationException(); }
	private boolean checkBoxCollision(Box box) { throw new UnsupportedOperationException(); }
	protected PathNodeType getNodeType(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public PathNodeType getNodeType(PathContext context, int x, int y, int z, MobEntity mob) { throw new UnsupportedOperationException(); }
	public Set<PathNodeType> getCollidingNodeTypes(PathContext context, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public static PathNodeType getLandNodeType(MobEntity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static PathNodeType getLandNodeType(PathContext context, BlockPos.Mutable pos) { throw new UnsupportedOperationException(); }
	public static PathNodeType getNodeTypeFromNeighbors(PathContext context, int x, int y, int z, PathNodeType fallback) { throw new UnsupportedOperationException(); }
	protected static PathNodeType getCommonNodeType(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
}
