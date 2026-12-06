package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.rule.GameRules;

public class GoatBrain {
	public static int PREPARE_RAM_DURATION;
	public static int MAX_RAM_TARGET_DISTANCE;
	private static UniformIntProvider WALKING_SPEED;
	private static float FOLLOWING_TARGET_WALK_SPEED;
	private static float TEMPTED_WALK_SPEED;
	private static float FOLLOW_ADULT_WALK_SPEED;
	private static float NORMAL_WALK_SPEED;
	private static float PREPARING_RAM_WALK_SPEED;
	private static UniformIntProvider LONG_JUMP_COOLDOWN_RANGE;
	public static int LONG_JUMP_VERTICAL_RANGE;
	public static int LONG_JUMP_HORIZONTAL_RANGE;
	public static float LONG_JUMP_SPEED;
	private static UniformIntProvider RAM_COOLDOWN_RANGE;
	private static UniformIntProvider SCREAMING_RAM_COOLDOWN_RANGE;
	private static TargetPredicate RAM_TARGET_PREDICATE;
	private static float RAM_SPEED;
	public static int MIN_RAM_TARGET_DISTANCE;
	public static float ADULT_RAM_STRENGTH_MULTIPLIER;
	public static float BABY_RAM_STRENGTH_MULTIPLIER;
	protected static void resetLongJumpCooldown(GoatEntity goat, Random random) { throw new UnsupportedOperationException(); }
	protected static Brain<?> create(Brain<GoatEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<GoatEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<GoatEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addLongJumpActivities(Brain<GoatEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addRamActivities(Brain<GoatEntity> brain) { throw new UnsupportedOperationException(); }
	public static void updateActivities(GoatEntity goat) { throw new UnsupportedOperationException(); }
}
