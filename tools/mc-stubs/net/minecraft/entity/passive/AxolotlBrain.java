package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.*;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.World;
import java.util.Optional;

public class AxolotlBrain {
	private static UniformIntProvider WALK_TOWARD_ADULT_RANGE;
	private static float BREEDING_SPEED;
	private static float ON_LAND_SPEED;
	private static float IDLE_SPEED;
	private static float TARGET_APPROACHING_SPEED;
	private static float ADULT_FOLLOWING_SPEED;
	protected static Brain<?> create(Brain<AxolotlEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addPlayDeadActivities(Brain<AxolotlEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addFightActivities(Brain<AxolotlEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<AxolotlEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<AxolotlEntity> brain) { throw new UnsupportedOperationException(); }
	private static boolean canGoToLookTarget(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public static void updateActivities(AxolotlEntity axolotl) { throw new UnsupportedOperationException(); }
	private static float getTargetApproachingSpeed(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static float getAdultFollowingSpeed(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static float getTemptedSpeed(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static Optional<? extends LivingEntity> getAttackTarget(ServerWorld world, AxolotlEntity axolotl) { throw new UnsupportedOperationException(); }
}
