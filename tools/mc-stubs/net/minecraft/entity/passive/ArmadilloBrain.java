package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import java.util.Map;
import java.util.Set;

public class ArmadilloBrain {
	private static float RUN_SPEED;
	private static float WALK_SPEED;
	private static float TEMPT_SPEED;
	private static float BREED_SPEED;
	private static float WALK_TO_ADULT_SPEED;
	private static double ADULT_TEMPT_DISTANCE;
	private static double BABY_TEMPT_DISTANCE;
	private static UniformIntProvider WALK_TOWARDS_CLOSEST_ADULT_RANGE;
	private static ImmutableList<SensorType<? extends Sensor<? super ArmadilloEntity>>> SENSOR_TYPES;
	private static ImmutableList<MemoryModuleType<?>> MEMORY_MODULE_TYPES;
	private static SingleTickTask<ArmadilloEntity> UNROLL_TASK;
	public static Brain.Profile<ArmadilloEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected static Brain<?> create(Brain<ArmadilloEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<ArmadilloEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<ArmadilloEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addPanicActivities(Brain<ArmadilloEntity> brain) { throw new UnsupportedOperationException(); }
	public static void updateActivities(ArmadilloEntity armadillo) { throw new UnsupportedOperationException(); }
	public static class RollUpTask extends MultiTickTask<ArmadilloEntity> {
		static int RUN_TIME_IN_TICKS;
		static int MIN_PEEK_TICKS;
		static int MAX_PEEK_TICKS;
		public int ticksUntilPeek;
		public boolean considerPeeking;
		public RollUpTask() { throw new UnsupportedOperationException(); }
		protected void keepRunning(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) { throw new UnsupportedOperationException(); }
		private int calculateTicksUntilPeek(ArmadilloEntity entity) { throw new UnsupportedOperationException(); }
		protected boolean shouldRun(ServerWorld serverWorld, ArmadilloEntity armadilloEntity) { throw new UnsupportedOperationException(); }
		protected boolean shouldKeepRunning(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) { throw new UnsupportedOperationException(); }
		protected void finishRunning(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) { throw new UnsupportedOperationException(); }
	}
	public static class UnrollAndFleeTask extends FleeTask<ArmadilloEntity> {
		public UnrollAndFleeTask(float f) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) { throw new UnsupportedOperationException(); }
		public UnrollAndFleeTask() {}
	}
}
