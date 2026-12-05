package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.server.world.ServerWorld;
import java.util.Optional;

public class TickCooldownTask extends MultiTickTask<LivingEntity> {
	private MemoryModuleType<Integer> cooldownModule;
	public TickCooldownTask(MemoryModuleType<Integer> cooldownModule) { throw new UnsupportedOperationException(); }
	private Optional<Integer> getRemainingCooldownTicks(LivingEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean isTimeLimitExceeded(long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
	public TickCooldownTask() {}
}
