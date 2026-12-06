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
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import java.util.List;
import java.util.Optional;

public class HoglinBrain {
	public static int AVOID_DISTANCE;
	public static int NEAREST_ADULT_DISTANCE;
	private static UniformIntProvider AVOID_MEMORY_DURATION;
	private static int PACIFY_COOLDOWN;
	private static int LOOK_DISTANCE;
	private static int FLEE_DISTANCE;
	private static int ADULT_MELEE_ATTACK_COOLDOWN;
	private static int BABY_MELEE_ATTACK_COOLDOWN;
	private static int FIGHT_PACIFY_COOLDOWN;
	private static UniformIntProvider WALK_TOWARD_CLOSEST_ADULT_RANGE;
	private static float APPROACH_SPEED;
	private static float AVOID_TARGET_SPEED;
	private static float BREED_MOVE_SPEED;
	private static float WALK_TO_ADULT_SPEED;
	private static float WANDER_SPEED;
	protected static Brain<?> create(Brain<HoglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreTasks(Brain<HoglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleTasks(Brain<HoglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addFightTasks(Brain<HoglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addAvoidTasks(Brain<HoglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static RandomTask<HoglinEntity> makeRandomWalkTask() { throw new UnsupportedOperationException(); }
	protected static void refreshActivities(HoglinEntity hoglin) { throw new UnsupportedOperationException(); }
	protected static void onAttacking(HoglinEntity hoglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static void askAdultsToAvoid(HoglinEntity hoglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static void avoidEnemy(HoglinEntity hoglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static void avoid(HoglinEntity hoglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static Optional<? extends LivingEntity> getNearestVisibleTargetablePlayer(ServerWorld world, HoglinEntity hoglin) { throw new UnsupportedOperationException(); }
	static boolean isWarpedFungusAround(HoglinEntity hoglin, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isLoneAdult(HoglinEntity hoglin) { throw new UnsupportedOperationException(); }
	private static boolean hasMoreHoglinsAround(HoglinEntity hoglin) { throw new UnsupportedOperationException(); }
	protected static void onAttacked(ServerWorld world, HoglinEntity hoglin, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	private static void targetEnemy(ServerWorld world, HoglinEntity hoglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static void setAttackTarget(HoglinEntity hoglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static void askAdultsForHelp(HoglinEntity hoglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static void setAttackTargetIfCloser(HoglinEntity hoglin, LivingEntity targetCandidate) { throw new UnsupportedOperationException(); }
	public static Optional<SoundEvent> getSoundEvent(HoglinEntity hoglin) { throw new UnsupportedOperationException(); }
	private static SoundEvent getSoundEvent(HoglinEntity hoglin, Activity activity) { throw new UnsupportedOperationException(); }
	private static List<HoglinEntity> getAdultHoglinsAround(HoglinEntity hoglin) { throw new UnsupportedOperationException(); }
	private static boolean hasNearestRepellent(HoglinEntity hoglin) { throw new UnsupportedOperationException(); }
	private static boolean hasBreedTarget(HoglinEntity hoglin) { throw new UnsupportedOperationException(); }
	protected static boolean isNearPlayer(HoglinEntity hoglin) { throw new UnsupportedOperationException(); }
}
