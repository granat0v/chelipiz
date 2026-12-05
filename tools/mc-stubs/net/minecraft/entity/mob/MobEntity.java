package net.minecraft.entity.mob;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.AttackRangeComponent;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.UseRemainderComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.provider.EnchantmentProviders;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.control.BodyControl;
import net.minecraft.entity.ai.control.JumpControl;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.GoalSelector;
import net.minecraft.entity.ai.goal.PrioritizedGoal;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.conversion.EntityConversionContext;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SingleStackInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.*;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.DebugTrackable;
import net.minecraft.world.debug.data.BrainDebugData;
import net.minecraft.world.debug.data.EntityPathDebugData;
import net.minecraft.world.debug.data.GoalSelectorDebugData;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Predicate;

public abstract class MobEntity extends LivingEntity implements EquipmentHolder, Leashable, Targeter {
	private static TrackedData<Byte> MOB_FLAGS;
	private static int AI_DISABLED_FLAG;
	private static int LEFT_HANDED_FLAG;
	private static int ATTACKING_FLAG;
	protected static int MINIMUM_DROPPED_EXPERIENCE_PER_EQUIPMENT;
	private static Vec3i ITEM_PICK_UP_RANGE_EXPANDER;
	private static List<EquipmentSlot> EQUIPMENT_INIT_ORDER;
	public static float BASE_SPAWN_EQUIPMENT_CHANCE;
	public static float ARMOR_UPGRADE_CHANCE;
	public static float ARMOR_UPGRADE_ROLLS;
	public static float DEFAULT_CAN_PICKUP_LOOT_CHANCE;
	public static float BASE_ENCHANTED_ARMOR_CHANCE;
	public static float BASE_ENCHANTED_MAIN_HAND_EQUIPMENT_CHANCE;
	public static int DEFAULT_EQUIPMENT_LEVEL;
	private static double ATTACK_RANGE;
	private static boolean DEFAULT_CAN_PICK_UP_LOOT;
	private static boolean DEFAULT_PERSISTENCE_REQUIRED;
	private static boolean DEFAULT_LEFT_HANDED;
	private static boolean DEFAULT_NO_AI;
	protected static Identifier RANDOM_SPAWN_BONUS_MODIFIER_ID;
	public static String DROP_CHANCES_KEY;
	public static String LEFT_HANDED_KEY;
	public static String CAN_PICK_UP_LOOT_KEY;
	public static String NO_AI_KEY;
	public int ambientSoundChance;
	protected int experiencePoints;
	protected LookControl lookControl;
	protected MoveControl moveControl;
	protected JumpControl jumpControl;
	private BodyControl bodyControl;
	protected EntityNavigation navigation;
	protected GoalSelector goalSelector;
	protected GoalSelector targetSelector;
	private LivingEntity target;
	private MobVisibilityCache visibilityCache;
	private EquipmentDropChances equipmentDropChances;
	private boolean canPickUpLoot;
	private boolean persistent;
	private Map<PathNodeType, Float> pathfindingPenalties;
	private Optional<RegistryKey<LootTable>> lootTable;
	private long lootTableSeed;
	private Leashable.LeashData leashData;
	private BlockPos positionTarget;
	private int positionTargetRange;
	public MobEntity(EntityType<? extends MobEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createMobAttributes() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	protected boolean movesIndependently() { throw new UnsupportedOperationException(); }
	public float getPathfindingPenalty(PathNodeType nodeType) { throw new UnsupportedOperationException(); }
	public void setPathfindingPenalty(PathNodeType nodeType, float penalty) { throw new UnsupportedOperationException(); }
	public void onStartPathfinding() { throw new UnsupportedOperationException(); }
	public void onFinishPathfinding() { throw new UnsupportedOperationException(); }
	protected BodyControl createBodyControl() { throw new UnsupportedOperationException(); }
	public LookControl getLookControl() { throw new UnsupportedOperationException(); }
	public MoveControl getMoveControl() { throw new UnsupportedOperationException(); }
	public JumpControl getJumpControl() { throw new UnsupportedOperationException(); }
	public EntityNavigation getNavigation() { throw new UnsupportedOperationException(); }
	public LivingEntity getControllingPassenger() { throw new UnsupportedOperationException(); }
	public MobVisibilityCache getVisibilityCache() { throw new UnsupportedOperationException(); }
	public LivingEntity getTarget() { throw new UnsupportedOperationException(); }
	protected final LivingEntity getTargetInBrain() { throw new UnsupportedOperationException(); }
	public void setTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	public boolean canTarget(EntityType<?> type) { throw new UnsupportedOperationException(); }
	public boolean canUseRangedWeapon(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onEatingGrass() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public int getMinAmbientSoundDelay() { throw new UnsupportedOperationException(); }
	public void playAmbientSound() { throw new UnsupportedOperationException(); }
	public void baseTick() { throw new UnsupportedOperationException(); }
	protected void playHurtSound(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	private void resetSoundDelay() { throw new UnsupportedOperationException(); }
	protected int getExperienceToDrop(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void playSpawnEffects() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void updateGoalControls() { throw new UnsupportedOperationException(); }
	protected void turnHead(float bodyRotation) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void dropLoot(ServerWorld world, DamageSource damageSource, boolean causedByPlayer) { throw new UnsupportedOperationException(); }
	public final Optional<RegistryKey<LootTable>> getLootTableKey() { throw new UnsupportedOperationException(); }
	public long getLootTableSeed() { throw new UnsupportedOperationException(); }
	public void setForwardSpeed(float forwardSpeed) { throw new UnsupportedOperationException(); }
	public void setUpwardSpeed(float upwardSpeed) { throw new UnsupportedOperationException(); }
	public void setSidewaysSpeed(float sidewaysSpeed) { throw new UnsupportedOperationException(); }
	public void setMovementSpeed(float movementSpeed) { throw new UnsupportedOperationException(); }
	public void stopMovement() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected EquipmentSlot getDaylightProtectionSlot() { throw new UnsupportedOperationException(); }
	private void tickBurnInDaylight() { throw new UnsupportedOperationException(); }
	private boolean isAffectedByDaylight() { throw new UnsupportedOperationException(); }
	protected Vec3i getItemPickUpRangeExpander() { throw new UnsupportedOperationException(); }
	protected void loot(ServerWorld world, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	public ItemStack tryEquip(ServerWorld world, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void equipLootStack(EquipmentSlot slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canRemoveSaddle(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void setDropGuaranteed(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected boolean prefersNewEquipment(ItemStack newStack, ItemStack currentStack, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private boolean prefersNewArmor(ItemStack newStack, ItemStack currentStack, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private boolean prefersNewWeapon(ItemStack newStack, ItemStack currentStack, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private double getAttributeValueWithStack(ItemStack stack, RegistryEntry<EntityAttribute> attribute, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean prefersNewDamageableItem(ItemStack newStack, ItemStack oldStack) { throw new UnsupportedOperationException(); }
	public boolean canPickupItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canGather(ServerWorld world, ItemStack stack) { throw new UnsupportedOperationException(); }
	public TagKey<Item> getPreferredWeapons() { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	public boolean cannotDespawn() { throw new UnsupportedOperationException(); }
	public void checkDespawn() { throw new UnsupportedOperationException(); }
	protected final void tickNewAi() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public int getMaxLookPitchChange() { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	protected void clampHeadYaw() { throw new UnsupportedOperationException(); }
	public int getMaxLookYawChange() { throw new UnsupportedOperationException(); }
	public void lookAtEntity(Entity targetEntity, float maxYawChange, float maxPitchChange) { throw new UnsupportedOperationException(); }
	private float changeAngle(float from, float to, float max) { throw new UnsupportedOperationException(); }
	public static boolean canMobSpawn(EntityType<? extends MobEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldAccess world, SpawnReason spawnReason) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public int getLimitPerChunk() { throw new UnsupportedOperationException(); }
	public boolean spawnsTooManyForEachTry(int count) { throw new UnsupportedOperationException(); }
	public int getSafeFallDistance() { throw new UnsupportedOperationException(); }
	public ItemStack getBodyArmor() { throw new UnsupportedOperationException(); }
	public boolean hasSaddleEquipped() { throw new UnsupportedOperationException(); }
	public boolean isWearingBodyArmor() { throw new UnsupportedOperationException(); }
	private boolean isWearing(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void equipBodyArmor(ItemStack stack) { throw new UnsupportedOperationException(); }
	public Inventory createEquipmentInventory(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) { throw new UnsupportedOperationException(); }
	public EquipmentDropChances getEquipmentDropChances() { throw new UnsupportedOperationException(); }
	public void dropAllForeignEquipment(ServerWorld world) { throw new UnsupportedOperationException(); }
	public Set<EquipmentSlot> dropForeignEquipment(ServerWorld world, Predicate<ItemStack> dropPredicate) { throw new UnsupportedOperationException(); }
	private LootWorldContext createEquipmentLootParameters(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void setEquipmentFromTable(EquipmentTable equipmentTable) { throw new UnsupportedOperationException(); }
	public void setEquipmentFromTable(RegistryKey<LootTable> lootTable, Map<EquipmentSlot, Float> slotDropChances) { throw new UnsupportedOperationException(); }
	protected void initEquipment(Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	public static Item getEquipmentForSlot(EquipmentSlot equipmentSlot, int equipmentLevel) { throw new UnsupportedOperationException(); }
	protected void updateEnchantments(ServerWorldAccess world, Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	protected void enchantMainHandItem(ServerWorldAccess world, Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	protected void enchantEquipment(ServerWorldAccess world, Random random, EquipmentSlot slot, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	private void enchantEquipment(ServerWorldAccess world, EquipmentSlot slot, Random random, float power, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public void setPersistent() { throw new UnsupportedOperationException(); }
	public void setEquipmentDropChance(EquipmentSlot slot, float dropChance) { throw new UnsupportedOperationException(); }
	public boolean canPickUpLoot() { throw new UnsupportedOperationException(); }
	public void setCanPickUpLoot(boolean canPickUpLoot) { throw new UnsupportedOperationException(); }
	protected boolean canDispenserEquipSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean isPersistent() { throw new UnsupportedOperationException(); }
	public ActionResult interact(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	private ActionResult interactWithItem(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected void onPlayerSpawnedChild(PlayerEntity player, MobEntity child) { throw new UnsupportedOperationException(); }
	protected ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected void eat(PlayerEntity player, Hand hand, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isInPositionTargetRange() { throw new UnsupportedOperationException(); }
	public boolean isInPositionTargetRange(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isInPositionTargetRange(Vec3d pos) { throw new UnsupportedOperationException(); }
	public void setPositionTarget(BlockPos target, int range) { throw new UnsupportedOperationException(); }
	public BlockPos getPositionTarget() { throw new UnsupportedOperationException(); }
	public int getPositionTargetRange() { throw new UnsupportedOperationException(); }
	public void clearPositionTarget() { throw new UnsupportedOperationException(); }
	public boolean hasPositionTarget() { throw new UnsupportedOperationException(); }
	public <T extends MobEntity>T convertTo(EntityType<T> entityType, EntityConversionContext context, SpawnReason reason, EntityConversionContext.Finalizer<T> finalizer) { throw new UnsupportedOperationException(); }
	public <T extends MobEntity>T convertTo(EntityType<T> entityType, EntityConversionContext context, EntityConversionContext.Finalizer<T> finalizer) { throw new UnsupportedOperationException(); }
	public Leashable.LeashData getLeashData() { throw new UnsupportedOperationException(); }
	private void resetLeashMomentum() { throw new UnsupportedOperationException(); }
	public void setLeashData(Leashable.LeashData leashData) { throw new UnsupportedOperationException(); }
	public void onLeashRemoved() { throw new UnsupportedOperationException(); }
	public void snapLongLeash() { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	public boolean startRiding(Entity entity, boolean force, boolean emitEvent) { throw new UnsupportedOperationException(); }
	public boolean canActVoluntarily() { throw new UnsupportedOperationException(); }
	public void setAiDisabled(boolean aiDisabled) { throw new UnsupportedOperationException(); }
	public void setLeftHanded(boolean leftHanded) { throw new UnsupportedOperationException(); }
	public void setAttacking(boolean attacking) { throw new UnsupportedOperationException(); }
	public boolean isAiDisabled() { throw new UnsupportedOperationException(); }
	public boolean isLeftHanded() { throw new UnsupportedOperationException(); }
	public boolean isAttacking() { throw new UnsupportedOperationException(); }
	public void setBaby(boolean baby) { throw new UnsupportedOperationException(); }
	public Arm getMainArm() { throw new UnsupportedOperationException(); }
	public boolean isInAttackRange(LivingEntity entity) { throw new UnsupportedOperationException(); }
	protected Box getAttackBox(double attackRange) { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	protected void swimUpward(TagKey<Fluid> fluid) { throw new UnsupportedOperationException(); }
	public void clearGoalsAndTasks() { throw new UnsupportedOperationException(); }
	public void clearGoals(Predicate<Goal> predicate) { throw new UnsupportedOperationException(); }
	protected void removeFromDimension() { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	protected void updateAttribute(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public void registerTracking(ServerWorld world, DebugTrackable.Tracker tracker) { throw new UnsupportedOperationException(); }
	public float getRiderChargingSpeedMultiplier() { throw new UnsupportedOperationException(); }
	public MobEntity() {}
}
