package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.LivingTargetCache;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.mob.MobEntity;
import java.util.Optional;
import java.util.function.Function;

public class RangedApproachTask {
	private static int WEAPON_REACH_REDUCTION;
	public static Task<MobEntity> create(float speed) { throw new UnsupportedOperationException(); }
	public static Task<MobEntity> create(Function<LivingEntity, Float> speed) { throw new UnsupportedOperationException(); }
}
