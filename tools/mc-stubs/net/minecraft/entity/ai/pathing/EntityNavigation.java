package net.minecraft.entity.ai.pathing;

import com.google.common.collect.ImmutableSet;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.debug.SubscriberTracker;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkCache;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import org.jspecify.annotations.Nullable;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public abstract class EntityNavigation {
	private static int RECALCULATE_COOLDOWN;
	private static int PATH_TIMEOUT_TICKS;
	private static float PATH_TIMEOUT_DISTANCE_FACTOR;
	protected MobEntity entity;
	protected World world;
	protected Path currentPath;
	protected double speed;
	protected int tickCount;
	protected int pathStartTime;
	protected Vec3d pathStartPos;
	protected Vec3i lastNodePosition;
	protected long currentNodeMs;
	protected long lastActiveTickMs;
	protected double currentNodeTimeout;
	protected float nodeReachProximity;
	protected boolean inRecalculationCooldown;
	protected long lastRecalculateTime;
	protected PathNodeMaker nodeMaker;
	private BlockPos currentTarget;
	private int currentDistance;
	private float rangeMultiplier;
	private PathNodeNavigator pathNodeNavigator;
	private boolean nearPathStartPos;
	private float maxFollowRange;
	public EntityNavigation(MobEntity entity, World world) { throw new UnsupportedOperationException(); }
	public void updateRange() { throw new UnsupportedOperationException(); }
	public void setMaxFollowRange(float maxFollowRange) { throw new UnsupportedOperationException(); }
	private float getMaxFollowRange() { throw new UnsupportedOperationException(); }
	public void resetRangeMultiplier() { throw new UnsupportedOperationException(); }
	public void setRangeMultiplier(float rangeMultiplier) { throw new UnsupportedOperationException(); }
	public BlockPos getTargetPos() { throw new UnsupportedOperationException(); }
	protected abstract PathNodeNavigator createPathNodeNavigator(int range);
	public void setSpeed(double speed) { throw new UnsupportedOperationException(); }
	public void recalculatePath() { throw new UnsupportedOperationException(); }
	public final Path findPathTo(double x, double y, double z, int distance) { throw new UnsupportedOperationException(); }
	public Path findPathToAny(Stream<BlockPos> positions, int distance) { throw new UnsupportedOperationException(); }
	public Path findPathTo(Set<BlockPos> positions, int distance) { throw new UnsupportedOperationException(); }
	public Path findPathTo(BlockPos target, int distance) { throw new UnsupportedOperationException(); }
	public Path findPathTo(BlockPos target, int minDistance, int maxDistance) { throw new UnsupportedOperationException(); }
	public Path findPathTo(Entity entity, int distance) { throw new UnsupportedOperationException(); }
	protected Path findPathTo(Set<BlockPos> positions, int range, boolean useHeadPos, int distance) { throw new UnsupportedOperationException(); }
	protected Path findPathToAny(Set<BlockPos> positions, int range, boolean useHeadPos, int distance, float followRange) { throw new UnsupportedOperationException(); }
	public boolean startMovingTo(double x, double y, double z, double speed) { throw new UnsupportedOperationException(); }
	public boolean startMovingTo(double x, double y, double z, int distance, double speed) { throw new UnsupportedOperationException(); }
	public boolean startMovingTo(Entity entity, double speed) { throw new UnsupportedOperationException(); }
	public boolean startMovingAlong(Path path, double speed) { throw new UnsupportedOperationException(); }
	public Path getCurrentPath() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected double adjustTargetY(Vec3d pos) { throw new UnsupportedOperationException(); }
	protected void continueFollowingPath() { throw new UnsupportedOperationException(); }
	private boolean shouldJumpToNextNode(Vec3d currentPos) { throw new UnsupportedOperationException(); }
	protected void checkTimeouts(Vec3d currentPos) { throw new UnsupportedOperationException(); }
	private void resetNodeAndStop() { throw new UnsupportedOperationException(); }
	private void resetNode() { throw new UnsupportedOperationException(); }
	public boolean isIdle() { throw new UnsupportedOperationException(); }
	public boolean isFollowingPath() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	protected abstract Vec3d getPos();
	protected abstract boolean isAtValidPosition();
	protected void adjustPath() { throw new UnsupportedOperationException(); }
	protected boolean canPathDirectlyThrough(Vec3d origin, Vec3d target) { throw new UnsupportedOperationException(); }
	public boolean canJumpToNext(PathNodeType nodeType) { throw new UnsupportedOperationException(); }
	protected static boolean doesNotCollide(MobEntity entity, Vec3d startPos, Vec3d entityPos, boolean includeFluids) { throw new UnsupportedOperationException(); }
	public boolean isValidPosition(BlockPos pos) { throw new UnsupportedOperationException(); }
	public PathNodeMaker getNodeMaker() { throw new UnsupportedOperationException(); }
	public void setCanSwim(boolean canSwim) { throw new UnsupportedOperationException(); }
	public boolean canSwim() { throw new UnsupportedOperationException(); }
	public boolean shouldRecalculatePath(BlockPos pos) { throw new UnsupportedOperationException(); }
	public float getNodeReachProximity() { throw new UnsupportedOperationException(); }
	public boolean isNearPathStartPos() { throw new UnsupportedOperationException(); }
	public abstract boolean canControlOpeningDoors();
	public void setCanOpenDoors(boolean canOpenDoors) { throw new UnsupportedOperationException(); }
	public EntityNavigation() {}
}
