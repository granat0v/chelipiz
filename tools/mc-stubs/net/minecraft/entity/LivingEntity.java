package net.minecraft.entity;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JavaOps;
import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.*;
import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.*;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.effect.EnchantmentLocationBasedEffect;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTracker;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.ElytraFlightController;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.*;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerWaypointHandler;
import net.minecraft.server.world.ServerChunkManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockLocating;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.waypoint.ServerWaypoint;
import net.minecraft.world.waypoint.Waypoint;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class LivingEntity extends Entity implements Attackable, ServerWaypoint {
	private static Logger LOGGER;
	private static String ACTIVE_EFFECTS_KEY;
	public static String ATTRIBUTES_KEY;
	public static String SLEEPING_POS_KEY;
	public static String EQUIPMENT_KEY;
	public static String BRAIN_KEY;
	public static String FALL_FLYING_KEY;
	public static String HURT_TIME_KEY;
	public static String DEATH_TIME_KEY;
	public static String HURT_BY_TIMESTAMP_KEY;
	public static String HEALTH_KEY;
	private static Identifier POWDER_SNOW_SPEED_MODIFIER_ID;
	private static Identifier SPRINTING_SPEED_MODIFIER_ID;
	private static EntityAttributeModifier SPRINTING_SPEED_BOOST;
	public static int EQUIPMENT_SLOT_ID;
	public static int ENTITY_STATUS_HURT;
	public static int ENTITY_STATUS_DEATH_SOUND;
	public static int ENTITY_STATUS_DEATH_PARTICLES;
	public static int ENTITY_STATUS_HURT_THORN;
	private static int HURT_SOUND_COOLDOWN_TICKS;
	public static double STEP_SOUND_MIN_SPEED;
	public static double GRAVITY;
	public static int DEATH_TICKS;
	protected static float MOVEMENT_SPEED_MULTIPLIER;
	private static int ELYTRA_FLIGHT_TICKS_THRESHOLD;
	private static int ELYTRA_FLIGHT_MIN_SPEED;
	public static float JUMP_VELOCITY;
	protected static float SWIM_SPEED_MULTIPLIER;
	protected static int SWIM_ANIMATION_TICKS;
	private static double MAX_ENTITY_VIEWING_DISTANCE;
	protected static int USING_ITEM_FLAG;
	protected static int OFF_HAND_ACTIVE_FLAG;
	protected static int USING_RIPTIDE_FLAG;
	protected static TrackedData<Byte> LIVING_FLAGS;
	private static TrackedData<Float> HEALTH;
	private static TrackedData<List<ParticleEffect>> POTION_SWIRLS;
	private static TrackedData<Boolean> POTION_SWIRLS_AMBIENT;
	private static TrackedData<Integer> STUCK_ARROW_COUNT;
	private static TrackedData<Integer> STINGER_COUNT;
	private static TrackedData<Optional<BlockPos>> SLEEPING_POSITION;
	private static int FREEZE_DAMAGE_INTERVAL_TICKS;
	protected static EntityDimensions SLEEPING_DIMENSIONS;
	public static float BABY_SCALE_FACTOR;
	public static float KNOCKBACK_RESISTANCE_THRESHOLD;
	private static float ELYTRA_GRAVITY;
	public static Predicate<LivingEntity> NOT_WEARING_GAZE_DISGUISE_PREDICATE;
	private static Dynamic<?> BRAIN;
	private AttributeContainer attributes;
	private DamageTracker damageTracker;
	private Map<RegistryEntry<StatusEffect>, StatusEffectInstance> activeStatusEffects;
	private Map<EquipmentSlot, ItemStack> lastEquipmentStacks;
	public boolean handSwinging;
	private boolean noDrag;
	public Hand preferredHand;
	public int handSwingTicks;
	public int stuckArrowTimer;
	public int stuckStingerTimer;
	public int hurtTime;
	public int maxHurtTime;
	public int deathTime;
	public float lastHandSwingProgress;
	public float handSwingProgress;
	protected int ticksSinceLastAttack;
	protected int ticksSinceHandEquipping;
	public LimbAnimator limbAnimator;
	public float bodyYaw;
	public float lastBodyYaw;
	public float headYaw;
	public float lastHeadYaw;
	public ElytraFlightController elytraFlightController;
	protected LazyEntityReference<PlayerEntity> attackingPlayer;
	public int playerHitTimer;
	protected boolean dead;
	protected int despawnCounter;
	protected float lastDamageTaken;
	protected boolean jumping;
	public float sidewaysSpeed;
	public float upwardSpeed;
	public float forwardSpeed;
	protected PositionInterpolator interpolator;
	protected double serverHeadYaw;
	protected int headTrackingIncrements;
	private boolean effectsChanged;
	private LazyEntityReference<LivingEntity> attackerReference;
	private int lastAttackedTime;
	private LivingEntity attacking;
	private int lastAttackTime;
	private float movementSpeed;
	private int jumpingCooldown;
	private float absorptionAmount;
	protected ItemStack activeItemStack;
	protected int itemUseTimeLeft;
	protected int glidingTicks;
	private long lastKineticAttackTime;
	private BlockPos lastBlockPos;
	private Optional<BlockPos> climbingPos;
	private DamageSource lastDamageSource;
	private long lastDamageTime;
	protected int riptideTicks;
	protected float riptideAttackDamage;
	protected ItemStack riptideStack;
	protected Object2LongMap<Entity> piercingCooldowns;
	private float leaningPitch;
	private float lastLeaningPitch;
	protected Brain<?> brain;
	private boolean experienceDroppingDisabled;
	private EnumMap<EquipmentSlot, Reference2ObjectMap<Enchantment, Set<EnchantmentLocationBasedEffect>>> locationBasedEnchantmentEffects;
	protected EntityEquipment equipment;
	private Waypoint.Config waypointConfig;
	public LivingEntity(EntityType<? extends LivingEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public LivingEntity getEntity() { throw new UnsupportedOperationException(); }
	protected EntityEquipment createEquipment() { throw new UnsupportedOperationException(); }
	public Brain<?> getBrain() { throw new UnsupportedOperationException(); }
	protected Brain.Profile<?> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public void kill(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean canTarget(EntityType<?> type) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createLivingAttributes() { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	public boolean canBreatheInWater() { throw new UnsupportedOperationException(); }
	public float getLeaningPitch(float tickProgress) { throw new UnsupportedOperationException(); }
	public boolean hasLandedInFluid() { throw new UnsupportedOperationException(); }
	public void baseTick() { throw new UnsupportedOperationException(); }
	protected boolean shouldDrown() { throw new UnsupportedOperationException(); }
	protected float getVelocityMultiplier() { throw new UnsupportedOperationException(); }
	public float getLuck() { throw new UnsupportedOperationException(); }
	protected void removePowderSnowSlow() { throw new UnsupportedOperationException(); }
	protected void addPowderSnowSlowIfNeeded() { throw new UnsupportedOperationException(); }
	protected void applyMovementEffects(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isBaby() { throw new UnsupportedOperationException(); }
	public float getScaleFactor() { throw new UnsupportedOperationException(); }
	public final float getScale() { throw new UnsupportedOperationException(); }
	protected float clampScale(float scale) { throw new UnsupportedOperationException(); }
	public boolean shouldSwimInFluids() { throw new UnsupportedOperationException(); }
	protected void updatePostDeath() { throw new UnsupportedOperationException(); }
	public boolean shouldDropExperience() { throw new UnsupportedOperationException(); }
	protected boolean shouldDropLoot(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected int getNextAirUnderwater(int air) { throw new UnsupportedOperationException(); }
	protected int getNextAirOnLand(int air) { throw new UnsupportedOperationException(); }
	public final int getExperienceToDrop(ServerWorld world, Entity attacker) { throw new UnsupportedOperationException(); }
	protected int getExperienceToDrop(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected boolean shouldAlwaysDropExperience() { throw new UnsupportedOperationException(); }
	public LivingEntity getAttacker() { throw new UnsupportedOperationException(); }
	public PlayerEntity getAttackingPlayer() { throw new UnsupportedOperationException(); }
	public LivingEntity getLastAttacker() { throw new UnsupportedOperationException(); }
	public int getLastAttackedTime() { throw new UnsupportedOperationException(); }
	public void setAttacking(PlayerEntity attackingPlayer, int playerHitTimer) { throw new UnsupportedOperationException(); }
	public void setAttacking(UUID attackingPlayer, int playerHitTimer) { throw new UnsupportedOperationException(); }
	private void setAttacking(LazyEntityReference<PlayerEntity> attackingPlayer, int playerHitTimer) { throw new UnsupportedOperationException(); }
	public void setAttacker(LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public LivingEntity getAttacking() { throw new UnsupportedOperationException(); }
	public int getLastAttackTime() { throw new UnsupportedOperationException(); }
	public void onAttacking(Entity target) { throw new UnsupportedOperationException(); }
	public int getDespawnCounter() { throw new UnsupportedOperationException(); }
	public void setDespawnCounter(int despawnCounter) { throw new UnsupportedOperationException(); }
	public boolean hasNoDrag() { throw new UnsupportedOperationException(); }
	public void setNoDrag(boolean noDrag) { throw new UnsupportedOperationException(); }
	protected boolean isArmorSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void onEquipStack(EquipmentSlot slot, ItemStack oldStack, ItemStack newStack) { throw new UnsupportedOperationException(); }
	protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) { throw new UnsupportedOperationException(); }
	public void remove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public void onRemove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	protected void onRemoval(ServerWorld world, Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public ItemEntity dropItem(ItemStack stack, boolean dropAtSelf, boolean retainOwnership) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void beforePacketsSent() { throw new UnsupportedOperationException(); }
	protected void tickStatusEffects() { throw new UnsupportedOperationException(); }
	private void handleEffectsChanged() { throw new UnsupportedOperationException(); }
	protected void updatePotionVisibility() { throw new UnsupportedOperationException(); }
	private void updatePotionSwirls() { throw new UnsupportedOperationException(); }
	private void updateGlowing() { throw new UnsupportedOperationException(); }
	public double getAttackDistanceScalingFactor(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean canTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	public boolean canTakeDamage() { throw new UnsupportedOperationException(); }
	public boolean isPartOfGame() { throw new UnsupportedOperationException(); }
	public static boolean containsOnlyAmbientEffects(Collection<StatusEffectInstance> effects) { throw new UnsupportedOperationException(); }
	protected void clearPotionSwirls() { throw new UnsupportedOperationException(); }
	public boolean clearStatusEffects() { throw new UnsupportedOperationException(); }
	public Collection<StatusEffectInstance> getStatusEffects() { throw new UnsupportedOperationException(); }
	public Map<RegistryEntry<StatusEffect>, StatusEffectInstance> getActiveStatusEffects() { throw new UnsupportedOperationException(); }
	public boolean hasStatusEffect(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance getStatusEffect(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
	public float getEffectFadeFactor(RegistryEntry<StatusEffect> effect, float tickProgress) { throw new UnsupportedOperationException(); }
	public final boolean addStatusEffect(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	public boolean addStatusEffect(StatusEffectInstance effect, Entity source) { throw new UnsupportedOperationException(); }
	public boolean canHaveStatusEffect(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	public void setStatusEffect(StatusEffectInstance effect, Entity source) { throw new UnsupportedOperationException(); }
	public boolean hasInvertedHealingAndHarm() { throw new UnsupportedOperationException(); }
	public final StatusEffectInstance removeStatusEffectInternal(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
	public boolean removeStatusEffect(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
	protected void onStatusEffectApplied(StatusEffectInstance effect, Entity source) { throw new UnsupportedOperationException(); }
	public void sendEffectToControllingPlayer(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	protected void onStatusEffectUpgraded(StatusEffectInstance effect, boolean reapplyEffect, Entity source) { throw new UnsupportedOperationException(); }
	protected void onStatusEffectsRemoved(Collection<StatusEffectInstance> effects) { throw new UnsupportedOperationException(); }
	private void updateAttributes() { throw new UnsupportedOperationException(); }
	protected void updateAttribute(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public void heal(float amount) { throw new UnsupportedOperationException(); }
	public float getHealth() { throw new UnsupportedOperationException(); }
	public void setHealth(float health) { throw new UnsupportedOperationException(); }
	public boolean isDead() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public float getDamageBlockedAmount(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	private void playThornsSound(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void becomeAngry(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected PlayerEntity setAttackingPlayer(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void takeShieldHit(ServerWorld world, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	protected void knockback(LivingEntity target) { throw new UnsupportedOperationException(); }
	private boolean tryUseDeathProtector(DamageSource source) { throw new UnsupportedOperationException(); }
	public DamageSource getRecentDamageSource() { throw new UnsupportedOperationException(); }
	protected void playHurtSound(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void playSound(SoundEvent sound) { throw new UnsupportedOperationException(); }
	private void playEquipmentBreakEffects(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onDeath(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void onKilledBy(LivingEntity adversary) { throw new UnsupportedOperationException(); }
	protected void drop(ServerWorld world, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void dropInventory(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void dropExperience(ServerWorld world, Entity attacker) { throw new UnsupportedOperationException(); }
	protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) { throw new UnsupportedOperationException(); }
	public long getLootTableSeed() { throw new UnsupportedOperationException(); }
	protected float getAttackKnockbackAgainst(Entity target, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void dropLoot(ServerWorld world, DamageSource damageSource, boolean causedByPlayer) { throw new UnsupportedOperationException(); }
	public void dropLoot(ServerWorld world, DamageSource damageSource, boolean causedByPlayer, RegistryKey<LootTable> lootTableKey) { throw new UnsupportedOperationException(); }
	public void generateLoot(ServerWorld world, DamageSource damageSource, boolean causedByPlayer, RegistryKey<LootTable> lootTableKey, Consumer<ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public boolean forEachBrushedItem(ServerWorld world, RegistryKey<LootTable> lootTableKey, Entity interactingEntity, ItemStack tool, BiConsumer<ServerWorld, ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public boolean forEachGiftedItem(ServerWorld world, RegistryKey<LootTable> lootTableKey, BiConsumer<ServerWorld, ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	protected void forEachShearedItem(ServerWorld world, RegistryKey<LootTable> lootTableKey, ItemStack tool, BiConsumer<ServerWorld, ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	protected boolean forEachGeneratedItem(ServerWorld world, RegistryKey<LootTable> lootTableKey, Function<LootWorldContext.Builder, LootWorldContext> lootContextParametersFactory, BiConsumer<ServerWorld, ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public void takeKnockback(double strength, double x, double z) { throw new UnsupportedOperationException(); }
	public void tiltScreen(double deltaX, double deltaZ) { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	private SoundEvent getFallSound(int distance) { throw new UnsupportedOperationException(); }
	public void disableExperienceDropping() { throw new UnsupportedOperationException(); }
	public boolean isExperienceDroppingDisabled() { throw new UnsupportedOperationException(); }
	public float getDamageTiltYaw() { throw new UnsupportedOperationException(); }
	public Box getHitbox() { throw new UnsupportedOperationException(); }
	public Map<Enchantment, Set<EnchantmentLocationBasedEffect>> getLocationBasedEnchantmentEffects(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void useAttackEnchantmentEffects() { throw new UnsupportedOperationException(); }
	public LivingEntity.FallSounds getFallSounds() { throw new UnsupportedOperationException(); }
	public Optional<BlockPos> getClimbingPos() { throw new UnsupportedOperationException(); }
	public boolean isClimbing() { throw new UnsupportedOperationException(); }
	private boolean canEnterTrapdoor(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isAlive() { throw new UnsupportedOperationException(); }
	public boolean isEntityLookingAtMe(LivingEntity entity, double d, boolean bl, boolean visualShape, double... checkedYs) { throw new UnsupportedOperationException(); }
	public int getSafeFallDistance() { throw new UnsupportedOperationException(); }
	protected final int getSafeFallDistance(float health) { throw new UnsupportedOperationException(); }
	public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected int computeFallDamage(double fallDistance, float damagePerDistance) { throw new UnsupportedOperationException(); }
	private double getUnsafeFallDistance(double fallDistance) { throw new UnsupportedOperationException(); }
	protected void playBlockFallSound() { throw new UnsupportedOperationException(); }
	public void animateDamage(float yaw) { throw new UnsupportedOperationException(); }
	public int getArmor() { throw new UnsupportedOperationException(); }
	public void damageArmor(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void damageHelmet(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void damageEquipment(DamageSource source, float amount, EquipmentSlot... slots) { throw new UnsupportedOperationException(); }
	protected float applyArmorToDamage(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected float modifyAppliedDamage(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void applyDamage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public DamageTracker getDamageTracker() { throw new UnsupportedOperationException(); }
	public LivingEntity getPrimeAdversary() { throw new UnsupportedOperationException(); }
	public final float getMaxHealth() { throw new UnsupportedOperationException(); }
	public final float getMaxAbsorption() { throw new UnsupportedOperationException(); }
	public final int getStuckArrowCount() { throw new UnsupportedOperationException(); }
	public final void setStuckArrowCount(int stuckArrowCount) { throw new UnsupportedOperationException(); }
	public final int getStingerCount() { throw new UnsupportedOperationException(); }
	public final void setStingerCount(int stingerCount) { throw new UnsupportedOperationException(); }
	private int getHandSwingDuration() { throw new UnsupportedOperationException(); }
	public void swingHand(Hand hand) { throw new UnsupportedOperationException(); }
	public void swingHand(Hand hand, boolean fromServerPlayer) { throw new UnsupportedOperationException(); }
	public void onDamaged(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public float getTimeSinceLastKineticAttack(float tickProgress) { throw new UnsupportedOperationException(); }
	public void addDeathParticles() { throw new UnsupportedOperationException(); }
	private void addBubbleParticles() { throw new UnsupportedOperationException(); }
	private void playKineticHitSound() { throw new UnsupportedOperationException(); }
	private void swapHandStacks() { throw new UnsupportedOperationException(); }
	protected void tickInVoid() { throw new UnsupportedOperationException(); }
	protected void tickHandSwing() { throw new UnsupportedOperationException(); }
	public EntityAttributeInstance getAttributeInstance(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public double getAttributeValue(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public double getAttributeBaseValue(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public AttributeContainer getAttributes() { throw new UnsupportedOperationException(); }
	public ItemStack getMainHandStack() { throw new UnsupportedOperationException(); }
	public ItemStack getOffHandStack() { throw new UnsupportedOperationException(); }
	public ItemStack getStackInArm(Arm arm) { throw new UnsupportedOperationException(); }
	public ItemStack getWeaponStack() { throw new UnsupportedOperationException(); }
	public AttackRangeComponent getAttackRange() { throw new UnsupportedOperationException(); }
	public ItemStack getActiveOrMainHandStack() { throw new UnsupportedOperationException(); }
	public boolean isHolding(Item item) { throw new UnsupportedOperationException(); }
	public boolean isHolding(Predicate<ItemStack> predicate) { throw new UnsupportedOperationException(); }
	public ItemStack getStackInHand(Hand hand) { throw new UnsupportedOperationException(); }
	public void setStackInHand(Hand hand, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean hasStackEquipped(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean canUseSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public ItemStack getEquippedStack(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void equipStack(EquipmentSlot slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public float getArmorVisibility() { throw new UnsupportedOperationException(); }
	public void setSprinting(boolean sprinting) { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	public float getSoundPitch() { throw new UnsupportedOperationException(); }
	protected boolean isImmobile() { throw new UnsupportedOperationException(); }
	public void pushAwayFrom(Entity entity) { throw new UnsupportedOperationException(); }
	private void onDismounted(Entity vehicle) { throw new UnsupportedOperationException(); }
	public boolean shouldRenderName() { throw new UnsupportedOperationException(); }
	protected float getJumpVelocity() { throw new UnsupportedOperationException(); }
	protected float getJumpVelocity(float strength) { throw new UnsupportedOperationException(); }
	public float getJumpBoostVelocityModifier() { throw new UnsupportedOperationException(); }
	public void jump() { throw new UnsupportedOperationException(); }
	protected void knockDownwards() { throw new UnsupportedOperationException(); }
	protected void swimUpward(TagKey<Fluid> fluid) { throw new UnsupportedOperationException(); }
	protected float getBaseWaterMovementSpeedMultiplier() { throw new UnsupportedOperationException(); }
	public boolean canWalkOnFluid(FluidState state) { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	protected double getEffectiveGravity() { throw new UnsupportedOperationException(); }
	public void travel(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected boolean isTravellingInFluid(FluidState state) { throw new UnsupportedOperationException(); }
	protected void travelFlying(Vec3d movementInput, float speed) { throw new UnsupportedOperationException(); }
	protected void travelFlying(Vec3d movementInput, float inWaterSpeed, float inLavaSpeed, float regularSpeed) { throw new UnsupportedOperationException(); }
	private void travelMidAir(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	private void travelInFluid(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected void travelInWater(Vec3d movementInput, double gravity, boolean falling, double y) { throw new UnsupportedOperationException(); }
	private void travelInLava(Vec3d movementInput, double gravity, boolean falling, double y) { throw new UnsupportedOperationException(); }
	private void resetVerticalVelocityInFluid(double y) { throw new UnsupportedOperationException(); }
	private void floatIfRidden() { throw new UnsupportedOperationException(); }
	private void travelGliding(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	public void stopGliding() { throw new UnsupportedOperationException(); }
	private Vec3d calcGlidingVelocity(Vec3d oldVelocity) { throw new UnsupportedOperationException(); }
	private void checkGlidingCollision(double oldSpeed, double newSpeed) { throw new UnsupportedOperationException(); }
	private void travelControlled(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected float getSaddledSpeed(PlayerEntity controllingPlayer) { throw new UnsupportedOperationException(); }
	public void updateLimbs(boolean flutter) { throw new UnsupportedOperationException(); }
	protected void updateLimbs(float posDelta) { throw new UnsupportedOperationException(); }
	private Vec3d applyMovementInput(Vec3d movementInput, float slipperiness) { throw new UnsupportedOperationException(); }
	public Vec3d applyFluidMovingSpeed(double gravity, boolean falling, Vec3d motion) { throw new UnsupportedOperationException(); }
	private Vec3d applyClimbingSpeed(Vec3d motion) { throw new UnsupportedOperationException(); }
	private float getMovementSpeed(float slipperiness) { throw new UnsupportedOperationException(); }
	protected float getOffGroundSpeed() { throw new UnsupportedOperationException(); }
	public float getMovementSpeed() { throw new UnsupportedOperationException(); }
	public void setMovementSpeed(float movementSpeed) { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	public void knockbackTarget(Entity target, float strength, Vec3d playerTargetVelocity) { throw new UnsupportedOperationException(); }
	protected void playAttackSound() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean isInPiercingCooldown(Entity target, int cooldownTicks) { throw new UnsupportedOperationException(); }
	public void startPiercingCooldown(Entity target) { throw new UnsupportedOperationException(); }
	public int getPiercedEntityCount(Predicate<Entity> predicate) { throw new UnsupportedOperationException(); }
	public boolean pierce(EquipmentSlot slot, Entity target, float damage, boolean dealDamage, boolean knockback, boolean dismount) { throw new UnsupportedOperationException(); }
	public void beforePlayerAttack() { throw new UnsupportedOperationException(); }
	private void sendEquipmentChanges() { throw new UnsupportedOperationException(); }
	private Map<EquipmentSlot, ItemStack> getEquipmentChanges() { throw new UnsupportedOperationException(); }
	public boolean areItemsDifferent(ItemStack stack, ItemStack stack2) { throw new UnsupportedOperationException(); }
	private void checkHandStackSwap(Map<EquipmentSlot, ItemStack> equipmentChanges) { throw new UnsupportedOperationException(); }
	private void sendEquipmentChanges(Map<EquipmentSlot, ItemStack> equipmentChanges) { throw new UnsupportedOperationException(); }
	protected void turnHead(float bodyRotation) { throw new UnsupportedOperationException(); }
	protected float getMaxRelativeHeadRotation() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void tickMovementInput() { throw new UnsupportedOperationException(); }
	public boolean hurtByWater() { throw new UnsupportedOperationException(); }
	public boolean isJumping() { throw new UnsupportedOperationException(); }
	protected void tickGliding() { throw new UnsupportedOperationException(); }
	protected boolean canGlide() { throw new UnsupportedOperationException(); }
	protected void tickNewAi() { throw new UnsupportedOperationException(); }
	protected void tickCramming() { throw new UnsupportedOperationException(); }
	protected void tickRiptide(Box prevBox, Box currentBox) { throw new UnsupportedOperationException(); }
	protected void pushAway(Entity entity) { throw new UnsupportedOperationException(); }
	protected void attackLivingEntity(LivingEntity target) { throw new UnsupportedOperationException(); }
	public boolean isUsingRiptide() { throw new UnsupportedOperationException(); }
	public void stopRiding() { throw new UnsupportedOperationException(); }
	public void tickRiding() { throw new UnsupportedOperationException(); }
	public PositionInterpolator getInterpolator() { throw new UnsupportedOperationException(); }
	public void updateTrackedHeadRotation(float yaw, int interpolationSteps) { throw new UnsupportedOperationException(); }
	public void setJumping(boolean jumping) { throw new UnsupportedOperationException(); }
	public void triggerItemPickedUpByEntityCriteria(ItemEntity item) { throw new UnsupportedOperationException(); }
	public void sendPickup(Entity item, int count) { throw new UnsupportedOperationException(); }
	public boolean canSee(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean canSee(Entity entity, RaycastContext.ShapeType shapeType, RaycastContext.FluidHandling fluidHandling, double entityY) { throw new UnsupportedOperationException(); }
	public float getYaw(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getHandSwingProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public boolean isPushable() { throw new UnsupportedOperationException(); }
	public float getHeadYaw() { throw new UnsupportedOperationException(); }
	public void setHeadYaw(float headYaw) { throw new UnsupportedOperationException(); }
	public void setBodyYaw(float bodyYaw) { throw new UnsupportedOperationException(); }
	public Vec3d positionInPortal(Direction.Axis portalAxis, BlockLocating.Rectangle portalRect) { throw new UnsupportedOperationException(); }
	public static Vec3d positionInPortal(Vec3d pos) { throw new UnsupportedOperationException(); }
	public float getAbsorptionAmount() { throw new UnsupportedOperationException(); }
	public final void setAbsorptionAmount(float absorptionAmount) { throw new UnsupportedOperationException(); }
	protected void setAbsorptionAmountUnclamped(float absorptionAmount) { throw new UnsupportedOperationException(); }
	public void enterCombat() { throw new UnsupportedOperationException(); }
	public void endCombat() { throw new UnsupportedOperationException(); }
	protected void markEffectsDirty() { throw new UnsupportedOperationException(); }
	public abstract Arm getMainArm();
	public boolean isUsingItem() { throw new UnsupportedOperationException(); }
	public Hand getActiveHand() { throw new UnsupportedOperationException(); }
	private void tickActiveItemStack() { throw new UnsupportedOperationException(); }
	private ItemEntity createItemEntity(ItemStack stack, boolean atSelf, boolean retainOwnership) { throw new UnsupportedOperationException(); }
	protected void tickItemStackUsage(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void updateLeaningPitch() { throw new UnsupportedOperationException(); }
	protected void setLivingFlag(int mask, boolean value) { throw new UnsupportedOperationException(); }
	public void setCurrentHand(Hand hand) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public void lookAt(EntityAnchorArgumentType.EntityAnchor anchorPoint, Vec3d target) { throw new UnsupportedOperationException(); }
	public float lerpYaw(float tickProgress) { throw new UnsupportedOperationException(); }
	public void spawnItemParticles(ItemStack stack, int count) { throw new UnsupportedOperationException(); }
	protected void consumeItem() { throw new UnsupportedOperationException(); }
	public void giveOrDropStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack getActiveItem() { throw new UnsupportedOperationException(); }
	public int getItemUseTimeLeft() { throw new UnsupportedOperationException(); }
	public int getItemUseTime() { throw new UnsupportedOperationException(); }
	public float getItemUseTime(float baseTime) { throw new UnsupportedOperationException(); }
	public void stopUsingItem() { throw new UnsupportedOperationException(); }
	public void clearActiveItem() { throw new UnsupportedOperationException(); }
	public boolean isBlocking() { throw new UnsupportedOperationException(); }
	public ItemStack getBlockingItem() { throw new UnsupportedOperationException(); }
	public boolean isHoldingOntoLadder() { throw new UnsupportedOperationException(); }
	public boolean isGliding() { throw new UnsupportedOperationException(); }
	public boolean isInSwimmingPose() { throw new UnsupportedOperationException(); }
	public int getGlidingTicks() { throw new UnsupportedOperationException(); }
	public boolean teleport(double x, double y, double z, boolean particleEffects) { throw new UnsupportedOperationException(); }
	public boolean isAffectedBySplashPotions() { throw new UnsupportedOperationException(); }
	public boolean isMobOrPlayer() { throw new UnsupportedOperationException(); }
	public void setNearbySongPlaying(BlockPos songPosition, boolean playing) { throw new UnsupportedOperationException(); }
	public boolean canPickUpLoot() { throw new UnsupportedOperationException(); }
	public final EntityDimensions getDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	protected EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public ImmutableList<EntityPose> getPoses() { throw new UnsupportedOperationException(); }
	public Box getBoundingBox(EntityPose pose) { throw new UnsupportedOperationException(); }
	protected boolean wouldNotSuffocateInPose(EntityPose pose) { throw new UnsupportedOperationException(); }
	public boolean canUsePortals(boolean allowVehicles) { throw new UnsupportedOperationException(); }
	public Optional<BlockPos> getSleepingPosition() { throw new UnsupportedOperationException(); }
	public void setSleepingPosition(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void clearSleepingPosition() { throw new UnsupportedOperationException(); }
	public boolean isSleeping() { throw new UnsupportedOperationException(); }
	public void sleep(BlockPos pos) { throw new UnsupportedOperationException(); }
	private void setPositionInBed(BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean isSleepingInBed() { throw new UnsupportedOperationException(); }
	public void wakeUp() { throw new UnsupportedOperationException(); }
	public Direction getSleepingDirection() { throw new UnsupportedOperationException(); }
	public boolean isInsideWall() { throw new UnsupportedOperationException(); }
	public ItemStack getProjectileType(ItemStack stack) { throw new UnsupportedOperationException(); }
	private static byte getEquipmentBreakStatus(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void sendEquipmentBreakStatus(Item item, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private void onEquipmentRemoved(ItemStack removedEquipment, EquipmentSlot slot, AttributeContainer container) { throw new UnsupportedOperationException(); }
	public final boolean canEquipFromDispenser(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected boolean canDispenserEquipSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public final EquipmentSlot getPreferredEquipmentSlot(ItemStack stack) { throw new UnsupportedOperationException(); }
	public final boolean canEquip(ItemStack stack, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private static StackReference getStackReference(LivingEntity entity, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private static EquipmentSlot getEquipmentSlot(int slotId) { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public boolean canFreeze() { throw new UnsupportedOperationException(); }
	public boolean isGlowing() { throw new UnsupportedOperationException(); }
	public float getBodyYaw() { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public float getWeaponDisableBlockingForSeconds() { throw new UnsupportedOperationException(); }
	public float getStepHeight() { throw new UnsupportedOperationException(); }
	public Vec3d getPassengerRidingPos(Entity passenger) { throw new UnsupportedOperationException(); }
	protected void lerpHeadYaw(int headTrackingIncrements, double serverHeadYaw) { throw new UnsupportedOperationException(); }
	public void setOnFireForTicks(int ticks) { throw new UnsupportedOperationException(); }
	public boolean isInCreativeMode() { throw new UnsupportedOperationException(); }
	public boolean isInvulnerableTo(ServerWorld world, DamageSource source) { throw new UnsupportedOperationException(); }
	public static boolean canGlideWith(ItemStack stack, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public int getPlayerHitTimer() { throw new UnsupportedOperationException(); }
	public boolean hasWaypoint() { throw new UnsupportedOperationException(); }
	public Optional<ServerWaypoint.WaypointTracker> createTracker(ServerPlayerEntity receiver) { throw new UnsupportedOperationException(); }
	public Waypoint.Config getWaypointConfig() { throw new UnsupportedOperationException(); }
	public record FallSounds(SoundEvent small, SoundEvent big) {
	}
	public LivingEntity() {}
}
