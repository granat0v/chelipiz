package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.server.world.ServerWorld;

public class PlayDeadTask extends MultiTickTask<AxolotlEntity> {
	private static int REGENERATION_DURATION;
	private static int REGENERATION_AMPLIFIER;
	public PlayDeadTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, AxolotlEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, AxolotlEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, AxolotlEntity entity, long time) { throw new UnsupportedOperationException(); }
}
