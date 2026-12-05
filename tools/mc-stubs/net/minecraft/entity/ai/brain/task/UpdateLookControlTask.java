package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;

public class UpdateLookControlTask extends MultiTickTask<MobEntity> {
	public UpdateLookControlTask(int minRunTime, int maxRunTime) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	public UpdateLookControlTask() {}
}
