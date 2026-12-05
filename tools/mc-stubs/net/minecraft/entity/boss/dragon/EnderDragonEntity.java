package net.minecraft.entity.boss.dragon;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.minecraft.block.BlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathMinHeap;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.dragon.phase.Phase;
import net.minecraft.entity.boss.dragon.phase.PhaseManager;
import net.minecraft.entity.boss.dragon.phase.PhaseType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.gen.feature.EndPortalFeature;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;

public class EnderDragonEntity extends MobEntity implements Monster {
	private static Logger LOGGER;
	public static TrackedData<Integer> PHASE_TYPE;
	private static TargetPredicate CLOSE_PLAYER_PREDICATE;
	private static int MAX_HEALTH;
	private static int PATH_NODE_COUNT;
	private static int OUTER_RING_COUNT;
	private static int MIDDLE_RING_COUNT;
	private static int INNER_RING_COUNT;
	private static int MIDDLE_RING_START;
	private static int INNER_RING_START;
	private static float OUTER_RING_RADIUS;
	private static float MIDDLE_RING_RADIUS;
	private static float INNER_RING_RADIUS;
	private static int OUTER_RING_HEIGHT_OFFSET;
	private static int MIDDLE_RING_HEIGHT_OFFSET;
	private static int MIN_PATH_NODE_Y;
	private static float TAKEOFF_THRESHOLD;
	private static float WING_SITTING_SPEED;
	private static float WING_SLOWED_FACTOR;
	private static float MOVEMENT_SPEED_FACTOR;
	private static float VELOCITY_DAMPING_XZ;
	private static float YAW_ACCELERATION_DAMPING;
	private static float YAW_ACCELERATION_SCALE;
	private static float MAX_YAW_DELTA;
	private static float VELOCITY_LATERAL_SCALE;
	private static float VELOCITY_LATERAL_BONUS;
	private static float WING_LAUNCH_THRESHOLD;
	private static int GROWL_INTERVAL_BASE;
	private static int DEATH_EXPLOSION_SPREAD_XZ;
	private static int DEATH_EXPLOSION_SPREAD_Y;
	private static int DEATH_PARTICLE_START_TICK;
	private static int DEATH_XP_TICK_INTERVAL;
	private static int DEATH_XP_START_TICK;
	private static int DEATH_TOTAL_TICKS;
	private static int DEATH_XP_FIRST_KILL;
	private static int DEATH_XP_REPEAT_KILL;
	private static float DEATH_XP_PERIODIC_FRACTION;
	private static float DEATH_XP_FINAL_FRACTION;
	private static int WORLD_EVENT_DRAGON_DEATH;
	private static int WORLD_EVENT_BLOCK_BREAK;
	private static float WING_DAMAGE;
	private static float HEAD_DAMAGE;
	private static float CRYSTAL_EXPLOSION_DAMAGE;
	private static float BODY_DAMAGE_REDUCTION;
	private static float BODY_DAMAGE_MIN;
	private static float DAMAGE_THRESHOLD;
	private static float DEATH_RISE_SPEED;
	private static int CRYSTAL_SEARCH_INTERVAL;
	private static int CRYSTAL_SEARCH_RADIUS;
	private static double WING_LAUNCH_FORCE;
	private static double WING_LAUNCH_VERTICAL;
	private static double MIN_HORIZONTAL_DIST_SQ;
	private static int TAIL_SEGMENT_COUNT;
	private static int TAIL_FRAME_BASE;
	private static int TAIL_FRAME_STEP;
	private static float TAIL_SEGMENT_SPACING;
	private static float HEAD_FORWARD_OFFSET;
	private static float NECK_FORWARD_OFFSET;
	private static float WING_LATERAL_OFFSET;
	private static float WING_VERTICAL_OFFSET;
	private static float BODY_LATERAL_OFFSET;
	private static int PITCH_FRAME_NEAR;
	private static int PITCH_FRAME_FAR;
	private static float PITCH_SCALE;
	private static float LANDING_PITCH_FACTOR;
	private static float LANDING_PITCH_MULTIPLIER;
	private static float LANDING_PITCH_DEGREES;
	private static float SITTING_PITCH_DEGREES;
	private static float LANDING_MIN_DISTANCE_FACTOR;
	private static float LANDING_MAX_PITCH_SCALE;
	public EnderDragonFrameTracker frameTracker;
	private EnderDragonPart[] parts;
	public EnderDragonPart head;
	private EnderDragonPart neck;
	private EnderDragonPart body;
	private EnderDragonPart tail1;
	private EnderDragonPart tail2;
	private EnderDragonPart tail3;
	private EnderDragonPart rightWing;
	private EnderDragonPart leftWing;
	public float lastWingPosition;
	public float wingPosition;
	public boolean slowedDownByBlock;
	public int ticksSinceDeath;
	public float yawAcceleration;
	public EndCrystalEntity connectedCrystal;
	private EnderDragonFight fight;
	private BlockPos fightOrigin;
	private PhaseManager phaseManager;
	private int ticksUntilNextGrowl;
	private float damageDuringSitting;
	private PathNode[] pathNodes;
	private int[] pathNodeConnections;
	private PathMinHeap pathHeap;
	public EnderDragonEntity(EntityType<? extends EnderDragonEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public void setFight(EnderDragonFight fight) { throw new UnsupportedOperationException(); }
	public void setFightOrigin(BlockPos fightOrigin) { throw new UnsupportedOperationException(); }
	public BlockPos getFightOrigin() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createEnderDragonAttributes() { throw new UnsupportedOperationException(); }
	public boolean isFlappingWings() { throw new UnsupportedOperationException(); }
	public void addFlapEffects() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	private void tickClientSide() { throw new UnsupportedOperationException(); }
	private void syncFightIfNeeded() { throw new UnsupportedOperationException(); }
	private void spawnDeathParticles() { throw new UnsupportedOperationException(); }
	private void updateWingPosition() { throw new UnsupportedOperationException(); }
	private void tickServerMovement(ServerWorld serverWorld) { throw new UnsupportedOperationException(); }
	private void applyPathTargetMovement(Phase phase, Vec3d pathTarget) { throw new UnsupportedOperationException(); }
	private void applyWingCollisionDamage(ServerWorld serverWorld) { throw new UnsupportedOperationException(); }
	private void updateBodyParts() { throw new UnsupportedOperationException(); }
	private void updateBodyPartPositions(ServerWorld serverWorld) { throw new UnsupportedOperationException(); }
	private void movePart(EnderDragonPart part, double dx, double dy, double dz) { throw new UnsupportedOperationException(); }
	private float getHeadVerticalMovement() { throw new UnsupportedOperationException(); }
	private void tickWithEndCrystals() { throw new UnsupportedOperationException(); }
	private void launchLivingEntities(ServerWorld world, List<Entity> entities) { throw new UnsupportedOperationException(); }
	private void damageLivingEntities(ServerWorld world, List<Entity> entities) { throw new UnsupportedOperationException(); }
	private float wrapYawChange(double yawDegrees) { throw new UnsupportedOperationException(); }
	private boolean destroyBlocks(ServerWorld world, Box box) { throw new UnsupportedOperationException(); }
	public boolean damagePart(ServerWorld world, EnderDragonPart part, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void parentDamage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void kill(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void updatePostDeath() { throw new UnsupportedOperationException(); }
	public int getNearestPathNodeIndex() { throw new UnsupportedOperationException(); }
	private void initPathNodes() { throw new UnsupportedOperationException(); }
	public int getNearestPathNodeIndex(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Path findPath(int from, int to, PathNode extraNode) { throw new UnsupportedOperationException(); }
	private Path getPathOfAllPredecessors(PathNode start, PathNode end) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void checkDespawn() { throw new UnsupportedOperationException(); }
	public EnderDragonPart[] getBodyParts() { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	public Vec3d getRotationVectorFromPhase(float tickProgress) { throw new UnsupportedOperationException(); }
	public void crystalDestroyed(ServerWorld world, EndCrystalEntity crystal, BlockPos pos, DamageSource source) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public PhaseManager getPhaseManager() { throw new UnsupportedOperationException(); }
	public EnderDragonFight getFight() { throw new UnsupportedOperationException(); }
	public boolean addStatusEffect(StatusEffectInstance effect, Entity source) { throw new UnsupportedOperationException(); }
	protected boolean canStartRiding(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean canUsePortals(boolean allowVehicles) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public boolean canTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	protected float clampScale(float scale) { throw new UnsupportedOperationException(); }
	public EnderDragonEntity() {}
}
