package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import java.util.function.Predicate;

public class ForgetTask {
	public static <E extends LivingEntity>Task<E> create(Predicate<E> condition, MemoryModuleType<?> memory) { throw new UnsupportedOperationException(); }
}
