package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.WardenEntity;
import java.util.Optional;
import java.util.function.Function;

public class FindRoarTargetTask {
	public static <E extends WardenEntity>Task<E> create(Function<E, Optional<? extends LivingEntity>> targetFinder) { throw new UnsupportedOperationException(); }
}
