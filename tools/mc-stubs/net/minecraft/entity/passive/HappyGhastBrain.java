package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import java.util.Set;

public class HappyGhastBrain {
	private static float STROLL_SPEED;
	private static float TEMPT_SPEED;
	private static float MOVE_TOWARDS_FRIENDLY_ENTITY_SPEED;
	private static double TEMPT_DISTANCE;
	private static UniformIntProvider MOVE_TOWARDS_FRIENDLY_ENTITY_RANGE;
	private static ImmutableList<SensorType<? extends Sensor<? super HappyGhastEntity>>> SENSORS;
	private static ImmutableList<MemoryModuleType<?>> MEMORY_MODULES;
	public static Brain.Profile<HappyGhastEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected static Brain<?> create(Brain<HappyGhastEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<HappyGhastEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<HappyGhastEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addPanicActivities(Brain<HappyGhastEntity> brain) { throw new UnsupportedOperationException(); }
	public static void updateActivities(HappyGhastEntity happyGhast) { throw new UnsupportedOperationException(); }
}
