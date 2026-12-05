package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import java.util.function.Function;
import java.util.function.Predicate;

public class GoToLookTargetTask {
	public static SingleTickTask<LivingEntity> create(float speed, int completionRange) { throw new UnsupportedOperationException(); }
	public static SingleTickTask<LivingEntity> create(Predicate<LivingEntity> predicate, Function<LivingEntity, Float> speed, int completionRange) { throw new UnsupportedOperationException(); }
}
