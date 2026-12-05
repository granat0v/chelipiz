package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;

public abstract class SingleTickTask<E> implements Task<E>, TaskRunnable<E> {
	private MultiTickTask.Status status;
	public final MultiTickTask.Status getStatus() { throw new UnsupportedOperationException(); }
	public final boolean tryStarting(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	public final void tick(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	public final void stop(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
}
