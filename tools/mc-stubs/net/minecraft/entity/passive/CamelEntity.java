package net.minecraft.entity.passive;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockState;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.control.BodyControl;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

public class CamelEntity extends AbstractHorseEntity {
	public static float BABY_SCALE;
	public static int DASH_COOLDOWN_TICKS;
	public static int MAX_HEAD_ROTATION;
	private static float SPRINT_SPEED_BONUS;
	private static float DASH_VERTICAL_SPEED_FACTOR;
	private static float DASH_HORIZONTAL_SPEED_FACTOR;
	private static int IDLE_ANIMATION_COOLDOWN_RANDOM_RANGE;
	private static int SITTING_POSE_CHANGE_TICKS;
	private static int STANDING_POSE_CHANGE_TICKS;
	private static int IDLE_ANIMATION_COOLDOWN_MIN;
	private static float SITTING_HEIGHT_REDUCTION;
	private static long DEFAULT_LAST_POSE_TICK;
	public static TrackedData<Boolean> DASHING;
	public static TrackedData<Long> LAST_POSE_TICK;
	public AnimationState sittingTransitionAnimationState;
	public AnimationState sittingAnimationState;
	public AnimationState standingTransitionAnimationState;
	public AnimationState idlingAnimationState;
	public AnimationState dashingAnimationState;
	private static EntityDimensions SITTING_DIMENSIONS;
	private int dashCooldown;
	private int idleAnimationCooldown;
	public CamelEntity(EntityType<? extends CamelEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createCamelAttributes() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<CamelEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected Brain.Profile<CamelEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void updateAnimations() { throw new UnsupportedOperationException(); }
	protected void updateLimbs(float posDelta) { throw new UnsupportedOperationException(); }
	public void travel(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	public boolean isStationary() { throw new UnsupportedOperationException(); }
	protected float getSaddledSpeed(PlayerEntity controllingPlayer) { throw new UnsupportedOperationException(); }
	protected Vec2f getControlledRotation(LivingEntity controllingPassenger) { throw new UnsupportedOperationException(); }
	protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	public boolean canJump() { throw new UnsupportedOperationException(); }
	public void setJumpStrength(int strength) { throw new UnsupportedOperationException(); }
	public boolean canSprintAsVehicle() { throw new UnsupportedOperationException(); }
	protected void jump(float strength, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	public boolean isDashing() { throw new UnsupportedOperationException(); }
	public void setDashing(boolean dashing) { throw new UnsupportedOperationException(); }
	public void startJumping(int height) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDashSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDashReadySound() { throw new UnsupportedOperationException(); }
	public void stopJumping() { throw new UnsupportedOperationException(); }
	public int getJumpCooldown() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public void onLongLeashTick() { throw new UnsupportedOperationException(); }
	public Vec3d[] getQuadLeashOffsets() { throw new UnsupportedOperationException(); }
	public boolean canChangePose() { throw new UnsupportedOperationException(); }
	protected boolean receiveFood(PlayerEntity player, ItemStack item) { throw new UnsupportedOperationException(); }
	protected boolean shouldAmbientStand() { throw new UnsupportedOperationException(); }
	public boolean canBreedWith(AnimalEntity other) { throw new UnsupportedOperationException(); }
	public CamelEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	protected SoundEvent getEatSound() { throw new UnsupportedOperationException(); }
	protected void applyDamage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) { throw new UnsupportedOperationException(); }
	public float getScaleFactor() { throw new UnsupportedOperationException(); }
	private double getPassengerAttachmentY(boolean primaryPassenger, float tickProgress, EntityDimensions dimensions, float scaleFactor) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset(float tickProgress) { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	protected boolean canAddPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	public boolean isSitting() { throw new UnsupportedOperationException(); }
	public boolean shouldUpdateSittingAnimations() { throw new UnsupportedOperationException(); }
	public boolean isChangingPose() { throw new UnsupportedOperationException(); }
	private boolean shouldPlaySittingTransitionAnimation() { throw new UnsupportedOperationException(); }
	public void startSitting() { throw new UnsupportedOperationException(); }
	public void startStanding() { throw new UnsupportedOperationException(); }
	protected SoundEvent getStandSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSitSound() { throw new UnsupportedOperationException(); }
	public void setStanding() { throw new UnsupportedOperationException(); }
	public void setLastPoseTick(long lastPoseTick) { throw new UnsupportedOperationException(); }
	private void initLastPoseTick(long time) { throw new UnsupportedOperationException(); }
	public long getTimeSinceLastPoseTick() { throw new UnsupportedOperationException(); }
	protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) { throw new UnsupportedOperationException(); }
	protected RegistryEntry.Reference<SoundEvent> getSaddleSound() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public boolean isTame() { throw new UnsupportedOperationException(); }
	public void openInventory(PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected BodyControl createBodyControl() { throw new UnsupportedOperationException(); }
	class CamelBodyControl extends BodyControl {
		public CamelBodyControl(CamelEntity camel) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public CamelBodyControl() {}
	}
	class CamelLookControl extends LookControl {
		public CamelLookControl() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	class CamelMoveControl extends MoveControl {
		public CamelMoveControl() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	public CamelEntity() {}
}
