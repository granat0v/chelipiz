package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import java.util.Optional;

public class UpdateAttackTargetTask {
	public static <E extends MobEntity>Task<E> create(UpdateAttackTargetTask.TargetGetter<E> targetGetter) { throw new UnsupportedOperationException(); }
	public static <E extends MobEntity>Task<E> create(UpdateAttackTargetTask.StartCondition<E> condition, UpdateAttackTargetTask.TargetGetter<E> targetGetter) { throw new UnsupportedOperationException(); }
	public interface StartCondition<E> {
		boolean test(ServerWorld world, E entity);
	}
	public interface TargetGetter<E> {
		Optional<? extends LivingEntity> get(ServerWorld world, E entity);
	}
}
