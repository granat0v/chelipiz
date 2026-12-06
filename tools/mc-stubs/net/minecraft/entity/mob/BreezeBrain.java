package net.minecraft.entity.mob;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Unit;
import java.util.List;
import java.util.Set;

public class BreezeBrain {
	public static float WALK_SPEED;
	public static float JUMP_SPEED;
	public static float ATTACK_SPEED;
	public static float ATTACK_RANGE;
	static List<SensorType<? extends Sensor<? super BreezeEntity>>> SENSORS;
	static List<MemoryModuleType<?>> MEMORY_MODULES;
	private static int TIME_BEFORE_FORGETTING_TARGET;
	protected static Brain<?> create(BreezeEntity breeze, Brain<BreezeEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreTasks(Brain<BreezeEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleTasks(Brain<BreezeEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addFightTasks(BreezeEntity breeze, Brain<BreezeEntity> brain) { throw new UnsupportedOperationException(); }
	static void updateActivities(BreezeEntity breeze) { throw new UnsupportedOperationException(); }
	public static class SlideAroundTask extends MoveToTargetTask {
		public SlideAroundTask(int minRunTime, int maxRunTime) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, MobEntity mobEntity, long l) { throw new UnsupportedOperationException(); }
		protected void finishRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) { throw new UnsupportedOperationException(); }
		public SlideAroundTask() {}
	}
}
