package net.minecraft.entity.ai.brain;

import com.google.common.collect.Iterables;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.server.world.ServerWorld;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class LivingTargetCache {
	private static LivingTargetCache EMPTY;
	private List<LivingEntity> entities;
	private Predicate<LivingEntity> targetPredicate;
	public LivingTargetCache() { throw new UnsupportedOperationException(); }
	public LivingTargetCache(ServerWorld world, LivingEntity owner, List<LivingEntity> entities) { throw new UnsupportedOperationException(); }
	public static LivingTargetCache empty() { throw new UnsupportedOperationException(); }
	public Optional<LivingEntity> findFirst(Predicate<LivingEntity> predicate) { throw new UnsupportedOperationException(); }
	public Iterable<LivingEntity> iterate(Predicate<LivingEntity> predicate) { throw new UnsupportedOperationException(); }
	public Stream<LivingEntity> stream(Predicate<LivingEntity> predicate) { throw new UnsupportedOperationException(); }
	public boolean contains(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public boolean anyMatch(Predicate<LivingEntity> predicate) { throw new UnsupportedOperationException(); }
}
