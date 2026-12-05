package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.server.world.ServerWorld;
import java.util.Map;
import java.util.Map.Entry;

public abstract class MultiTickTask<E> implements Task<E> {
	public static int DEFAULT_RUN_TIME;
	protected Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryStates;
	private MultiTickTask.Status status;
	private long endTime;
	private int minRunTime;
	private int maxRunTime;
	public MultiTickTask(Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState) { throw new UnsupportedOperationException(); }
	public MultiTickTask(Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState, int runTime) { throw new UnsupportedOperationException(); }
	public MultiTickTask(Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState, int minRunTime, int maxRunTime) { throw new UnsupportedOperationException(); }
	public MultiTickTask.Status getStatus() { throw new UnsupportedOperationException(); }
	public final boolean tryStarting(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	public final void tick(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	public final void stop(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean isTimeLimitExceeded(long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	protected boolean hasRequiredMemoryState(E entity) { throw new UnsupportedOperationException(); }
	public enum Status {
		STOPPED, RUNNING;
	}
	public MultiTickTask() {}
}
