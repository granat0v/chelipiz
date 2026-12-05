package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.LivingTargetCache;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import java.util.Optional;
import java.util.function.Predicate;

public class LookAtMobWithIntervalTask {
	public static Task<LivingEntity> follow(float maxDistance, UniformIntProvider interval) { throw new UnsupportedOperationException(); }
	public static Task<LivingEntity> follow(EntityType<?> type, float maxDistance, UniformIntProvider interval) { throw new UnsupportedOperationException(); }
	private static Task<LivingEntity> follow(float maxDistance, UniformIntProvider interval, Predicate<LivingEntity> predicate) { throw new UnsupportedOperationException(); }
	public static final class Interval {
		private UniformIntProvider interval;
		private int remainingTicks;
		public Interval(UniformIntProvider interval) { throw new UnsupportedOperationException(); }
		public boolean shouldRun(Random random) { throw new UnsupportedOperationException(); }
		public Interval() {}
	}
}
