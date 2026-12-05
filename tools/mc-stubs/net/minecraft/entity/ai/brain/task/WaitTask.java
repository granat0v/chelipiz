package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;

public class WaitTask implements Task<LivingEntity> {
	private int minRunTime;
	private int maxRunTime;
	private MultiTickTask.Status status;
	private long waitUntil;
	public WaitTask(int minRunTime, int maxRunTime) { throw new UnsupportedOperationException(); }
	public MultiTickTask.Status getStatus() { throw new UnsupportedOperationException(); }
	public final boolean tryStarting(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
	public final void tick(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
	public final void stop(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public WaitTask() {}
}
