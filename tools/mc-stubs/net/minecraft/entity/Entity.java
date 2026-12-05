package net.minecraft.entity;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleListIterator;
import it.unimi.dsi.fastutil.floats.FloatArraySet;
import it.unimi.dsi.fastutil.floats.FloatArrays;
import it.unimi.dsi.fastutil.floats.FloatSet;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.Object2DoubleArrayMap;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.data.DataTracked;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.inventory.StackReference;
import net.minecraft.inventory.StackReferenceGetter;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.*;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.command.CommandOutput;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ChunkTicketType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.*;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.*;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.DebugTrackable;
import net.minecraft.world.dimension.NetherPortal;
import net.minecraft.world.dimension.PortalManager;
import net.minecraft.world.entity.EntityChangeListener;
import net.minecraft.world.entity.EntityLike;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.listener.EntityGameEventHandler;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.waypoint.ServerWaypoint;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

public abstract class Entity implements DataTracked, DebugTrackable, Nameable, HeldItemContext, StackReferenceGetter, EntityLike, ScoreHolder, ComponentsAccess, AttachmentTarget {
	private static Logger LOGGER;
	public static String ID_KEY;
	public static String UUID_KEY;
	public static String PASSENGERS_KEY;
	public static String CUSTOM_DATA_KEY;
	public static String POS_KEY;
	public static String MOTION_KEY;
	public static String ROTATION_KEY;
	public static String PORTAL_COOLDOWN_KEY;
	public static String NO_GRAVITY_KEY;
	public static String AIR_KEY;
	public static String ON_GROUND_KEY;
	public static String FALL_DISTANCE_KEY;
	public static String FIRE_KEY;
	public static String SILENT_KEY;
	public static String GLOWING_KEY;
	public static String INVULNERABLE_KEY;
	public static String CUSTOM_NAME_KEY;
	private static AtomicInteger CURRENT_ID;
	public static int INITIAL_ID;
	public static int MAX_RIDING_COOLDOWN;
	public static int DEFAULT_PORTAL_COOLDOWN;
	public static int DEFAULT_MAX_AIR;
	public static int FIRE_DAMAGE_INTERVAL;
	private static byte STATUS_HONEY_BLOCK_SLIDE;
	private static double WORLD_BORDER_COORD;
	public static int MAX_COMMAND_TAGS;
	private static Codec<List<String>> TAG_LIST_CODEC;
	public static float MOVEMENT_SPEED_THRESHOLD;
	public static double POSITION_LOWER_BOUND;
	public static double POSITION_UPPER_BOUND;
	public static int DEFAULT_MIN_FREEZE_DAMAGE_TICKS;
	public static int FREEZING_DAMAGE_INTERVAL;
	public static int TELEPORT_ATTEMPTS;
	private static Box NULL_BOX;
	private static double SPEED_IN_WATER;
	private static double SPEED_IN_LAVA_IN_NETHER;
	private static double SPEED_IN_LAVA;
	private static int COLLISION_CHECK_RADIUS;
	private static double COLLISION_CHECK_HALF_RADIUS;
	private static double renderDistanceMultiplier;
	private EntityType<?> type;
	private boolean alwaysSyncAbsolute;
	private int id;
	public boolean intersectionChecked;
	private ImmutableList<Entity> passengerList;
	public int ridingCooldown;
	private Entity vehicle;
	private World world;
	public double lastX;
	public double lastY;
	public double lastZ;
	private Vec3d pos;
	private BlockPos blockPos;
	private ChunkPos chunkPos;
	private Vec3d velocity;
	private float yaw;
	private float pitch;
	public float lastYaw;
	public float lastPitch;
	private Box boundingBox;
	private boolean onGround;
	public boolean horizontalCollision;
	public boolean verticalCollision;
	public boolean groundCollision;
	public boolean collidedSoftly;
	public boolean knockedBack;
	protected Vec3d movementMultiplier;
	private Entity.RemovalReason removalReason;
	public static float DEFAULT_FRICTION;
	public static float MIN_RISING_BUBBLE_COLUMN_SPEED;
	public float distanceTraveled;
	public float speed;
	public double fallDistance;
	private float nextStepSoundDistance;
	public double lastRenderX;
	public double lastRenderY;
	public double lastRenderZ;
	public boolean noClip;
	protected Random random;
	public int age;
	private int fireTicks;
	protected boolean touchingWater;
	protected Object2DoubleMap<TagKey<Fluid>> fluidHeight;
	protected boolean submergedInWater;
	private Set<TagKey<Fluid>> submergedFluidTag;
	public int timeUntilRegen;
	protected boolean firstUpdate;
	protected DataTracker dataTracker;
	protected static TrackedData<Byte> FLAGS;
	protected static int ON_FIRE_FLAG_INDEX;
	private static int SNEAKING_FLAG_INDEX;
	private static int SPRINTING_FLAG_INDEX;
	private static int SWIMMING_FLAG_INDEX;
	private static int INVISIBLE_FLAG_INDEX;
	protected static int GLOWING_FLAG_INDEX;
	protected static int GLIDING_FLAG_INDEX;
	private static TrackedData<Integer> AIR;
	private static TrackedData<Optional<Text>> CUSTOM_NAME;
	private static TrackedData<Boolean> NAME_VISIBLE;
	private static TrackedData<Boolean> SILENT;
	private static TrackedData<Boolean> NO_GRAVITY;
	protected static TrackedData<EntityPose> POSE;
	private static TrackedData<Integer> FROZEN_TICKS;
	private EntityChangeListener changeListener;
	private TrackedPosition trackedPosition;
	public boolean velocityDirty;
	public PortalManager portalManager;
	private int portalCooldown;
	private boolean invulnerable;
	protected UUID uuid;
	protected String uuidString;
	private boolean glowing;
	private Set<String> commandTags;
	private double[] pistonMovementDelta;
	private long pistonMovementTick;
	private EntityDimensions dimensions;
	private float standingEyeHeight;
	public boolean inPowderSnow;
	public boolean wasInPowderSnow;
	public Optional<BlockPos> supportingBlockPos;
	private boolean forceUpdateSupportingBlockPos;
	private float lastChimeIntensity;
	private int lastChimeAge;
	private boolean hasVisualFire;
	private Vec3d movement;
	private Vec3d lastPos;
	private BlockState stateAtPos;
	public static int MAX_QUEUED_COLLISION_CHECKS;
	private ArrayDeque<Entity.QueuedCollisionCheck> queuedCollisionChecks;
	private List<Entity.QueuedCollisionCheck> currentlyCheckedCollisions;
	private LongSet collidedBlockPositions;
	private EntityCollisionHandler.Impl collisionHandler;
	private NbtComponent customData;
	public Entity(EntityType<?> type, World world) { throw new UnsupportedOperationException(); }
	public boolean collidesWithStateAtPos(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public int getTeamColorValue() { throw new UnsupportedOperationException(); }
	public boolean isSpectator() { throw new UnsupportedOperationException(); }
	public boolean isInteractable() { throw new UnsupportedOperationException(); }
	public final void detach() { throw new UnsupportedOperationException(); }
	public void updateTrackedPosition(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public TrackedPosition getTrackedPosition() { throw new UnsupportedOperationException(); }
	public EntityType<?> getType() { throw new UnsupportedOperationException(); }
	public boolean shouldAlwaysSyncAbsolute() { throw new UnsupportedOperationException(); }
	public void setAlwaysSyncAbsolute(boolean alwaysSyncAbsolute) { throw new UnsupportedOperationException(); }
	public int getId() { throw new UnsupportedOperationException(); }
	public void setId(int id) { throw new UnsupportedOperationException(); }
	public Set<String> getCommandTags() { throw new UnsupportedOperationException(); }
	public boolean addCommandTag(String tag) { throw new UnsupportedOperationException(); }
	public boolean removeCommandTag(String tag) { throw new UnsupportedOperationException(); }
	public void kill(ServerWorld world) { throw new UnsupportedOperationException(); }
	public final void discard() { throw new UnsupportedOperationException(); }
	protected abstract void initDataTracker(DataTracker.Builder builder);
	public DataTracker getDataTracker() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public void remove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public void onRemoved() { throw new UnsupportedOperationException(); }
	public void onRemove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public void setPose(EntityPose pose) { throw new UnsupportedOperationException(); }
	public EntityPose getPose() { throw new UnsupportedOperationException(); }
	public boolean isInPose(EntityPose pose) { throw new UnsupportedOperationException(); }
	public boolean isInRange(Entity entity, double radius) { throw new UnsupportedOperationException(); }
	public boolean isInRange(Entity entity, double horizontalRadius, double verticalRadius) { throw new UnsupportedOperationException(); }
	protected void setRotation(float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public final void setPosition(Vec3d pos) { throw new UnsupportedOperationException(); }
	public void setPosition(double x, double y, double z) { throw new UnsupportedOperationException(); }
	protected final Box calculateBoundingBox() { throw new UnsupportedOperationException(); }
	protected Box calculateDefaultBoundingBox(Vec3d pos) { throw new UnsupportedOperationException(); }
	protected void refreshPosition() { throw new UnsupportedOperationException(); }
	public void changeLookDirection(double cursorDeltaX, double cursorDeltaY) { throw new UnsupportedOperationException(); }
	public void beforePacketsSent() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void baseTick() { throw new UnsupportedOperationException(); }
	protected void tickLastPos() { throw new UnsupportedOperationException(); }
	public void setOnFire(boolean onFire) { throw new UnsupportedOperationException(); }
	public void attemptTickInVoid() { throw new UnsupportedOperationException(); }
	public void resetPortalCooldown() { throw new UnsupportedOperationException(); }
	public void setPortalCooldown(int portalCooldown) { throw new UnsupportedOperationException(); }
	public int getPortalCooldown() { throw new UnsupportedOperationException(); }
	public boolean hasPortalCooldown() { throw new UnsupportedOperationException(); }
	protected void tickPortalCooldown() { throw new UnsupportedOperationException(); }
	public void igniteByLava() { throw new UnsupportedOperationException(); }
	public void setOnFireFromLava() { throw new UnsupportedOperationException(); }
	protected boolean shouldPlayBurnSoundInLava() { throw new UnsupportedOperationException(); }
	public final void setOnFireFor(float seconds) { throw new UnsupportedOperationException(); }
	public void setOnFireForTicks(int ticks) { throw new UnsupportedOperationException(); }
	public void setFireTicks(int fireTicks) { throw new UnsupportedOperationException(); }
	public int getFireTicks() { throw new UnsupportedOperationException(); }
	public void extinguish() { throw new UnsupportedOperationException(); }
	protected void tickInVoid() { throw new UnsupportedOperationException(); }
	public boolean doesNotCollide(double offsetX, double offsetY, double offsetZ) { throw new UnsupportedOperationException(); }
	private boolean doesNotCollide(Box box) { throw new UnsupportedOperationException(); }
	public void setOnGround(boolean onGround) { throw new UnsupportedOperationException(); }
	public void setMovement(boolean onGround, Vec3d movement) { throw new UnsupportedOperationException(); }
	public void setMovement(boolean onGround, boolean horizontalCollision, Vec3d movement) { throw new UnsupportedOperationException(); }
	public boolean isSupportedBy(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void updateSupportingBlockPos(boolean onGround, Vec3d movement) { throw new UnsupportedOperationException(); }
	public boolean isOnGround() { throw new UnsupportedOperationException(); }
	public void move(MovementType type, Vec3d movement) { throw new UnsupportedOperationException(); }
	private void applyMoveEffect(Entity.MoveEffect moveEffect, Vec3d movement, BlockPos landingPos, BlockState landingState) { throw new UnsupportedOperationException(); }
	protected void tickBlockCollision() { throw new UnsupportedOperationException(); }
	private void addQueuedCollisionChecks(Entity.QueuedCollisionCheck queuedCollisionCheck) { throw new UnsupportedOperationException(); }
	public void popQueuedCollisionCheck() { throw new UnsupportedOperationException(); }
	protected void clearQueuedCollisionChecks() { throw new UnsupportedOperationException(); }
	public boolean isMovingHorizontally() { throw new UnsupportedOperationException(); }
	public void tickBlockCollision(Vec3d lastRenderPos, Vec3d pos) { throw new UnsupportedOperationException(); }
	private void tickBlockCollisions(List<Entity.QueuedCollisionCheck> checks) { throw new UnsupportedOperationException(); }
	protected boolean shouldTickBlockCollision() { throw new UnsupportedOperationException(); }
	private boolean canClimb(BlockState state) { throw new UnsupportedOperationException(); }
	private boolean stepOnBlock(BlockPos pos, BlockState state, boolean playSound, boolean emitEvent, Vec3d movement) { throw new UnsupportedOperationException(); }
	protected boolean hasCollidedSoftly(Vec3d adjustedMovement) { throw new UnsupportedOperationException(); }
	protected void playExtinguishSound() { throw new UnsupportedOperationException(); }
	public void extinguishWithSound() { throw new UnsupportedOperationException(); }
	protected void addAirTravelEffects() { throw new UnsupportedOperationException(); }
	public BlockPos getLandingPos() { throw new UnsupportedOperationException(); }
	public BlockPos getVelocityAffectingPos() { throw new UnsupportedOperationException(); }
	public BlockPos getSteppingPos() { throw new UnsupportedOperationException(); }
	protected BlockPos getPosWithYOffset(float offset) { throw new UnsupportedOperationException(); }
	protected float getJumpVelocityMultiplier() { throw new UnsupportedOperationException(); }
	protected float getVelocityMultiplier() { throw new UnsupportedOperationException(); }
	protected Vec3d adjustMovementForSneaking(Vec3d movement, MovementType type) { throw new UnsupportedOperationException(); }
	protected Vec3d adjustMovementForPiston(Vec3d movement) { throw new UnsupportedOperationException(); }
	private double calculatePistonMovementFactor(Direction.Axis axis, double offsetFactor) { throw new UnsupportedOperationException(); }
	public double calcDistanceFromBottomCollision(double checkedDistance) { throw new UnsupportedOperationException(); }
	private Vec3d adjustMovementForCollisions(Vec3d movement) { throw new UnsupportedOperationException(); }
	private static float[] collectStepHeights(Box collisionBox, List<VoxelShape> collisions, float maxStepHeight, float currentYOffset) { throw new UnsupportedOperationException(); }
	public static Vec3d adjustMovementForCollisions(Entity entity, Vec3d movement, Box entityBoundingBox, World world, List<VoxelShape> collisions) { throw new UnsupportedOperationException(); }
	public static List<VoxelShape> findCollisions(Entity entity, World world, Box box) { throw new UnsupportedOperationException(); }
	private static List<VoxelShape> findCollisionsForMovement(Entity entity, World world, List<VoxelShape> regularCollisions, Box movingEntityBoundingBox) { throw new UnsupportedOperationException(); }
	private static Vec3d adjustMovementForCollisions(Vec3d movement, Box entityBoundingBox, List<VoxelShape> collisions) { throw new UnsupportedOperationException(); }
	protected float calculateNextStepSoundDistance() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSwimSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSplashSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHighSpeedSplashSound() { throw new UnsupportedOperationException(); }
	private void checkBlockCollisions(List<Entity.QueuedCollisionCheck> queuedCollisionChecks, EntityCollisionHandler.Impl collisionHandler) { throw new UnsupportedOperationException(); }
	private int checkBlockCollision(Vec3d from, Vec3d to, EntityCollisionHandler.Impl collisionHandler, LongSet collidedBlockPositions, int maxChecks) { throw new UnsupportedOperationException(); }
	private void afterCollisionCheck(ServerWorld world, BlockPos pos, boolean blockCollision, boolean fluidCollision) { throw new UnsupportedOperationException(); }
	public boolean collidesWithFluid(FluidState state, BlockPos fluidPos, Vec3d oldPos, Vec3d newPos) { throw new UnsupportedOperationException(); }
	public boolean collides(Vec3d oldPos, Vec3d newPos, List<Box> boxes) { throw new UnsupportedOperationException(); }
	protected void onBlockCollision(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockPos getWorldSpawnPos(ServerWorld world, BlockPos basePos) { throw new UnsupportedOperationException(); }
	public void emitGameEvent(RegistryEntry<GameEvent> event, Entity entity) { throw new UnsupportedOperationException(); }
	public void emitGameEvent(RegistryEntry<GameEvent> event) { throw new UnsupportedOperationException(); }
	private void playStepSounds(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void playSwimSound() { throw new UnsupportedOperationException(); }
	protected BlockPos getStepSoundPos(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void playCombinationStepSounds(BlockState primaryState, BlockState secondaryState) { throw new UnsupportedOperationException(); }
	protected void playSecondaryStepSound(BlockState state) { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private boolean shouldPlayAmethystChimeSound(BlockState state) { throw new UnsupportedOperationException(); }
	private void playAmethystChimeSound() { throw new UnsupportedOperationException(); }
	protected void playSwimSound(float volume) { throw new UnsupportedOperationException(); }
	protected void addFlapEffects() { throw new UnsupportedOperationException(); }
	protected boolean isFlappingWings() { throw new UnsupportedOperationException(); }
	public void playSound(SoundEvent sound, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public void playSoundIfNotSilent(SoundEvent event) { throw new UnsupportedOperationException(); }
	public boolean isSilent() { throw new UnsupportedOperationException(); }
	public void setSilent(boolean silent) { throw new UnsupportedOperationException(); }
	public boolean hasNoGravity() { throw new UnsupportedOperationException(); }
	public void setNoGravity(boolean noGravity) { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	public final double getFinalGravity() { throw new UnsupportedOperationException(); }
	protected void applyGravity() { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	public boolean occludeVibrationSignals() { throw new UnsupportedOperationException(); }
	public final void handleFall(double xDifference, double yDifference, double zDifference, boolean onGround) { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	public boolean isFireImmune() { throw new UnsupportedOperationException(); }
	public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void handleFallDamageForPassengers(double fallDistance, float damagePerDistance, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean isTouchingWater() { throw new UnsupportedOperationException(); }
	boolean isBeingRainedOn() { throw new UnsupportedOperationException(); }
	public boolean isTouchingWaterOrRain() { throw new UnsupportedOperationException(); }
	public boolean isInFluid() { throw new UnsupportedOperationException(); }
	public boolean isSubmergedInWater() { throw new UnsupportedOperationException(); }
	public boolean isPartlyTouchingWater() { throw new UnsupportedOperationException(); }
	public boolean isAtCloudHeight() { throw new UnsupportedOperationException(); }
	public void updateSwimming() { throw new UnsupportedOperationException(); }
	protected boolean updateWaterState() { throw new UnsupportedOperationException(); }
	void checkWaterState() { throw new UnsupportedOperationException(); }
	private void updateSubmergedInWaterState() { throw new UnsupportedOperationException(); }
	protected void onSwimmingStart() { throw new UnsupportedOperationException(); }
	protected BlockState getLandingBlockState() { throw new UnsupportedOperationException(); }
	public BlockState getSteppingBlockState() { throw new UnsupportedOperationException(); }
	public boolean shouldSpawnSprintingParticles() { throw new UnsupportedOperationException(); }
	protected void spawnSprintingParticles() { throw new UnsupportedOperationException(); }
	public boolean isSubmergedIn(TagKey<Fluid> fluidTag) { throw new UnsupportedOperationException(); }
	public boolean isInLava() { throw new UnsupportedOperationException(); }
	public void updateVelocity(float speed, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected static Vec3d movementInputToVelocity(Vec3d movementInput, float speed, float yaw) { throw new UnsupportedOperationException(); }
	public float getBrightnessAtEyes() { throw new UnsupportedOperationException(); }
	public void updatePositionAndAngles(double x, double y, double z, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public void setAngles(float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public void updatePosition(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void refreshPositionAfterTeleport(Vec3d pos) { throw new UnsupportedOperationException(); }
	public void refreshPositionAfterTeleport(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void refreshPositionAndAngles(BlockPos pos, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public void refreshPositionAndAngles(Vec3d pos, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public void refreshPositionAndAngles(double x, double y, double z, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public final void resetPosition() { throw new UnsupportedOperationException(); }
	public final void setLastPositionAndAngles(Vec3d pos, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	protected void updateLastPosition() { throw new UnsupportedOperationException(); }
	public void updateLastAngles() { throw new UnsupportedOperationException(); }
	private void setLastPosition(Vec3d pos) { throw new UnsupportedOperationException(); }
	private void setLastAngles(float lastYaw, float lastPitch) { throw new UnsupportedOperationException(); }
	public final Vec3d getLastRenderPos() { throw new UnsupportedOperationException(); }
	public float distanceTo(Entity entity) { throw new UnsupportedOperationException(); }
	public double squaredDistanceTo(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public double squaredDistanceTo(Entity entity) { throw new UnsupportedOperationException(); }
	public double squaredDistanceTo(Vec3d vector) { throw new UnsupportedOperationException(); }
	public void onPlayerCollision(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void pushAwayFrom(Entity entity) { throw new UnsupportedOperationException(); }
	public void addVelocity(Vec3d vec) { throw new UnsupportedOperationException(); }
	public void addVelocity(double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	protected void scheduleVelocityUpdate() { throw new UnsupportedOperationException(); }
	public final void serverDamage(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public final boolean sidedDamage(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public abstract boolean damage(ServerWorld world, DamageSource source, float amount);
	public boolean clientDamage(DamageSource source) { throw new UnsupportedOperationException(); }
	public final Vec3d getRotationVec(float tickProgress) { throw new UnsupportedOperationException(); }
	public Direction getFacing() { throw new UnsupportedOperationException(); }
	public float getPitch(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getYaw(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getLerpedPitch(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getLerpedYaw(float tickProgress) { throw new UnsupportedOperationException(); }
	public final Vec3d getRotationVector(float pitch, float yaw) { throw new UnsupportedOperationException(); }
	public final Vec3d getOppositeRotationVector(float tickProgress) { throw new UnsupportedOperationException(); }
	protected final Vec3d getOppositeRotationVector(float pitch, float yaw) { throw new UnsupportedOperationException(); }
	public final Vec3d getEyePos() { throw new UnsupportedOperationException(); }
	public final Vec3d getCameraPosVec(float tickProgress) { throw new UnsupportedOperationException(); }
	public Vec3d getClientCameraPosVec(float tickProgress) { throw new UnsupportedOperationException(); }
	public final Vec3d getLerpedPos(float deltaTicks) { throw new UnsupportedOperationException(); }
	public HitResult raycast(double maxDistance, float tickProgress, boolean includeFluids) { throw new UnsupportedOperationException(); }
	public boolean canBeHitByProjectile() { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public boolean isPushable() { throw new UnsupportedOperationException(); }
	public void updateKilledAdvancementCriterion(Entity entityKilled, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double cameraX, double cameraY, double cameraZ) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public boolean saveSelfData(WriteView view) { throw new UnsupportedOperationException(); }
	public boolean saveData(WriteView view) { throw new UnsupportedOperationException(); }
	public void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected boolean shouldSetPositionOnLoad() { throw new UnsupportedOperationException(); }
	protected final String getSavedEntityId() { throw new UnsupportedOperationException(); }
	protected abstract void readCustomData(ReadView view);
	protected abstract void writeCustomData(WriteView view);
	public ItemEntity dropItem(ServerWorld world, ItemConvertible item) { throw new UnsupportedOperationException(); }
	public ItemEntity dropStack(ServerWorld world, ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemEntity dropStack(ServerWorld world, ItemStack stack, Vec3d offset) { throw new UnsupportedOperationException(); }
	public ItemEntity dropStack(ServerWorld world, ItemStack stack, float yOffset) { throw new UnsupportedOperationException(); }
	public boolean isAlive() { throw new UnsupportedOperationException(); }
	public boolean isInsideWall() { throw new UnsupportedOperationException(); }
	public ActionResult interact(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean snipAllHeldLeashes(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean detachAllHeldLeashes(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private boolean shearEquipment(PlayerEntity player, Hand hand, ItemStack shears, MobEntity entity) { throw new UnsupportedOperationException(); }
	public boolean collidesWith(Entity other) { throw new UnsupportedOperationException(); }
	public boolean isCollidable(Entity entity) { throw new UnsupportedOperationException(); }
	public void tickRiding() { throw new UnsupportedOperationException(); }
	public final void updatePassengerPosition(Entity passenger) { throw new UnsupportedOperationException(); }
	protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater positionUpdater) { throw new UnsupportedOperationException(); }
	public void onPassengerLookAround(Entity passenger) { throw new UnsupportedOperationException(); }
	public Vec3d getVehicleAttachmentPos(Entity vehicle) { throw new UnsupportedOperationException(); }
	public Vec3d getPassengerRidingPos(Entity passenger) { throw new UnsupportedOperationException(); }
	protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) { throw new UnsupportedOperationException(); }
	protected static Vec3d getPassengerAttachmentPos(Entity vehicle, Entity passenger, EntityAttachments attachments) { throw new UnsupportedOperationException(); }
	public final boolean startRiding(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean isLiving() { throw new UnsupportedOperationException(); }
	public boolean startRiding(Entity entity, boolean force, boolean emitEvent) { throw new UnsupportedOperationException(); }
	protected boolean canStartRiding(Entity entity) { throw new UnsupportedOperationException(); }
	public void removeAllPassengers() { throw new UnsupportedOperationException(); }
	public void dismountVehicle() { throw new UnsupportedOperationException(); }
	public void stopRiding() { throw new UnsupportedOperationException(); }
	protected void addPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	protected void removePassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	protected boolean canAddPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	protected boolean couldAcceptPassenger() { throw new UnsupportedOperationException(); }
	public final boolean isInterpolating() { throw new UnsupportedOperationException(); }
	public final void updateTrackedPositionAndAngles(Vec3d pos, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public final void updateTrackedAngles(float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public final void updateTrackedPosition(Vec3d pos) { throw new UnsupportedOperationException(); }
	public final void updateTrackedPositionAndAngles(Optional<Vec3d> optional, Optional<Float> optional2, Optional<Float> optional3) { throw new UnsupportedOperationException(); }
	public PositionInterpolator getInterpolator() { throw new UnsupportedOperationException(); }
	public void updateTrackedHeadRotation(float yaw, int interpolationSteps) { throw new UnsupportedOperationException(); }
	public float getTargetingMargin() { throw new UnsupportedOperationException(); }
	public Vec3d getRotationVector() { throw new UnsupportedOperationException(); }
	public Vec3d getHeadRotationVector() { throw new UnsupportedOperationException(); }
	public Vec3d getHandPosOffset(Item item) { throw new UnsupportedOperationException(); }
	public Vec2f getRotationClient() { throw new UnsupportedOperationException(); }
	public Vec3d getRotationVecClient() { throw new UnsupportedOperationException(); }
	public void tryUsePortal(Portal portal, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void tickPortalTeleportation() { throw new UnsupportedOperationException(); }
	public int getDefaultPortalCooldown() { throw new UnsupportedOperationException(); }
	public void setVelocityClient(Vec3d clientVelocity) { throw new UnsupportedOperationException(); }
	public void onDamaged(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public void animateDamage(float yaw) { throw new UnsupportedOperationException(); }
	public boolean isOnFire() { throw new UnsupportedOperationException(); }
	public boolean hasVehicle() { throw new UnsupportedOperationException(); }
	public boolean hasPassengers() { throw new UnsupportedOperationException(); }
	public boolean shouldDismountUnderwater() { throw new UnsupportedOperationException(); }
	public boolean shouldControlVehicles() { throw new UnsupportedOperationException(); }
	public void setSneaking(boolean sneaking) { throw new UnsupportedOperationException(); }
	public boolean isSneaking() { throw new UnsupportedOperationException(); }
	public boolean bypassesSteppingEffects() { throw new UnsupportedOperationException(); }
	public boolean bypassesLandingEffects() { throw new UnsupportedOperationException(); }
	public boolean isSneaky() { throw new UnsupportedOperationException(); }
	public boolean isDescending() { throw new UnsupportedOperationException(); }
	public boolean isInSneakingPose() { throw new UnsupportedOperationException(); }
	public boolean isSprinting() { throw new UnsupportedOperationException(); }
	public void setSprinting(boolean sprinting) { throw new UnsupportedOperationException(); }
	public boolean isSwimming() { throw new UnsupportedOperationException(); }
	public boolean isInSwimmingPose() { throw new UnsupportedOperationException(); }
	public boolean isCrawling() { throw new UnsupportedOperationException(); }
	public void setSwimming(boolean swimming) { throw new UnsupportedOperationException(); }
	public final boolean isGlowingLocal() { throw new UnsupportedOperationException(); }
	public final void setGlowing(boolean glowing) { throw new UnsupportedOperationException(); }
	public boolean isGlowing() { throw new UnsupportedOperationException(); }
	public boolean isInvisible() { throw new UnsupportedOperationException(); }
	public boolean isInvisibleTo(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean isOnRail() { throw new UnsupportedOperationException(); }
	public void updateEventHandler(BiConsumer<EntityGameEventHandler<?>, ServerWorld> callback) { throw new UnsupportedOperationException(); }
	public Team getScoreboardTeam() { throw new UnsupportedOperationException(); }
	public final boolean isTeammate(Entity other) { throw new UnsupportedOperationException(); }
	public boolean isInSameTeam(Entity other) { throw new UnsupportedOperationException(); }
	public boolean isTeamPlayer(AbstractTeam team) { throw new UnsupportedOperationException(); }
	public void setInvisible(boolean invisible) { throw new UnsupportedOperationException(); }
	protected boolean getFlag(int index) { throw new UnsupportedOperationException(); }
	public void setFlag(int index, boolean value) { throw new UnsupportedOperationException(); }
	public int getMaxAir() { throw new UnsupportedOperationException(); }
	public int getAir() { throw new UnsupportedOperationException(); }
	public void setAir(int air) { throw new UnsupportedOperationException(); }
	public void defrost() { throw new UnsupportedOperationException(); }
	public int getFrozenTicks() { throw new UnsupportedOperationException(); }
	public void setFrozenTicks(int frozenTicks) { throw new UnsupportedOperationException(); }
	public float getFreezingScale() { throw new UnsupportedOperationException(); }
	public boolean isFrozen() { throw new UnsupportedOperationException(); }
	public int getMinFreezeDamageTicks() { throw new UnsupportedOperationException(); }
	public void onStruckByLightning(ServerWorld world, LightningEntity lightning) { throw new UnsupportedOperationException(); }
	public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected static void applyBubbleColumnSurfaceEffects(Entity entity, boolean drag, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected static void spawnBubbleColumnParticles(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onBubbleColumnCollision(boolean drag) { throw new UnsupportedOperationException(); }
	protected static void applyBubbleColumnEffects(Entity entity, boolean drag) { throw new UnsupportedOperationException(); }
	public boolean onKilledOther(ServerWorld world, LivingEntity other, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void limitFallDistance() { throw new UnsupportedOperationException(); }
	public void onLanding() { throw new UnsupportedOperationException(); }
	protected void pushOutOfBlocks(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void slowMovement(BlockState state, Vec3d multiplier) { throw new UnsupportedOperationException(); }
	private static Text removeClickEvents(Text textComponent) { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	protected Text getDefaultName() { throw new UnsupportedOperationException(); }
	public boolean isPartOf(Entity entity) { throw new UnsupportedOperationException(); }
	public float getHeadYaw() { throw new UnsupportedOperationException(); }
	public void setHeadYaw(float headYaw) { throw new UnsupportedOperationException(); }
	public void setBodyYaw(float bodyYaw) { throw new UnsupportedOperationException(); }
	public boolean isAttackable() { throw new UnsupportedOperationException(); }
	public boolean handleAttack(Entity attacker) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	protected final boolean isAlwaysInvulnerableTo(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean isInvulnerable() { throw new UnsupportedOperationException(); }
	public void setInvulnerable(boolean invulnerable) { throw new UnsupportedOperationException(); }
	public void copyPositionAndRotation(Entity entity) { throw new UnsupportedOperationException(); }
	public void copyFrom(Entity original) { throw new UnsupportedOperationException(); }
	public Entity teleportTo(TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	private Entity teleportSameDimension(ServerWorld world, TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	private Entity teleportCrossDimension(ServerWorld from, ServerWorld to, TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	protected void teleportSpectatingPlayers(TeleportTarget teleportTarget, ServerWorld from) { throw new UnsupportedOperationException(); }
	private TeleportTarget getPassengerTeleportTarget(TeleportTarget teleportTarget, Entity passenger) { throw new UnsupportedOperationException(); }
	private void sendTeleportPacket(TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	public void setPosition(EntityPosition pos, Set<PositionFlag> flags) { throw new UnsupportedOperationException(); }
	public void setPosition(EntityPosition currentPos, EntityPosition newPos, Set<PositionFlag> flags) { throw new UnsupportedOperationException(); }
	public void rotate(float yaw, boolean relativeYaw, float pitch, boolean relativePitch) { throw new UnsupportedOperationException(); }
	public void addPortalChunkTicketAt(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void removeFromDimension() { throw new UnsupportedOperationException(); }
	public Vec3d positionInPortal(Direction.Axis portalAxis, BlockLocating.Rectangle portalRect) { throw new UnsupportedOperationException(); }
	public boolean canUsePortals(boolean allowVehicles) { throw new UnsupportedOperationException(); }
	public boolean canTeleportBetween(World from, World to) { throw new UnsupportedOperationException(); }
	public float getEffectiveExplosionResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState, float max) { throw new UnsupportedOperationException(); }
	public boolean canExplosionDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float explosionPower) { throw new UnsupportedOperationException(); }
	public int getSafeFallDistance() { throw new UnsupportedOperationException(); }
	public boolean canAvoidTraps() { throw new UnsupportedOperationException(); }
	public void populateCrashReport(CrashReportSection section) { throw new UnsupportedOperationException(); }
	public boolean doesRenderOnFire() { throw new UnsupportedOperationException(); }
	public void setUuid(UUID uuid) { throw new UnsupportedOperationException(); }
	public UUID getUuid() { throw new UnsupportedOperationException(); }
	public String getUuidAsString() { throw new UnsupportedOperationException(); }
	public String getNameForScoreboard() { throw new UnsupportedOperationException(); }
	public boolean isPushedByFluids() { throw new UnsupportedOperationException(); }
	public static double getRenderDistanceMultiplier() { throw new UnsupportedOperationException(); }
	public static void setRenderDistanceMultiplier(double value) { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	public void setCustomName(Text name) { throw new UnsupportedOperationException(); }
	public Text getCustomName() { throw new UnsupportedOperationException(); }
	public boolean hasCustomName() { throw new UnsupportedOperationException(); }
	public void setCustomNameVisible(boolean visible) { throw new UnsupportedOperationException(); }
	public boolean isCustomNameVisible() { throw new UnsupportedOperationException(); }
	public boolean teleport(ServerWorld world, double destX, double destY, double destZ, Set<PositionFlag> flags, float yaw, float pitch, boolean resetCamera) { throw new UnsupportedOperationException(); }
	public void requestTeleportAndDismount(double destX, double destY, double destZ) { throw new UnsupportedOperationException(); }
	public void requestTeleport(double destX, double destY, double destZ) { throw new UnsupportedOperationException(); }
	private void teleportPassengers() { throw new UnsupportedOperationException(); }
	public void requestTeleportOffset(double offsetX, double offsetY, double offsetZ) { throw new UnsupportedOperationException(); }
	public boolean shouldRenderName() { throw new UnsupportedOperationException(); }
	public void onDataTrackerUpdate(List<DataTracker.SerializedEntry<?>> entries) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	protected void reinitDimensions() { throw new UnsupportedOperationException(); }
	public void calculateDimensions() { throw new UnsupportedOperationException(); }
	public boolean recalculateDimensions(EntityDimensions previous) { throw new UnsupportedOperationException(); }
	public Direction getHorizontalFacing() { throw new UnsupportedOperationException(); }
	public Direction getMovementDirection() { throw new UnsupportedOperationException(); }
	protected HoverEvent getHoverEvent() { throw new UnsupportedOperationException(); }
	public boolean canBeSpectated(ServerPlayerEntity spectator) { throw new UnsupportedOperationException(); }
	public final Box getBoundingBox() { throw new UnsupportedOperationException(); }
	public final void setBoundingBox(Box boundingBox) { throw new UnsupportedOperationException(); }
	public final float getEyeHeight(EntityPose pose) { throw new UnsupportedOperationException(); }
	public final float getStandingEyeHeight() { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public ActionResult interactAt(PlayerEntity player, Vec3d hitPos, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean isImmuneToExplosion(Explosion explosion) { throw new UnsupportedOperationException(); }
	public void onStartedTrackingBy(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onStoppedTrackingBy(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public float applyRotation(BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public float applyMirror(BlockMirror mirror) { throw new UnsupportedOperationException(); }
	public ProjectileDeflection getProjectileDeflection(ProjectileEntity projectile) { throw new UnsupportedOperationException(); }
	public LivingEntity getControllingPassenger() { throw new UnsupportedOperationException(); }
	public final boolean hasControllingPassenger() { throw new UnsupportedOperationException(); }
	public final List<Entity> getPassengerList() { throw new UnsupportedOperationException(); }
	public Entity getFirstPassenger() { throw new UnsupportedOperationException(); }
	public boolean hasPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	public boolean hasPassenger(Predicate<Entity> predicate) { throw new UnsupportedOperationException(); }
	private Stream<Entity> streamIntoPassengers() { throw new UnsupportedOperationException(); }
	public Stream<Entity> streamSelfAndPassengers() { throw new UnsupportedOperationException(); }
	public Stream<Entity> streamPassengersAndSelf() { throw new UnsupportedOperationException(); }
	public Iterable<Entity> getPassengersDeep() { throw new UnsupportedOperationException(); }
	public int getPlayerPassengers() { throw new UnsupportedOperationException(); }
	public boolean hasPlayerRider() { throw new UnsupportedOperationException(); }
	public Entity getRootVehicle() { throw new UnsupportedOperationException(); }
	public boolean isConnectedThroughVehicle(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean hasPassengerDeep(Entity passenger) { throw new UnsupportedOperationException(); }
	public final boolean isLogicalSideForUpdatingMovement() { throw new UnsupportedOperationException(); }
	protected boolean isControlledByMainPlayer() { throw new UnsupportedOperationException(); }
	public boolean isControlledByPlayer() { throw new UnsupportedOperationException(); }
	public boolean canMoveVoluntarily() { throw new UnsupportedOperationException(); }
	public boolean canActVoluntarily() { throw new UnsupportedOperationException(); }
	protected static Vec3d getPassengerDismountOffset(double vehicleWidth, double passengerWidth, float passengerYaw) { throw new UnsupportedOperationException(); }
	public Vec3d updatePassengerForDismount(LivingEntity passenger) { throw new UnsupportedOperationException(); }
	public Entity getVehicle() { throw new UnsupportedOperationException(); }
	public Entity getControllingVehicle() { throw new UnsupportedOperationException(); }
	public PistonBehavior getPistonBehavior() { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	protected int getBurningDuration() { throw new UnsupportedOperationException(); }
	public ServerCommandSource getCommandSource(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void lookAt(EntityAnchorArgumentType.EntityAnchor anchorPoint, Vec3d target) { throw new UnsupportedOperationException(); }
	public float lerpYaw(float tickProgress) { throw new UnsupportedOperationException(); }
	public boolean updateMovementInFluid(TagKey<Fluid> tag, double speed) { throw new UnsupportedOperationException(); }
	public boolean isRegionUnloaded() { throw new UnsupportedOperationException(); }
	public double getFluidHeight(TagKey<Fluid> fluid) { throw new UnsupportedOperationException(); }
	public double getSwimHeight() { throw new UnsupportedOperationException(); }
	public final float getWidth() { throw new UnsupportedOperationException(); }
	public final float getHeight() { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) { throw new UnsupportedOperationException(); }
	public EntityDimensions getDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public final EntityAttachments getAttachments() { throw new UnsupportedOperationException(); }
	public Vec3d getEntityPos() { throw new UnsupportedOperationException(); }
	public Vec3d getSyncedPos() { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos() { throw new UnsupportedOperationException(); }
	public BlockState getBlockStateAtPos() { throw new UnsupportedOperationException(); }
	public ChunkPos getChunkPos() { throw new UnsupportedOperationException(); }
	public Vec3d getVelocity() { throw new UnsupportedOperationException(); }
	public void setVelocity(Vec3d velocity) { throw new UnsupportedOperationException(); }
	public void addVelocityInternal(Vec3d velocity) { throw new UnsupportedOperationException(); }
	public void setVelocity(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public final int getBlockX() { throw new UnsupportedOperationException(); }
	public final double getX() { throw new UnsupportedOperationException(); }
	public double getBodyX(double widthScale) { throw new UnsupportedOperationException(); }
	public double getParticleX(double widthScale) { throw new UnsupportedOperationException(); }
	public final int getBlockY() { throw new UnsupportedOperationException(); }
	public final double getY() { throw new UnsupportedOperationException(); }
	public double getBodyY(double heightScale) { throw new UnsupportedOperationException(); }
	public double getRandomBodyY() { throw new UnsupportedOperationException(); }
	public double getEyeY() { throw new UnsupportedOperationException(); }
	public final int getBlockZ() { throw new UnsupportedOperationException(); }
	public final double getZ() { throw new UnsupportedOperationException(); }
	public double getBodyZ(double widthScale) { throw new UnsupportedOperationException(); }
	public double getParticleZ(double widthScale) { throw new UnsupportedOperationException(); }
	public final void setPos(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void checkDespawn() { throw new UnsupportedOperationException(); }
	public Vec3d[] getHeldQuadLeashOffsets() { throw new UnsupportedOperationException(); }
	public boolean hasQuadLeashAttachmentPoints() { throw new UnsupportedOperationException(); }
	public void tickHeldLeash(Leashable leashedEntity) { throw new UnsupportedOperationException(); }
	public void onHeldLeashUpdate(Leashable heldLeashable) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashPos(float tickProgress) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	public void setInPowderSnow(boolean inPowderSnow) { throw new UnsupportedOperationException(); }
	public boolean canFreeze() { throw new UnsupportedOperationException(); }
	public boolean shouldEscapePowderSnow() { throw new UnsupportedOperationException(); }
	public float getYaw() { throw new UnsupportedOperationException(); }
	public float getBodyYaw() { throw new UnsupportedOperationException(); }
	public void setYaw(float yaw) { throw new UnsupportedOperationException(); }
	public float getPitch() { throw new UnsupportedOperationException(); }
	public void setPitch(float pitch) { throw new UnsupportedOperationException(); }
	public boolean canSprintAsVehicle() { throw new UnsupportedOperationException(); }
	public float getStepHeight() { throw new UnsupportedOperationException(); }
	public void onExplodedBy(Entity entity) { throw new UnsupportedOperationException(); }
	public final boolean isRemoved() { throw new UnsupportedOperationException(); }
	public Entity.RemovalReason getRemovalReason() { throw new UnsupportedOperationException(); }
	public final void setRemoved(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	protected void unsetRemoved() { throw new UnsupportedOperationException(); }
	public void setChangeListener(EntityChangeListener changeListener) { throw new UnsupportedOperationException(); }
	public boolean shouldSave() { throw new UnsupportedOperationException(); }
	public boolean isPlayer() { throw new UnsupportedOperationException(); }
	public boolean canModifyAt(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isFlyingVehicle() { throw new UnsupportedOperationException(); }
	public World getEntityWorld() { throw new UnsupportedOperationException(); }
	protected void setWorld(World world) { throw new UnsupportedOperationException(); }
	public DamageSources getDamageSources() { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager getRegistryManager() { throw new UnsupportedOperationException(); }
	protected void lerpPosAndRotation(int step, double x, double y, double z, double yaw, double pitch) { throw new UnsupportedOperationException(); }
	public Random getRandom() { throw new UnsupportedOperationException(); }
	public Vec3d getMovement() { throw new UnsupportedOperationException(); }
	public Vec3d getKineticAttackMovement() { throw new UnsupportedOperationException(); }
	public ItemStack getWeaponStack() { throw new UnsupportedOperationException(); }
	public Optional<RegistryKey<LootTable>> getLootTableKey() { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	public final void copyComponentsFrom(ItemStack stack) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected static <T>T castComponentValue(ComponentType<T> type, Object value) { throw new UnsupportedOperationException(); }
	public <T>void setComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	protected <T>boolean copyComponentFrom(ComponentsAccess from, ComponentType<T> type) { throw new UnsupportedOperationException(); }
	public ErrorReporter.Context getErrorReporterContext() { throw new UnsupportedOperationException(); }
	public void registerTracking(ServerWorld world, DebugTrackable.Tracker tracker) { throw new UnsupportedOperationException(); }
	record ErrorReporterContext(Entity entity) implements ErrorReporter.Context {
		public String getName() { throw new UnsupportedOperationException(); }
	}
	public enum MoveEffect {
		NONE, SOUNDS, EVENTS, ALL;
		MoveEffect() {}
		private boolean sounds;
		private boolean events;
		MoveEffect(boolean sounds, boolean events) { throw new UnsupportedOperationException(); }
		public boolean hasAny() { throw new UnsupportedOperationException(); }
		public boolean emitsGameEvents() { throw new UnsupportedOperationException(); }
		public boolean playsSounds() { throw new UnsupportedOperationException(); }
	}
	public interface PositionUpdater {
		void accept(Entity entity, double x, double y, double z);
	}
	record QueuedCollisionCheck(Vec3d from, Vec3d to, Optional<Vec3d> axisDependentOriginalMovement) {
	}
	public enum RemovalReason {
		KILLED, DISCARDED, UNLOADED_TO_CHUNK, UNLOADED_WITH_PLAYER, CHANGED_DIMENSION;
		RemovalReason() {}
		private boolean destroy;
		private boolean save;
		RemovalReason(boolean destroy, boolean save) { throw new UnsupportedOperationException(); }
		public boolean shouldDestroy() { throw new UnsupportedOperationException(); }
		public boolean shouldSave() { throw new UnsupportedOperationException(); }
	}
	public Entity() {}
}
