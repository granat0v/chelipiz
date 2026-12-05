package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.server.world.ServerWorld;

public class PanicTask extends MultiTickTask<VillagerEntity> {
	private static long GOLEM_SUMMON_INTERVAL;
	public PanicTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	public static boolean isHostileNearby(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public static boolean wasHurt(LivingEntity entity) { throw new UnsupportedOperationException(); }
}
