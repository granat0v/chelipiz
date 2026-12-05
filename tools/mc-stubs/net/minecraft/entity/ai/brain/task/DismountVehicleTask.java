package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;

public class DismountVehicleTask extends MultiTickTask<LivingEntity> {
	public DismountVehicleTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
}
