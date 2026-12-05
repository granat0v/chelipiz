package net.minecraft.entity.passive;

import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.control.BodyControl;
import net.minecraft.entity.ai.control.FlightMoveControl;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.TemptGoal;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.GhastEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.EntityPositionSyncS2CPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.*;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.biome.Biome;
import org.jspecify.annotations.Nullable;

public class HappyGhastEntity extends AnimalEntity {
	public static float GHASTLING_SCALE;
	public static int TEMPT_RANGE;
	public static int POSITION_TARGET_RANGE_WITH_ARMOR;
	public static int POSITION_TARGET_RANGE_WITHOUT_ARMOR;
	public static int POSITION_TARGET_UPDATE_MARGIN;
	public static int STILL_TIMEOUT_ON_DISMOUNT;
	public static int REGEN_INTERVAL_NORMAL;
	public static int MAX_PASSENGERS;
	private static int MIN_AGE_FOR_STILL_TIMEOUT_DECREASE;
	private static int STILL_TIMEOUT_ON_MOUNT;
	public static float ADULT_SOUND_VOLUME;
	private int ropeRemovalTimer;
	private int stillTimeout;
	private static TrackedData<Boolean> HAS_ROPES;
	private static TrackedData<Boolean> STAYING_STILL;
	private static float GHASTLING_SOUND_VOLUME;
	public HappyGhastEntity(EntityType<? extends HappyGhastEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	private void setStillTimeout(int stillTimeout) { throw new UnsupportedOperationException(); }
	private EntityNavigation createGhastlingNavigation(World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	private void initAdultHappyGhast() { throw new UnsupportedOperationException(); }
	private void initGhastling() { throw new UnsupportedOperationException(); }
	protected void onGrowUp() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createHappyGhastAttributes() { throw new UnsupportedOperationException(); }
	protected float clampScale(float scale) { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	public boolean isClimbing() { throw new UnsupportedOperationException(); }
	public void travel(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public boolean canBreatheInWater() { throw new UnsupportedOperationException(); }
	protected boolean shouldFollowLeash() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public float getSoundPitch() { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	public int getMinAmbientSoundDelay() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	public int getLimitPerChunk() { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public boolean canEat() { throw new UnsupportedOperationException(); }
	public float getScaleFactor() { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canUseSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected boolean canDispenserEquipSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	private void addPassenger(PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected void addPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	protected void removePassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	protected boolean canAddPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	public LivingEntity getControllingPassenger() { throw new UnsupportedOperationException(); }
	protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected Vec2f getGhastRotation(LivingEntity controllingEntity) { throw new UnsupportedOperationException(); }
	protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected Brain.Profile<HappyGhastEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	private int getUpdatedPositionTargetRange() { throw new UnsupportedOperationException(); }
	private void updatePositionTarget() { throw new UnsupportedOperationException(); }
	private void tickRegeneration() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	private void setHasRopes(boolean hasRopes) { throw new UnsupportedOperationException(); }
	public boolean hasRopes() { throw new UnsupportedOperationException(); }
	private void syncStayingStill() { throw new UnsupportedOperationException(); }
	public boolean isStayingStill() { throw new UnsupportedOperationException(); }
	public boolean hasQuadLeashAttachmentPoints() { throw new UnsupportedOperationException(); }
	public Vec3d[] getHeldQuadLeashOffsets() { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	public double getElasticLeashDistance() { throw new UnsupportedOperationException(); }
	public double getLeashSnappingDistance() { throw new UnsupportedOperationException(); }
	public void onLongLeashTick() { throw new UnsupportedOperationException(); }
	public void tickHeldLeash(Leashable leashedEntity) { throw new UnsupportedOperationException(); }
	public void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean isStill() { throw new UnsupportedOperationException(); }
	private boolean hasPlayerOnTop() { throw new UnsupportedOperationException(); }
	protected BodyControl createBodyControl() { throw new UnsupportedOperationException(); }
	public boolean isCollidable(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean isFlyingVehicle() { throw new UnsupportedOperationException(); }
	public Vec3d updatePassengerForDismount(LivingEntity passenger) { throw new UnsupportedOperationException(); }
	static class GhastlingNavigation extends BirdNavigation {
		public GhastlingNavigation(HappyGhastEntity entity, World world) { throw new UnsupportedOperationException(); }
		protected boolean canPathDirectlyThrough(Vec3d origin, Vec3d target) { throw new UnsupportedOperationException(); }
		public GhastlingNavigation() {}
	}
	class HappyGhastBodyControl extends BodyControl {
		public HappyGhastBodyControl() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	class HappyGhastLookControl extends LookControl {
		public HappyGhastLookControl() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public static float getYawToSubtract(float yaw) { throw new UnsupportedOperationException(); }
	}
	class HappyGhastSwimGoal extends SwimGoal {
		public HappyGhastSwimGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
	}
	public HappyGhastEntity() {}
}
