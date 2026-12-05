package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import java.util.Optional;
import java.util.function.Function;

public class TemptTask extends MultiTickTask<PathAwareEntity> {
	public static int TEMPTATION_COOLDOWN_TICKS;
	public static double DEFAULT_STOP_DISTANCE;
	public static double LARGE_ENTITY_STOP_DISTANCE;
	private static int WALK_COMPLETION_RANGE;
	private Function<LivingEntity, Float> speed;
	private Function<LivingEntity, Double> stopDistanceGetter;
	private boolean useEyeHeight;
	public TemptTask(Function<LivingEntity, Float> speed) { throw new UnsupportedOperationException(); }
	public TemptTask(Function<LivingEntity, Float> speed, Function<LivingEntity, Double> stopDistanceGetter) { throw new UnsupportedOperationException(); }
	public TemptTask(Function<LivingEntity, Float> speed, Function<LivingEntity, Double> stopDistanceGetter, boolean useEyeHeight) { throw new UnsupportedOperationException(); }
	protected float getSpeed(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private Optional<PlayerEntity> getTemptingPlayer(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean isTimeLimitExceeded(long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	public TemptTask() {}
}
