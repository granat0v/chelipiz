package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.world.ServerWorld;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class NearestPlayersSensor extends Sensor<LivingEntity> {
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	protected double getFollowRange(LivingEntity entity) { throw new UnsupportedOperationException(); }
}
