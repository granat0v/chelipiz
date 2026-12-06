package net.minecraft.entity.mob;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.*;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Unit;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import java.util.List;

public class WardenBrain {
	private static float STROLL_SPEED;
	private static float CELEBRATE_TIME;
	private static float RANGED_APPROACH_SPEED;
	private static int MELEE_ATTACK_INTERVAL;
	private static int DIG_DURATION;
	public static int EMERGE_DURATION;
	public static int ROAR_DURATION;
	private static int SNIFF_DURATION;
	public static int DIG_COOLDOWN;
	private static int DISTURBANCE_MEMORY_DURATION;
	private static List<SensorType<? extends Sensor<? super WardenEntity>>> SENSORS;
	private static List<MemoryModuleType<?>> MEMORY_MODULES;
	private static Task<WardenEntity> RESET_DIG_COOLDOWN_TASK;
	public static void updateActivities(WardenEntity warden) { throw new UnsupportedOperationException(); }
	protected static Brain<?> create(WardenEntity warden, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<WardenEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addEmergeActivities(Brain<WardenEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addDigActivities(Brain<WardenEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<WardenEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addInvestigateActivities(Brain<WardenEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addSniffActivities(Brain<WardenEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addRoarActivities(Brain<WardenEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addFightActivities(WardenEntity warden, Brain<WardenEntity> brain) { throw new UnsupportedOperationException(); }
	private static boolean isTargeting(WardenEntity warden, LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static void removeDeadSuspect(ServerWorld world, WardenEntity warden, LivingEntity target) { throw new UnsupportedOperationException(); }
	public static void resetDigCooldown(LivingEntity warden) { throw new UnsupportedOperationException(); }
	public static void lookAtDisturbance(WardenEntity warden, BlockPos pos) { throw new UnsupportedOperationException(); }
}
