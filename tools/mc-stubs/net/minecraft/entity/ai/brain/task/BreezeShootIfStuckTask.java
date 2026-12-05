package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.BreezeEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Unit;
import java.util.Map;

public class BreezeShootIfStuckTask extends MultiTickTask<BreezeEntity> {
	private static long SHOOT_DURATION;
	public BreezeShootIfStuckTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, BreezeEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
}
