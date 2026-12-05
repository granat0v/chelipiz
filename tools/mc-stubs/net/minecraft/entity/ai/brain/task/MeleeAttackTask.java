package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.LivingTargetCache;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Hand;
import java.util.function.Predicate;

public class MeleeAttackTask {
	public static <T extends MobEntity>SingleTickTask<T> create(int cooldown) { throw new UnsupportedOperationException(); }
	public static <T extends MobEntity>SingleTickTask<T> create(Predicate<T> targetPredicate, int cooldown) { throw new UnsupportedOperationException(); }
	private static boolean isHoldingUsableRangedWeapon(MobEntity mob) { throw new UnsupportedOperationException(); }
}
