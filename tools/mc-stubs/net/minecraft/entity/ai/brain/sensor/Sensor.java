package net.minecraft.entity.ai.brain.sensor;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.random.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiPredicate;

public abstract class Sensor<E> {
	private static Random RANDOM;
	private static int DEFAULT_RUN_TIME;
	private static int BASE_MAX_DISTANCE;
	private static TargetPredicate TARGET_PREDICATE;
	private static TargetPredicate TARGET_PREDICATE_IGNORE_DISTANCE_SCALING;
	private static TargetPredicate ATTACKABLE_TARGET_PREDICATE;
	private static TargetPredicate ATTACKABLE_TARGET_PREDICATE_IGNORE_DISTANCE_SCALING;
	private static TargetPredicate ATTACKABLE_TARGET_PREDICATE_IGNORE_VISIBILITY;
	private static TargetPredicate ATTACKABLE_TARGET_PREDICATE_IGNORE_VISIBILITY_OR_DISTANCE_SCALING;
	private int senseInterval;
	private long lastSenseTime;
	public Sensor(int senseInterval) { throw new UnsupportedOperationException(); }
	public Sensor() { throw new UnsupportedOperationException(); }
	public final void tick(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	private void updateRange(E entity) { throw new UnsupportedOperationException(); }
	protected abstract void sense(ServerWorld world, E entity);
	public abstract Set<MemoryModuleType<?>> getOutputMemoryModules();
	public static boolean testTargetPredicate(ServerWorld world, LivingEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	public static boolean testAttackableTargetPredicate(ServerWorld world, LivingEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	public static BiPredicate<ServerWorld, LivingEntity> hasTargetBeenAttackableRecently(LivingEntity entity, int ticks) { throw new UnsupportedOperationException(); }
	public static boolean testAttackableTargetPredicateIgnoreVisibility(ServerWorld world, LivingEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	static <T, U>BiPredicate<T, U> hasPredicatePassedRecently(int times, BiPredicate<T, U> predicate) { throw new UnsupportedOperationException(); }
}
