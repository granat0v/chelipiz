package net.minecraft.entity.mob;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.rule.GameRules;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class PiglinBrain {
	public static int DESIRED_DISTANCE_FROM_ENTITY;
	public static int DESIRED_DISTANCE_FROM_TARGET;
	public static Item BARTERING_ITEM;
	private static int GOLD_ITEM_PICKUP_RANGE;
	private static int BARTERING_DURATION;
	private static int ADMIRE_ITEM_DURATION;
	private static int WANTED_ITEM_PICKUP_RANGE;
	private static int ADMIRE_ITEM_TIME_LIMIT_MIN;
	private static int ADMIRE_ITEM_TIME_LIMIT_MAX;
	private static int DEFEAT_TARGET_DURATION;
	public static UniformIntProvider HUNT_MEMORY_DURATION;
	private static int AVOID_TARGET_EXPIRY;
	private static int ADMIRING_DISABLED_EXPIRY;
	private static int RIDE_TARGET_RANGE;
	private static UniformIntProvider MEMORY_TRANSFER_TASK_DURATION;
	private static UniformIntProvider RIDE_TARGET_MEMORY_DURATION;
	private static int MELEE_ATTACK_DURATION;
	private static UniformIntProvider AVOID_MEMORY_DURATION;
	private static int CROSSBOW_ATTACK_RANGE;
	private static int AVOID_TARGET_RANGE;
	private static int SOUL_FIRE_REPELLENT_RANGE;
	private static int GOLD_HOLDING_PLAYER_RANGE;
	private static int HOGLIN_RIDE_RANGE;
	private static int HOGLIN_RIDE_MEMORY_RANGE;
	private static float CROSSBOW_ATTACK_FORWARD_MOVEMENT;
	private static int ZOMBIFIED_PIGLIN_RANGE;
	private static UniformIntProvider GO_TO_ZOMBIFIED_MEMORY_DURATION;
	private static UniformIntProvider GO_TO_NEMESIS_MEMORY_DURATION;
	private static float BARTER_SPEED;
	private static float WALK_SPEED;
	private static float FIGHT_SPEED;
	private static float START_RIDING_SPEED;
	private static float CELEBRATE_SPEED;
	private static float AVOID_SPEED;
	private static float WANDER_SPEED;
	private static float FOLLOW_SPEED;
	protected static Brain<?> create(PiglinEntity piglin, Brain<PiglinEntity> brain) { throw new UnsupportedOperationException(); }
	protected static void setHuntedRecently(PiglinEntity piglin, Random random) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<PiglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<PiglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addFightActivities(PiglinEntity piglin, Brain<PiglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCelebrateActivities(Brain<PiglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addAdmireItemActivities(Brain<PiglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addAvoidActivities(Brain<PiglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addRideActivities(Brain<PiglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static ImmutableList<Pair<SingleTickTask<LivingEntity>, Integer>> makeFollowTasks() { throw new UnsupportedOperationException(); }
	private static RandomTask<LivingEntity> makeRandomFollowTask() { throw new UnsupportedOperationException(); }
	private static RandomTask<PiglinEntity> makeRandomWanderTask() { throw new UnsupportedOperationException(); }
	private static Task<PathAwareEntity> makeGoToSoulFireTask() { throw new UnsupportedOperationException(); }
	private static Task<PiglinEntity> goToNemesisTask() { throw new UnsupportedOperationException(); }
	private static Task<PiglinEntity> makeFleeFromZombifiedPiglinTask() { throw new UnsupportedOperationException(); }
	protected static void tickActivities(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static boolean canRideHoglin(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	protected static void loot(ServerWorld world, PiglinEntity piglin, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	private static void swapItemWithOffHand(ServerWorld world, PiglinEntity piglin, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static ItemStack getItemFromStack(ItemEntity stack) { throw new UnsupportedOperationException(); }
	public static void consumeOffHandItem(ServerWorld world, PiglinEntity piglin, boolean barter) { throw new UnsupportedOperationException(); }
	protected static void pickupItemWithOffHand(ServerWorld world, PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static void barterItem(PiglinEntity piglin, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static void doBarter(PiglinEntity piglin, List<ItemStack> items) { throw new UnsupportedOperationException(); }
	private static void dropBarteredItem(PiglinEntity piglin, List<ItemStack> items) { throw new UnsupportedOperationException(); }
	private static void dropBarteredItem(PiglinEntity piglin, PlayerEntity player, List<ItemStack> items) { throw new UnsupportedOperationException(); }
	private static void drop(PiglinEntity piglin, List<ItemStack> items, Vec3d pos) { throw new UnsupportedOperationException(); }
	private static List<ItemStack> getBarteredItem(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static boolean isHuntingTarget(LivingEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	protected static boolean canGather(PiglinEntity piglin, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean isGoldenItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	private static boolean canRide(PiglinEntity piglin, Entity ridden) { throw new UnsupportedOperationException(); }
	private static boolean isPreferredAttackTarget(ServerWorld world, PiglinEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static boolean getNearestZombifiedPiglin(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static Optional<? extends LivingEntity> getPreferredTarget(ServerWorld world, PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	public static void onGuardedBlockInteracted(ServerWorld world, PlayerEntity player, boolean blockOpen) { throw new UnsupportedOperationException(); }
	public static ActionResult playerInteract(ServerWorld world, PiglinEntity piglin, PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected static boolean isWillingToTrade(PiglinEntity piglin, ItemStack nearbyItems) { throw new UnsupportedOperationException(); }
	protected static void onAttacked(ServerWorld world, PiglinEntity piglin, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	protected static void tryRevenge(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	public static Optional<SoundEvent> getCurrentActivitySound(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static SoundEvent getSound(PiglinEntity piglin, Activity activity) { throw new UnsupportedOperationException(); }
	private static boolean hasTargetToAvoid(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	protected static List<AbstractPiglinEntity> getNearbyVisiblePiglins(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static List<AbstractPiglinEntity> getNearbyPiglins(AbstractPiglinEntity piglin) { throw new UnsupportedOperationException(); }
	public static boolean isWearingPiglinSafeArmor(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static void stopWalking(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static Task<LivingEntity> makeRememberRideableHoglinTask() { throw new UnsupportedOperationException(); }
	public static void angerAtCloserTargets(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	protected static void angerNearbyPiglins(ServerWorld world, AbstractPiglinEntity piglin) { throw new UnsupportedOperationException(); }
	public static void becomeAngryWith(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static void becomeAngryWithPlayer(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static void angerAtIfCloser(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static Optional<LivingEntity> getAngryAt(AbstractPiglinEntity piglin) { throw new UnsupportedOperationException(); }
	public static Optional<LivingEntity> getAvoiding(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	public static Optional<PlayerEntity> getNearestDetectedPlayer(AbstractPiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static void groupRunAwayFrom(PiglinEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static void runAwayFromClosestTarget(PiglinEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static boolean shouldRunAwayFromHoglins(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static boolean hasNoAdvantageAgainstHoglins(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static boolean hasOutnumberedHoglins(PiglinEntity piglins) { throw new UnsupportedOperationException(); }
	private static void runAwayFrom(PiglinEntity piglin, LivingEntity target) { throw new UnsupportedOperationException(); }
	public static void rememberHunting(AbstractPiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static void setEatenRecently(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static Vec3d findGround(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static boolean hasAteRecently(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	protected static boolean hasIdleActivity(AbstractPiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static boolean isHoldingCrossbow(LivingEntity piglin) { throw new UnsupportedOperationException(); }
	private static void setAdmiringItem(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static boolean isAdmiringItem(PiglinEntity entity) { throw new UnsupportedOperationException(); }
	private static boolean acceptsForBarter(ItemStack stack) { throw new UnsupportedOperationException(); }
	private static boolean isFood(ItemStack stack) { throw new UnsupportedOperationException(); }
	private static boolean hasSoulFireNearby(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static boolean hasPlayerHoldingWantedItemNearby(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static boolean canWander(LivingEntity piglin) { throw new UnsupportedOperationException(); }
	public static boolean isGoldHoldingPlayer(LivingEntity target) { throw new UnsupportedOperationException(); }
	private static boolean hasBeenHitByPlayer(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static boolean hasBeenHurt(LivingEntity piglin) { throw new UnsupportedOperationException(); }
	private static boolean hasItemInOffHand(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	private static boolean doesNotHaveGoldInOffHand(PiglinEntity piglin) { throw new UnsupportedOperationException(); }
	public static boolean isZombified(EntityType<?> entityType) { throw new UnsupportedOperationException(); }
}
