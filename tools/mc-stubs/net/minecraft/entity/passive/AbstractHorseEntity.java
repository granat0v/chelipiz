package net.minecraft.entity.passive;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.MountScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.function.DoubleSupplier;
import java.util.function.IntUnaryOperator;

public abstract class AbstractHorseEntity extends AnimalEntity implements RideableInventory, Tameable, JumpingMount {
	public static int MAX_TEMPER;
	public static int TEMPER_RANGE;
	public static double TAMING_SPEED;
	private static float MIN_MOVEMENT_SPEED_BONUS;
	private static float MAX_MOVEMENT_SPEED_BONUS;
	private static float MIN_JUMP_STRENGTH_BONUS;
	private static float MAX_JUMP_STRENGTH_BONUS;
	private static float MIN_HEALTH_BONUS;
	private static float MAX_HEALTH_BONUS;
	private static float MIN_SPEED;
	private static float MAX_SPEED;
	private static int EATING_TICKS_MAX;
	private static int EATING_GRASS_TICKS_MAX;
	private static int TAIL_WAG_TICKS_MAX;
	private static int MOUNTING_TICKS_MAX;
	private static int ANGRY_TICKS_DEFAULT;
	private static int PARTICLE_COUNT;
	private static int HEAL_INTERVAL;
	private static int GRASS_EAT_CHANCE;
	private static int TAIL_WAG_CHANCE;
	private static int STEP_SOUND_INTERVAL;
	private static int STEP_SOUND_PERIOD;
	private static int INVENTORY_SLOT_OFFSET;
	private static TargetPredicate.EntityPredicate IS_BRED_HORSE;
	private static TargetPredicate PARENT_HORSE_PREDICATE;
	private static TrackedData<Byte> HORSE_FLAGS;
	private static int TAMED_FLAG;
	private static int BRED_FLAG;
	private static int EATING_GRASS_FLAG;
	private static int ANGRY_FLAG;
	private static int EATING_FLAG;
	public static int INVENTORY_SLOT_COUNT;
	private int eatingGrassTicks;
	private int eatingTicks;
	private int angryTicks;
	public int tailWagTicks;
	public int mountingTicks;
	protected SimpleInventory items;
	protected int temper;
	protected float jumpStrength;
	protected boolean jumping;
	private float eatingGrassAnimationProgress;
	private float lastEatingGrassAnimationProgress;
	private float angryAnimationProgress;
	private float lastAngryAnimationProgress;
	private float eatingAnimationProgress;
	private float lastEatingAnimationProgress;
	protected boolean playExtraHorseSounds;
	protected int soundTicks;
	private LazyEntityReference<LivingEntity> ownerReference;
	public AbstractHorseEntity(EntityType<? extends AbstractHorseEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected void initCustomGoals() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected boolean getHorseFlag(int bitmask) { throw new UnsupportedOperationException(); }
	protected void setHorseFlag(int bitmask, boolean flag) { throw new UnsupportedOperationException(); }
	public boolean isTame() { throw new UnsupportedOperationException(); }
	public LazyEntityReference<LivingEntity> getOwnerReference() { throw new UnsupportedOperationException(); }
	public void setOwner(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public void setTame(boolean tame) { throw new UnsupportedOperationException(); }
	public void onLongLeashTick() { throw new UnsupportedOperationException(); }
	public boolean canUseQuadLeashAttachmentPoint() { throw new UnsupportedOperationException(); }
	public Vec3d[] getQuadLeashOffsets() { throw new UnsupportedOperationException(); }
	public boolean isEatingGrass() { throw new UnsupportedOperationException(); }
	public boolean isAngry() { throw new UnsupportedOperationException(); }
	public boolean isBred() { throw new UnsupportedOperationException(); }
	public void setBred(boolean bred) { throw new UnsupportedOperationException(); }
	public boolean canUseSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void equipHorseArmor(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected boolean canDispenserEquipSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public int getTemper() { throw new UnsupportedOperationException(); }
	public void setTemper(int temper) { throw new UnsupportedOperationException(); }
	public int addTemper(int difference) { throw new UnsupportedOperationException(); }
	public boolean isPushable() { throw new UnsupportedOperationException(); }
	private void playEatingAnimation() { throw new UnsupportedOperationException(); }
	public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public final int getInventorySize() { throw new UnsupportedOperationException(); }
	protected void onChestedStatusChanged() { throw new UnsupportedOperationException(); }
	protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected boolean shouldAmbientStand() { throw new UnsupportedOperationException(); }
	protected SoundEvent getEatSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAngrySound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private boolean isWooden(BlockSoundGroup soundGroup) { throw new UnsupportedOperationException(); }
	protected void playWalkSound(BlockSoundGroup group) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createBaseHorseAttributes() { throw new UnsupportedOperationException(); }
	public int getLimitPerChunk() { throw new UnsupportedOperationException(); }
	public int getMaxTemper() { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	public int getMinAmbientSoundDelay() { throw new UnsupportedOperationException(); }
	public void openInventory(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ActionResult interactHorse(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected boolean receiveFood(PlayerEntity player, ItemStack item) { throw new UnsupportedOperationException(); }
	protected void putPlayerOnBack(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean isImmobile() { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void wagTail() { throw new UnsupportedOperationException(); }
	protected void dropInventory(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void walkToParent(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean eatsGrass() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	private void setEating() { throw new UnsupportedOperationException(); }
	public void setEatingGrass(boolean eatingGrass) { throw new UnsupportedOperationException(); }
	public void setAngry(int ticks) { throw new UnsupportedOperationException(); }
	public void setNotAngry() { throw new UnsupportedOperationException(); }
	public SoundEvent getAmbientStandSound() { throw new UnsupportedOperationException(); }
	public void updateAnger() { throw new UnsupportedOperationException(); }
	public void playAngrySound() { throw new UnsupportedOperationException(); }
	public boolean bondWithPlayer(PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected Vec2f getControlledRotation(LivingEntity controllingPassenger) { throw new UnsupportedOperationException(); }
	protected void addPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected float getSaddledSpeed(PlayerEntity controllingPlayer) { throw new UnsupportedOperationException(); }
	protected void jump(float strength, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected void playJumpSound() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean canBreedWith(AnimalEntity other) { throw new UnsupportedOperationException(); }
	protected boolean canBreed() { throw new UnsupportedOperationException(); }
	public boolean isControlledByMob() { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	protected void setChildAttributes(PassiveEntity other, AbstractHorseEntity child) { throw new UnsupportedOperationException(); }
	private void setChildAttribute(PassiveEntity other, AbstractHorseEntity child, RegistryEntry<EntityAttribute> attribute, double min, double max) { throw new UnsupportedOperationException(); }
	static double calculateAttributeBaseValue(double parentBase, double otherParentBase, double min, double max, Random random) { throw new UnsupportedOperationException(); }
	public float getEatingGrassAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getAngryAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getEatingAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public void setJumpStrength(int strength) { throw new UnsupportedOperationException(); }
	public boolean canJump() { throw new UnsupportedOperationException(); }
	public void startJumping(int height) { throw new UnsupportedOperationException(); }
	public void stopJumping() { throw new UnsupportedOperationException(); }
	protected void spawnPlayerReactionParticles(boolean positive) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater positionUpdater) { throw new UnsupportedOperationException(); }
	protected static float getChildHealthBonus(IntUnaryOperator randomIntGetter) { throw new UnsupportedOperationException(); }
	protected static double getChildJumpStrengthBonus(DoubleSupplier randomDoubleGetter) { throw new UnsupportedOperationException(); }
	protected static double getChildMovementSpeedBonus(DoubleSupplier randomDoubleGetter) { throw new UnsupportedOperationException(); }
	public boolean isClimbing() { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public LivingEntity getControllingPassenger() { throw new UnsupportedOperationException(); }
	private Vec3d locateSafeDismountingPos(Vec3d offset, LivingEntity passenger) { throw new UnsupportedOperationException(); }
	public Vec3d updatePassengerForDismount(LivingEntity passenger) { throw new UnsupportedOperationException(); }
	protected void initAttributes(Random random) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public boolean areInventoriesDifferent(Inventory inventory) { throw new UnsupportedOperationException(); }
	public int getMinAmbientStandDelay() { throw new UnsupportedOperationException(); }
	protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) { throw new UnsupportedOperationException(); }
	public int getInventoryColumns() { throw new UnsupportedOperationException(); }
	class HorseEscapeDangerGoal extends EscapeDangerGoal {
		public HorseEscapeDangerGoal(double speed) { throw new UnsupportedOperationException(); }
		public boolean isInDanger() { throw new UnsupportedOperationException(); }
		public HorseEscapeDangerGoal() {}
	}
	public AbstractHorseEntity() {}
}
