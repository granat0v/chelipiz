package net.minecraft.entity.ai.brain.task;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Map;

public class SpearFleeTask extends MultiTickTask<PathAwareEntity> {
	public static int MIN_FLEE_DISTANCE;
	public static int MAX_FLEE_DISTANCE;
	public static int RUN_TIME;
	private double speed;
	public SpearFleeTask(double speedFactor) { throw new UnsupportedOperationException(); }
	private LivingEntity getAttackTarget(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private boolean shouldAttack(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	public SpearFleeTask() {}
}
