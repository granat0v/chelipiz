package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.server.world.ServerWorld;

public class VillagerHostilesSensor extends NearestVisibleLivingEntitySensor {
	private static ImmutableMap<EntityType<?>, Float> SQUARED_DISTANCES_FOR_DANGER;
	protected boolean matches(ServerWorld world, LivingEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	private boolean isCloseEnoughForDanger(LivingEntity villager, LivingEntity target) { throw new UnsupportedOperationException(); }
	protected MemoryModuleType<LivingEntity> getOutputMemoryModule() { throw new UnsupportedOperationException(); }
	private boolean isHostile(LivingEntity entity) { throw new UnsupportedOperationException(); }
}
