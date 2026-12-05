package net.minecraft.entity.ai.brain.task;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.KineticWeaponComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;

public class SpearChargeTask extends MultiTickTask<PathAwareEntity> {
	public static int MIN_CHARGE_DISTANCE;
	public static int MAX_CHARGE_DISTANCE;
	private double chargeStartSpeed;
	private double chargeSpeed;
	private float squaredMaxDistance;
	private float squaredChargeRange;
	public SpearChargeTask(double chargeStartSpeed, double chargeSpeed, float maxDistance, float chargeRange) { throw new UnsupportedOperationException(); }
	private LivingEntity getTarget(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private boolean shouldAttack(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private int getSpearUseTicks(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean isTimeLimitExceeded(long time) { throw new UnsupportedOperationException(); }
	public enum AdvanceState {
		APPROACH, CHARGING, RETREAT;
	}
	public SpearChargeTask() {}
}
