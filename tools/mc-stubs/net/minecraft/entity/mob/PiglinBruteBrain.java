package net.minecraft.entity.mob;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.GlobalPos;
import java.util.Optional;

public class PiglinBruteBrain {
	private static int ANGRY_AT_EXPIRY;
	private static int MELEE_ATTACK_COOLDOWN;
	private static double PATROL_SPEED;
	private static int PATROL_RADIUS;
	private static int HOME_RADIUS;
	private static float WALK_SPEED;
	private static int TASK_COOLDOWN_TICKS;
	private static int ANGER_TICKS;
	private static int ATTACK_COOLDOWN_TICKS;
	protected static Brain<?> create(PiglinBruteEntity piglinBrute, Brain<PiglinBruteEntity> brain) { throw new UnsupportedOperationException(); }
	protected static void setCurrentPosAsHome(PiglinBruteEntity piglinBrute) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(PiglinBruteEntity piglinBrute, Brain<PiglinBruteEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(PiglinBruteEntity piglinBrute, Brain<PiglinBruteEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addFightActivities(PiglinBruteEntity piglinBrute, Brain<PiglinBruteEntity> brain) { throw new UnsupportedOperationException(); }
	private static RandomTask<PiglinBruteEntity> getFollowTasks() { throw new UnsupportedOperationException(); }
	private static RandomTask<PiglinBruteEntity> getIdleTasks() { throw new UnsupportedOperationException(); }
	protected static void tick(PiglinBruteEntity piglinBrute) { throw new UnsupportedOperationException(); }
	private static boolean isTarget(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static Optional<? extends LivingEntity> getTarget(ServerWorld world, AbstractPiglinEntity piglin) { throw new UnsupportedOperationException(); }
	protected static void tryRevenge(ServerWorld world, PiglinBruteEntity piglinBrute, LivingEntity target) { throw new UnsupportedOperationException(); }
	protected static void setTarget(PiglinBruteEntity piglinBrute, LivingEntity target) { throw new UnsupportedOperationException(); }
	protected static void playSoundRandomly(PiglinBruteEntity piglinBrute) { throw new UnsupportedOperationException(); }
	private static void playSoundIfAngry(PiglinBruteEntity piglinBrute) { throw new UnsupportedOperationException(); }
}
