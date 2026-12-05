package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.server.world.ServerWorld;

public class CroakTask extends MultiTickTask<FrogEntity> {
	private static int MAX_RUN_TICK;
	private static int RUN_TIME;
	private int runningTicks;
	public CroakTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, FrogEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, FrogEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, FrogEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, FrogEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, FrogEntity entity, long time) { throw new UnsupportedOperationException(); }
}
