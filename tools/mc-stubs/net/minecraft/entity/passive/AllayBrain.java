package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.*;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.World;
import java.util.Optional;
import java.util.UUID;

public class AllayBrain {
	private static float WALK_SPEED;
	private static float FLY_SPEED;
	private static float WALK_TO_ITEM_SPEED;
	private static float FLEE_SPEED;
	private static int MIN_WAIT_TICKS;
	private static int MAX_WAIT_TICKS;
	private static int TASK_COOLDOWN_TICKS;
	private static int ITEM_PICKUP_COOLDOWN_TICKS;
	private static int LIKED_NOTEBLOCK_COOLDOWN_TICKS;
	private static int LIKED_NOTEBLOCK_COOLDOWN_TICKS_EXPIRY;
	private static int WALK_TO_ITEM_RADIUS;
	private static int GIVE_INVENTORY_RUN_TIME;
	protected static Brain<?> create(Brain<AllayEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<AllayEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<AllayEntity> brain) { throw new UnsupportedOperationException(); }
	public static void updateActivities(AllayEntity allay) { throw new UnsupportedOperationException(); }
	public static void rememberNoteBlock(LivingEntity allay, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static Optional<LookTarget> getLookTarget(LivingEntity allay) { throw new UnsupportedOperationException(); }
	private static boolean hasNearestVisibleWantedItem(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static boolean shouldGoTowardsNoteBlock(LivingEntity allay, Brain<?> brain, GlobalPos pos) { throw new UnsupportedOperationException(); }
	private static Optional<LookTarget> getLikedLookTarget(LivingEntity allay) { throw new UnsupportedOperationException(); }
	public static Optional<ServerPlayerEntity> getLikedPlayer(LivingEntity allay) { throw new UnsupportedOperationException(); }
}
