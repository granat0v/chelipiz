package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.LivingTargetCache;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.server.world.ServerWorld;
import java.util.Optional;
import java.util.Set;

public abstract class NearestVisibleLivingEntitySensor extends Sensor<LivingEntity> {
	protected abstract boolean matches(ServerWorld world, LivingEntity entity, LivingEntity target);
	protected abstract MemoryModuleType<LivingEntity> getOutputMemoryModule();
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	private Optional<LivingEntity> getNearestVisibleLivingEntity(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	protected Optional<LivingTargetCache> getVisibleLivingEntities(LivingEntity entity) { throw new UnsupportedOperationException(); }
}
