package net.minecraft.entity.boss;

import com.google.common.collect.ImmutableList;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.control.FlightMoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.WindChargeEntity;
import net.minecraft.entity.projectile.WitherSkullEntity;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;

public class WitherEntity extends HostileEntity implements RangedAttackMob {
	private static TrackedData<Integer> TRACKED_ENTITY_ID_1;
	private static TrackedData<Integer> TRACKED_ENTITY_ID_2;
	private static TrackedData<Integer> TRACKED_ENTITY_ID_3;
	private static List<TrackedData<Integer>> TRACKED_ENTITY_IDS;
	private static TrackedData<Integer> INVUL_TIMER;
	private static int ON_SUMMONED_INVUL_TIMER;
	private static int DEFAULT_INVUL_TIMER;
	private static int SIDE_HEAD_COUNT;
	private static int SKULL_COOLDOWN_BASE;
	private static int SKULL_COOLDOWN_RANDOM;
	private static int SKULL_COOLDOWN_ON_HIT;
	private static int SKULL_COOLDOWN_ON_HIT_RANDOM;
	private static int CHARGED_SKULL_THRESHOLD;
	private static int CHARGED_SKULL_BONUS;
	private static int BLOCK_BREAKING_COOLDOWN_ON_HIT;
	private static int HEAL_INTERVAL_TICKS;
	private static int INVUL_HEAL_INTERVAL_TICKS;
	private static int INVUL_HEAL_AMOUNT;
	private static int HEAL_AMOUNT;
	private static double CHARGED_SKULL_RANGE_X;
	private static double CHARGED_SKULL_RANGE_Y;
	private static double CHARGED_SKULL_RANGE_Z;
	private static double HEAD_TARGET_MAX_DISTANCE;
	private static double HEAD_TRACK_DISTANCE_SQ;
	private static double HORIZONTAL_CHASE_DISTANCE_SQ;
	private static double SIDE_HEAD_OFFSET;
	private static float SIDE_HEAD_YAW_SPEED;
	private static float SIDE_HEAD_PITCH_SPEED;
	private static float VELOCITY_DAMPING_Y;
	private static float VELOCITY_PUSH_FACTOR;
	private static float VELOCITY_DRAG_FACTOR;
	private static float HORIZONTAL_SPEED_THRESHOLD;
	private static float PARTICLE_SPREAD;
	private static float INVUL_PARTICLE_HEIGHT;
	private static float CENTER_HEAD_Y_OFFSET;
	private static float SIDE_HEAD_Y_OFFSET;
	private static int EXPERIENCE_POINTS;
	private static TargetPredicate.EntityPredicate CAN_ATTACK_PREDICATE;
	private static TargetPredicate HEAD_TARGET_PREDICATE;
	private float[] sideHeadPitches;
	private float[] sideHeadYaws;
	private float[] lastSideHeadPitches;
	private float[] lastSideHeadYaws;
	private int[] skullCooldowns;
	private int[] chargedSkullCooldowns;
	private int blockBreakingCooldown;
	private ServerBossBar bossBar;
	public WitherEntity(EntityType<? extends WitherEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void setCustomName(Text name) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public static boolean canDestroy(BlockState block) { throw new UnsupportedOperationException(); }
	public void onSummoned() { throw new UnsupportedOperationException(); }
	public void slowMovement(BlockState state, Vec3d multiplier) { throw new UnsupportedOperationException(); }
	public void onStartedTrackingBy(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onStoppedTrackingBy(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private double getHeadX(int headIndex) { throw new UnsupportedOperationException(); }
	private double getHeadY(int headIndex) { throw new UnsupportedOperationException(); }
	private double getHeadZ(int headIndex) { throw new UnsupportedOperationException(); }
	private float getNextAngle(float lastAngle, float desiredAngle, float maxDifference) { throw new UnsupportedOperationException(); }
	private void shootSkullAt(int headIndex, LivingEntity target) { throw new UnsupportedOperationException(); }
	private void shootSkullAt(int headIndex, double targetX, double targetY, double targetZ, boolean charged) { throw new UnsupportedOperationException(); }
	public void shootAt(LivingEntity target, float pullProgress) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) { throw new UnsupportedOperationException(); }
	public void checkDespawn() { throw new UnsupportedOperationException(); }
	public boolean addStatusEffect(StatusEffectInstance effect, Entity source) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createWitherAttributes() { throw new UnsupportedOperationException(); }
	public float[] getSideHeadYaws() { throw new UnsupportedOperationException(); }
	public float[] getSideHeadPitches() { throw new UnsupportedOperationException(); }
	public int getInvulnerableTimer() { throw new UnsupportedOperationException(); }
	public void setInvulTimer(int ticks) { throw new UnsupportedOperationException(); }
	public int getTrackedEntityId(int headIndex) { throw new UnsupportedOperationException(); }
	public void setTrackedEntityId(int headIndex, int id) { throw new UnsupportedOperationException(); }
	public boolean isArmored() { throw new UnsupportedOperationException(); }
	protected boolean canStartRiding(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean canUsePortals(boolean allowVehicles) { throw new UnsupportedOperationException(); }
	public boolean canHaveStatusEffect(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	class DescendAtHalfHealthGoal extends Goal {
		public DescendAtHalfHealthGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
	}
	public WitherEntity() {}
}
