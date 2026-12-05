package net.minecraft.entity.mob;

import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CreakingHeartBlock;
import net.minecraft.block.entity.CreakingHeartBlockEntity;
import net.minecraft.block.enums.CreakingHeartState;
import net.minecraft.entity.AnimationState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.control.BodyControl;
import net.minecraft.entity.ai.control.JumpControl;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.pathing.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public class CreakingEntity extends HostileEntity {
	private static int ATTACK_ANIMATION_DURATION;
	private static int INVULNERABLE_TIMER_RESET;
	private static int PLAYER_INTERSECTION_THRESHOLD;
	private static float ATTACK_DAMAGE;
	private static float FOLLOW_RANGE;
	private static float ACTIVATION_RANGE_SQUARED;
	private static float MOVEMENT_SPEED;
	private static int STATUS_INVULNERABLE;
	private static int STATUS_ATTACK;
	public static int CRUMBLING_DEATH_TICKS;
	public static int CRUMBLING_FINISH_TICKS;
	public static float LIMB_ANIMATION_SPEED;
	public static int EYE_GLOW_COLOR;
	public static int EYE_INACTIVE_COLOR;
	private static TrackedData<Boolean> UNROOTED;
	private static TrackedData<Boolean> ACTIVE;
	private static TrackedData<Boolean> CRUMBLING;
	private static TrackedData<Optional<BlockPos>> HOME_POS;
	private int attackAnimationTimer;
	public AnimationState attackAnimationState;
	public AnimationState invulnerableAnimationState;
	public AnimationState crumblingAnimationState;
	private int invulnerableAnimationTimer;
	private boolean glowingEyesWhileCrumbling;
	private int nextEyeFlickerTime;
	private int playerIntersectionTimer;
	public CreakingEntity(EntityType<? extends CreakingEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public void initHomePos(BlockPos homePos) { throw new UnsupportedOperationException(); }
	public boolean isTransient() { throw new UnsupportedOperationException(); }
	protected BodyControl createBodyControl() { throw new UnsupportedOperationException(); }
	protected Brain.Profile<CreakingEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createCreakingAttributes() { throw new UnsupportedOperationException(); }
	public boolean isUnrooted() { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public PlayerEntity becomeAngryAndGetPlayer(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean isPushable() { throw new UnsupportedOperationException(); }
	public void addVelocity(double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	public Brain<CreakingEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void updatePostDeath() { throw new UnsupportedOperationException(); }
	protected void updateLimbs(float posDelta) { throw new UnsupportedOperationException(); }
	private void tickAttackAnimation() { throw new UnsupportedOperationException(); }
	public void finishCrumbling() { throw new UnsupportedOperationException(); }
	public void killFromHeart(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public boolean isFireImmune() { throw new UnsupportedOperationException(); }
	public boolean canUsePortals(boolean allowVehicles) { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	public boolean isStuckWithPlayer() { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void setHomePos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPos getHomePos() { throw new UnsupportedOperationException(); }
	public void setCrumbling() { throw new UnsupportedOperationException(); }
	public boolean isCrumbling() { throw new UnsupportedOperationException(); }
	public boolean hasGlowingEyesWhileCrumbling() { throw new UnsupportedOperationException(); }
	public void updateCrumblingEyeFlicker() { throw new UnsupportedOperationException(); }
	public void playAttackSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public LivingEntity getTarget() { throw new UnsupportedOperationException(); }
	public void takeKnockback(double strength, double x, double z) { throw new UnsupportedOperationException(); }
	public boolean shouldBeUnrooted() { throw new UnsupportedOperationException(); }
	public void activate(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void deactivate() { throw new UnsupportedOperationException(); }
	public void setActive(boolean active) { throw new UnsupportedOperationException(); }
	public boolean isActive() { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	class CreakingBodyControl extends BodyControl {
		public CreakingBodyControl(CreakingEntity creaking) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public CreakingBodyControl() {}
	}
	class CreakingJumpControl extends JumpControl {
		public CreakingJumpControl(CreakingEntity creaking) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public CreakingJumpControl() {}
	}
	class CreakingLandPathNodeMaker extends LandPathNodeMaker {
		private static int MAX_PATHFINDING_DISTANCE_SQUARED;
		public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) { throw new UnsupportedOperationException(); }
	}
	class CreakingLookControl extends LookControl {
		public CreakingLookControl(CreakingEntity creaking) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public CreakingLookControl() {}
	}
	class CreakingMoveControl extends MoveControl {
		public CreakingMoveControl(CreakingEntity creaking) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public CreakingMoveControl() {}
	}
	class CreakingNavigation extends MobNavigation {
		public CreakingNavigation(CreakingEntity creaking, World world) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		protected PathNodeNavigator createPathNodeNavigator(int range) { throw new UnsupportedOperationException(); }
		public CreakingNavigation() {}
	}
	public CreakingEntity() {}
}
