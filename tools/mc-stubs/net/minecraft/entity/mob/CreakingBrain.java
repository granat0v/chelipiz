package net.minecraft.entity.mob;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import java.util.List;
import java.util.Optional;

public class CreakingBrain {
	protected static ImmutableList<? extends SensorType<? extends Sensor<? super CreakingEntity>>> SENSORS;
	protected static ImmutableList<? extends MemoryModuleType<?>> MEMORY_MODULES;
	static void addCoreTasks(Brain<CreakingEntity> brain) { throw new UnsupportedOperationException(); }
	static void addIdleTasks(Brain<CreakingEntity> brain) { throw new UnsupportedOperationException(); }
	static void addFightTasks(CreakingEntity creaking, Brain<CreakingEntity> brain) { throw new UnsupportedOperationException(); }
	private static boolean canTarget(CreakingEntity creaking, LivingEntity target) { throw new UnsupportedOperationException(); }
	public static Brain.Profile<CreakingEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	public static Brain<CreakingEntity> create(CreakingEntity creaking, Brain<CreakingEntity> brain) { throw new UnsupportedOperationException(); }
	public static void updateActivities(CreakingEntity creaking) { throw new UnsupportedOperationException(); }
}
