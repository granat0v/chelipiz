package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.mob.BreezeEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.Map;

public class BreezeSlideTowardsTargetTask extends MultiTickTask<BreezeEntity> {
	private static float SLIDE_WALK_SPEED;
	private static int SLIDE_COMPLETION_RANGE;
	private static int FLEE_HORIZONTAL_RANGE;
	private static int FLEE_VERTICAL_RANGE;
	private static double MEDIUM_RANGE_MIN;
	private static double MEDIUM_RANGE_MAX;
	public BreezeSlideTowardsTargetTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, BreezeEntity entity) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
	private static Vec3d getRandomPosInMediumRange(BreezeEntity breeze, LivingEntity target) { throw new UnsupportedOperationException(); }
}
