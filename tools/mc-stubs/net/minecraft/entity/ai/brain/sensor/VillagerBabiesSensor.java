package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.LivingTargetCache;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.server.world.ServerWorld;
import java.util.List;
import java.util.Set;

public class VillagerBabiesSensor extends Sensor<LivingEntity> {
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	private List<LivingEntity> getVisibleVillagerBabies(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private boolean isVillagerBaby(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private LivingTargetCache getVisibleMobs(LivingEntity entity) { throw new UnsupportedOperationException(); }
}
