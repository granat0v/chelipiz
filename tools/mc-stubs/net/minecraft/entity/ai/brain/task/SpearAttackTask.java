package net.minecraft.entity.ai.brain.task;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.server.world.ServerWorld;
import org.jspecify.annotations.Nullable;
import java.util.Map;

public class SpearAttackTask extends MultiTickTask<PathAwareEntity> {
	private double speed;
	private float squaredAttackRange;
	public SpearAttackTask(double speed, float attackRange) { throw new UnsupportedOperationException(); }
	private boolean canRun(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	private LivingEntity getAttackTarget(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	private boolean isTargetOutOfRange(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean isTimeLimitExceeded(long time) { throw new UnsupportedOperationException(); }
	public SpearAttackTask() {}
}
