package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.server.world.ServerWorld;
import java.util.Set;

public class DummySensor extends Sensor<LivingEntity> {
	protected void sense(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
}
