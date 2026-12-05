package net.minecraft.entity.mob;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.WardenAngerManager;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.task.SonicBoomTask;
import net.minecraft.entity.ai.pathing.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.GameEventTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Unit;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.EntityPositionSource;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.PositionSource;
import net.minecraft.world.event.Vibrations;
import net.minecraft.world.event.listener.EntityGameEventHandler;
import net.minecraft.world.explosion.Explosion;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.Optional;
import java.util.function.BiConsumer;

public class WardenEntity extends HostileEntity implements Vibrations {
	private static int VIBRATION_COOLDOWN_TICKS;
	private static int SONIC_BOOM_COOLDOWN_TICKS;
	private static int MAX_HEALTH;
	private static float MOVEMENT_SPEED;
	private static float KNOCKBACK_RESISTANCE;
	private static float ATTACK_KNOCKBACK;
	private static int ATTACK_DAMAGE;
	private static int FOLLOW_RANGE;
	private static TrackedData<Integer> ANGER;
	private static int DARKNESS_EFFECT_MIN_MULTIPLIER;
	private static int DARKNESS_EFFECT_DURATION;
	private static int ANGER_UPDATE_INTERVAL_TICKS;
	private static int DARKNESS_APPLY_INTERVAL_TICKS;
	private static int TOUCH_COOLDOWN_TICKS;
	private static int ANGRINESS_AMOUNT;
	private static int PROJECTILE_ANGER_AMOUNT;
	private static int DARKNESS_EFFECT_RANGE;
	private static int RECENT_PROJECTILE_MEMORY_TICKS;
	private static int HEARTBEAT_RESET_TICKS;
	private static int VIBRATION_ENTITY_DETECT_RANGE;
	private static float DIG_PARTICLE_DURATION_SECONDS;
	private static float DIG_PARTICLE_SPREAD;
	private static int SONIC_BOOM_ATTACK_COOLDOWN_TICKS;
	private int tendrilAlpha;
	private int lastTendrilAlpha;
	private int heartbeatCooldown;
	private int lastHeartbeatCooldown;
	public AnimationState roaringAnimationState;
	public AnimationState sniffingAnimationState;
	public AnimationState emergingAnimationState;
	public AnimationState diggingAnimationState;
	public AnimationState attackingAnimationState;
	public AnimationState chargingSonicBoomAnimationState;
	private EntityGameEventHandler<Vibrations.VibrationListener> gameEventHandler;
	private Vibrations.Callback vibrationCallback;
	private Vibrations.ListenerData vibrationListenerData;
	public WardenAngerManager angerManager;
	public WardenEntity(EntityType<? extends HostileEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public boolean isInvulnerableTo(ServerWorld world, DamageSource source) { throw new UnsupportedOperationException(); }
	boolean isDiggingOrEmerging() { throw new UnsupportedOperationException(); }
	protected boolean canStartRiding(Entity entity) { throw new UnsupportedOperationException(); }
	public float getWeaponDisableBlockingForSeconds() { throw new UnsupportedOperationException(); }
	protected float calculateNextStepSoundDistance() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder addAttributes() { throw new UnsupportedOperationException(); }
	public boolean occludeVibrationSignals() { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	private static int ATTACK_STATUS;
	private static int TENDRIL_VIBRATION_STATUS;
	private static int SONIC_BOOM_CHARGE_STATUS;
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public int getAnger() { throw new UnsupportedOperationException(); }
	private void updateAnger() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	private int getHeartRate() { throw new UnsupportedOperationException(); }
	public float getTendrilAlpha(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getHeartAlpha(float tickProgress) { throw new UnsupportedOperationException(); }
	private void addDigParticles(AnimationState animationState) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public boolean isImmuneToExplosion(Explosion explosion) { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<WardenEntity> getBrain() { throw new UnsupportedOperationException(); }
	public void updateEventHandler(BiConsumer<EntityGameEventHandler<?>, ServerWorld> callback) { throw new UnsupportedOperationException(); }
	public boolean isValidTarget(Entity entity) { throw new UnsupportedOperationException(); }
	public static void addDarknessToClosePlayers(ServerWorld world, Vec3d pos, Entity entity, int range) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	private void playListeningSound() { throw new UnsupportedOperationException(); }
	public Angriness getAngriness() { throw new UnsupportedOperationException(); }
	private int getAngerAtTarget() { throw new UnsupportedOperationException(); }
	public void removeSuspect(Entity entity) { throw new UnsupportedOperationException(); }
	public void increaseAngerAt(Entity entity) { throw new UnsupportedOperationException(); }
	public void increaseAngerAt(Entity entity, int amount, boolean listening) { throw new UnsupportedOperationException(); }
	public Optional<LivingEntity> getPrimeSuspect() { throw new UnsupportedOperationException(); }
	public LivingEntity getTarget() { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void updateAttackTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public boolean isPushable() { throw new UnsupportedOperationException(); }
	protected void pushAway(Entity entity) { throw new UnsupportedOperationException(); }
	public WardenAngerManager getAngerManager() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	public Vibrations.ListenerData getVibrationListenerData() { throw new UnsupportedOperationException(); }
	public Vibrations.Callback getVibrationCallback() { throw new UnsupportedOperationException(); }
	class VibrationCallback implements Vibrations.Callback {
		private static int RANGE;
		private PositionSource positionSource;
		public int getRange() { throw new UnsupportedOperationException(); }
		public PositionSource getPositionSource() { throw new UnsupportedOperationException(); }
		public TagKey<GameEvent> getTag() { throw new UnsupportedOperationException(); }
		public boolean triggersAvoidCriterion() { throw new UnsupportedOperationException(); }
		public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
		public void accept(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, Entity sourceEntity, Entity entity, float distance) { throw new UnsupportedOperationException(); }
	}
	public WardenEntity() {}
}
