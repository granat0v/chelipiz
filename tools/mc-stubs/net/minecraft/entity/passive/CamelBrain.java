package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import java.util.function.Predicate;

public class CamelBrain {
	private static float WALK_SPEED;
	private static float STROLL_SPEED;
	private static float TEMPT_SPEED;
	private static float WALK_TOWARD_ADULT_SPEED;
	private static float BREED_SPEED;
	private static UniformIntProvider WALK_TOWARD_ADULT_RANGE;
	private static ImmutableList<SensorType<? extends Sensor<? super CamelEntity>>> SENSORS;
	private static ImmutableList<MemoryModuleType<?>> MEMORY_MODULES;
	protected static void initialize(CamelEntity camel, Random random) { throw new UnsupportedOperationException(); }
	public static Brain.Profile<CamelEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected static Brain<?> create(Brain<CamelEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<CamelEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<CamelEntity> brain) { throw new UnsupportedOperationException(); }
	public static void updateActivities(CamelEntity camel) { throw new UnsupportedOperationException(); }
	public static class CamelWalkTask extends FleeTask<CamelEntity> {
		public CamelWalkTask(float f) { throw new UnsupportedOperationException(); }
		protected boolean shouldRun(ServerWorld serverWorld, CamelEntity camelEntity) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, CamelEntity camelEntity, long l) { throw new UnsupportedOperationException(); }
		public CamelWalkTask() {}
	}
	public static class SitOrStandTask extends MultiTickTask<CamelEntity> {
		private int lastTimeSinceLastPoseTick;
		public SitOrStandTask(int lastPoseSecondsDelta) { throw new UnsupportedOperationException(); }
		protected boolean shouldRun(ServerWorld serverWorld, CamelEntity camelEntity) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, CamelEntity camelEntity, long l) { throw new UnsupportedOperationException(); }
		public SitOrStandTask() {}
	}
}
