package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.server.world.ServerWorld;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public class WardenAttackablesSensor extends NearestLivingEntitiesSensor<WardenEntity> {
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, WardenEntity entity) { throw new UnsupportedOperationException(); }
	private static Optional<LivingEntity> findNearestTarget(WardenEntity warden, Predicate<LivingEntity> filter) { throw new UnsupportedOperationException(); }
}
