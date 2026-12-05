package net.minecraft.entity.passive;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.control.AquaticMoveControl;
import net.minecraft.entity.ai.control.YawAdjustingLookControl;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.ai.pathing.SwimNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.MountScreenHandler;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

public abstract class AbstractNautilusEntity extends TameableEntity implements RideableInventory, JumpingMount {
	public static int TAMING_CHANCE_DENOMINATOR;
	public static int TAMING_CHANCE_NUMERATOR;
	public static int SADDLE_TARGET_RANGE;
	public static int UNSADDLED_TARGET_RANGE;
	public static int POSITION_TARGET_EXTRA_RANGE;
	private static int BREATH_EFFECT_DURATION;
	private static int BREATH_EFFECT_REFRESH_INTERVAL;
	private static double DASH_WATER_MULTIPLIER;
	private static float MOVE_CONTROL_SPEED_WATER;
	private static float SADDLED_SPEED_WATER;
	private static float SADDLED_SPEED_LAND;
	private static TrackedData<Boolean> DASHING;
	private static int DASH_COOLDOWN_TICKS;
	private static int TAMING_CHANCE_ROLL;
	private static float DASH_WATER_STRENGTH;
	private static float DASH_LAND_STRENGTH;
	private int jumpCooldown;
	protected float dashStrength;
	protected SimpleInventory inventory;
	private static double PARTICLE_VELOCITY_MIN;
	private static double PARTICLE_VELOCITY_MAX;
	private static double PARTICLE_SPREAD_MIN;
	private static double PARTICLE_SPREAD_MAX;
	private static float PARTICLE_SPAWN_CHANCE;
	private static float PARTICLE_VELOCITY_SCALE;
	public AbstractNautilusEntity(EntityType<? extends AbstractNautilusEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void eat(PlayerEntity player, Hand hand, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createNautilusAttributes() { throw new UnsupportedOperationException(); }
	public boolean isPushedByFluids() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<? extends AbstractNautilusEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public boolean canUseSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected boolean canDispenserEquipSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected boolean canAddPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	public LivingEntity getControllingPassenger() { throw new UnsupportedOperationException(); }
	protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected Vec2f getControlledRotation(LivingEntity entity) { throw new UnsupportedOperationException(); }
	protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected void travelInWater(Vec3d movementInput, double gravity, boolean falling, double y) { throw new UnsupportedOperationException(); }
	protected float getSaddledSpeed(PlayerEntity controllingPlayer) { throw new UnsupportedOperationException(); }
	protected void putPlayerOnBack(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private int getMaxTargetRange() { throw new UnsupportedOperationException(); }
	protected void tickPositionTarget() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void tickController(World world) { throw new UnsupportedOperationException(); }
	private void spawnParticles() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean canJump() { throw new UnsupportedOperationException(); }
	public void setJumpStrength(int strength) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean isDashing() { throw new UnsupportedOperationException(); }
	public void setDashing(boolean dashing) { throw new UnsupportedOperationException(); }
	protected void dash(float strength, PlayerEntity controller) { throw new UnsupportedOperationException(); }
	public void startJumping(int height) { throw new UnsupportedOperationException(); }
	public int getJumpCooldown() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public void stopJumping() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDashSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDashReadySound() { throw new UnsupportedOperationException(); }
	public ActionResult interact(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	private void tryTame(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean canHaveStatusEffect(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) { throw new UnsupportedOperationException(); }
	public final int getSlotCount() { throw new UnsupportedOperationException(); }
	protected void initInventory() { throw new UnsupportedOperationException(); }
	public void openInventory(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public boolean areInventoriesDifferent(Inventory inventory) { throw new UnsupportedOperationException(); }
	public int getInventoryColumns() { throw new UnsupportedOperationException(); }
	protected boolean isControlledByMob() { throw new UnsupportedOperationException(); }
	protected boolean hasAttackTarget() { throw new UnsupportedOperationException(); }
	public AbstractNautilusEntity() {}
}
