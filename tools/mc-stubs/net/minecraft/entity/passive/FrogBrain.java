package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.PathContext;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import java.util.function.Predicate;

public class FrogBrain {
	private static float FLEE_SPEED;
	private static float WALK_SPEED;
	private static float SWIM_SPEED;
	private static float JUMP_SPEED;
	private static UniformIntProvider LONG_JUMP_COOLDOWN_RANGE;
	private static int MIN_JUMP_DISTANCE;
	private static int MAX_JUMP_DISTANCE;
	private static float TONGUE_SPEED;
	private static float TEMPT_SPEED;
	protected static void coolDownLongJump(FrogEntity frog, Random random) { throw new UnsupportedOperationException(); }
	protected static Brain<?> create(Brain<FrogEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<FrogEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<FrogEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addSwimActivities(Brain<FrogEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addLaySpawnActivities(Brain<FrogEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addLongJumpActivities(Brain<FrogEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addTongueActivities(Brain<FrogEntity> brain) { throw new UnsupportedOperationException(); }
	private static <E extends MobEntity>boolean shouldJumpTo(E frog, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isNotBreeding(FrogEntity frog) { throw new UnsupportedOperationException(); }
	public static void updateActivities(FrogEntity frog) { throw new UnsupportedOperationException(); }
	public static Predicate<ItemStack> getTemptItemPredicate() { throw new UnsupportedOperationException(); }
}
