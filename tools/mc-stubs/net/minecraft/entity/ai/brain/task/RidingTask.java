package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import java.util.function.BiPredicate;

public class RidingTask {
	public static <E extends LivingEntity>Task<E> create(int range, BiPredicate<E, Entity> alternativeRideCondition) { throw new UnsupportedOperationException(); }
	private static boolean canRideTarget(LivingEntity entity, Entity vehicle, int range) { throw new UnsupportedOperationException(); }
}
