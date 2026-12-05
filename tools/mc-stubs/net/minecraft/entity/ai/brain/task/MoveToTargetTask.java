package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class MoveToTargetTask extends MultiTickTask<MobEntity> {
	private static int MAX_UPDATE_COUNTDOWN;
	private static double LOOK_TARGET_MOVED_DIST_SQ;
	private static int FALLBACK_SEARCH_RADIUS;
	private static int FALLBACK_SEARCH_HEIGHT;
	private static float FALLBACK_HALF_PI;
	private int pathUpdateCountdownTicks;
	private Path path;
	private BlockPos lookTargetPos;
	private float speed;
	public MoveToTargetTask() { throw new UnsupportedOperationException(); }
	public MoveToTargetTask(int minRunTime, int maxRunTime) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, MobEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	private boolean hasFinishedPath(MobEntity entity, WalkTarget walkTarget, long time) { throw new UnsupportedOperationException(); }
	private boolean hasReached(MobEntity entity, WalkTarget walkTarget) { throw new UnsupportedOperationException(); }
	private static boolean isTargetSpectator(WalkTarget target) { throw new UnsupportedOperationException(); }
}
