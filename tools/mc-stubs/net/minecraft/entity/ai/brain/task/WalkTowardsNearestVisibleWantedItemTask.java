package net.minecraft.entity.ai.brain.task;

import com.mojang.datafixers.kinds.K1;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.MemoryQueryResult;
import net.minecraft.entity.ai.brain.WalkTarget;
import java.util.function.Predicate;

public class WalkTowardsNearestVisibleWantedItemTask {
	public static Task<LivingEntity> create(float speed, boolean requiresWalkTarget, int radius) { throw new UnsupportedOperationException(); }
	public static <E extends LivingEntity>Task<E> create(Predicate<E> startCondition, float speed, boolean requiresWalkTarget, int radius) { throw new UnsupportedOperationException(); }
}
