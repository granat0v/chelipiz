package net.minecraft.entity.mob;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.entity.passive.NautilusBrain;
import net.minecraft.sound.SoundEvents;

public class ZombieNautilusBrain {
	private static float WALK_SPEED;
	private static float SWIM_SPEED;
	private static float FLEE_SPEED;
	private static float ATTACK_SPEED;
	private static int ATTACK_COOLDOWN_TICKS;
	private static double ATTACK_RANGE;
	private static double CHASE_RANGE;
	protected static ImmutableList<SensorType<? extends Sensor<? super ZombieNautilusEntity>>> SENSORS;
	protected static ImmutableList<MemoryModuleType<?>> MEMORY_MODULES;
	protected static Brain.Profile<ZombieNautilusEntity> createProfile() { throw new UnsupportedOperationException(); }
	protected static Brain<?> create(Brain<ZombieNautilusEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<ZombieNautilusEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<ZombieNautilusEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addFightActivities(Brain<ZombieNautilusEntity> brain) { throw new UnsupportedOperationException(); }
	public static void updateActivities(ZombieNautilusEntity nautilus) { throw new UnsupportedOperationException(); }
}
