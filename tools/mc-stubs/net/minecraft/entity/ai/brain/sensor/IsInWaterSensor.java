package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Unit;
import java.util.Set;

public class IsInWaterSensor extends Sensor<LivingEntity> {
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
}
