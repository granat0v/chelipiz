package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import java.util.Optional;

public class ForgetAttackTargetTask {
	private static int REMEMBER_TIME;
	public static <E extends MobEntity>Task<E> create(ForgetAttackTargetTask.ForgetCallback<E> callback) { throw new UnsupportedOperationException(); }
	public static <E extends MobEntity>Task<E> create(ForgetAttackTargetTask.AlternativeCondition condition) { throw new UnsupportedOperationException(); }
	public static <E extends MobEntity>Task<E> create() { throw new UnsupportedOperationException(); }
	public static <E extends MobEntity>Task<E> create(ForgetAttackTargetTask.AlternativeCondition condition, ForgetAttackTargetTask.ForgetCallback<E> callback, boolean shouldForgetIfTargetUnreachable) { throw new UnsupportedOperationException(); }
	private static boolean cannotReachTarget(LivingEntity entity, Optional<Long> lastReachTime) { throw new UnsupportedOperationException(); }
	public interface AlternativeCondition {
		boolean test(ServerWorld world, LivingEntity target);
	}
	public interface ForgetCallback<E> {
		void accept(ServerWorld world, E entity, LivingEntity target);
	}
}
