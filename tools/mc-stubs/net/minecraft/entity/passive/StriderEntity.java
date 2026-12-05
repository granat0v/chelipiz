package net.minecraft.entity.passive;

import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import org.jspecify.annotations.Nullable;
import java.util.Set;

public class StriderEntity extends AnimalEntity implements ItemSteerable {
	private static Identifier SUFFOCATING_MODIFIER_ID;
	private static EntityAttributeModifier SUFFOCATING_MODIFIER;
	private static float COLD_SADDLED_SPEED;
	private static float DEFAULT_SADDLED_SPEED;
	private static TrackedData<Integer> BOOST_TIME;
	private static TrackedData<Boolean> COLD;
	private SaddledComponent saddledComponent;
	private TemptGoal temptGoal;
	public StriderEntity(EntityType<? extends StriderEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<StriderEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean canUseSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected boolean canDispenserEquipSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public void setCold(boolean cold) { throw new UnsupportedOperationException(); }
	public boolean isCold() { throw new UnsupportedOperationException(); }
	public boolean canWalkOnFluid(FluidState state) { throw new UnsupportedOperationException(); }
	protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public LivingEntity getControllingPassenger() { throw new UnsupportedOperationException(); }
	public Vec3d updatePassengerForDismount(LivingEntity passenger) { throw new UnsupportedOperationException(); }
	protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected float getSaddledSpeed(PlayerEntity controllingPlayer) { throw new UnsupportedOperationException(); }
	protected float calculateNextStepSoundDistance() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean consumeOnAStickItem() { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean isBeingTempted() { throw new UnsupportedOperationException(); }
	protected boolean movesIndependently() { throw new UnsupportedOperationException(); }
	private void updateFloating() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createStriderAttributes() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected boolean canAddPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	public boolean hurtByWater() { throw new UnsupportedOperationException(); }
	public boolean isOnFire() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public StriderEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	private EntityData initializeRider(ServerWorldAccess world, LocalDifficulty difficulty, MobEntity rider, EntityData entityData) { throw new UnsupportedOperationException(); }
	static class GoBackToLavaGoal extends MoveToTargetPosGoal {
		private StriderEntity strider;
		public GoBackToLavaGoal(StriderEntity strider, double speed) { throw new UnsupportedOperationException(); }
		public BlockPos getTargetPos() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldResetPath() { throw new UnsupportedOperationException(); }
		protected boolean isTargetPos(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public GoBackToLavaGoal() {}
	}
	static class Navigation extends MobNavigation {
		public Navigation(StriderEntity entity, World world) { throw new UnsupportedOperationException(); }
		protected PathNodeNavigator createPathNodeNavigator(int range) { throw new UnsupportedOperationException(); }
		protected boolean canWalkOnPath(PathNodeType pathType) { throw new UnsupportedOperationException(); }
		public boolean isValidPosition(BlockPos pos) { throw new UnsupportedOperationException(); }
		public Navigation() {}
	}
	public StriderEntity() {}
}
