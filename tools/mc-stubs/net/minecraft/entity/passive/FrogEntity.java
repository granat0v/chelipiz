package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.control.AquaticMoveControl;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.pathing.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.spawn.SpawnContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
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
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;

public class FrogEntity extends AnimalEntity {
	protected static ImmutableList<SensorType<? extends Sensor<? super FrogEntity>>> SENSORS;
	protected static ImmutableList<MemoryModuleType<?>> MEMORY_MODULES;
	private static TrackedData<RegistryEntry<FrogVariant>> VARIANT;
	private static TrackedData<OptionalInt> TARGET;
	private static int MAX_HEAD_ROTATION;
	private static RegistryKey<FrogVariant> DEFAULT_VARIANT_KEY;
	public AnimationState longJumpingAnimationState;
	public AnimationState croakingAnimationState;
	public AnimationState usingTongueAnimationState;
	public AnimationState idlingInWaterAnimationState;
	public FrogEntity(EntityType<? extends AnimalEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected Brain.Profile<FrogEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<FrogEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void clearFrogTarget() { throw new UnsupportedOperationException(); }
	public Optional<Entity> getFrogTarget() { throw new UnsupportedOperationException(); }
	public void setFrogTarget(Entity entity) { throw new UnsupportedOperationException(); }
	public int getMaxLookYawChange() { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	public RegistryEntry<FrogVariant> getVariant() { throw new UnsupportedOperationException(); }
	private void setVariant(RegistryEntry<FrogVariant> variant) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	protected void updateLimbs(float posDelta) { throw new UnsupportedOperationException(); }
	public void playEatSound() { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public boolean isBaby() { throw new UnsupportedOperationException(); }
	public void setBaby(boolean baby) { throw new UnsupportedOperationException(); }
	public void breed(ServerWorld world, AnimalEntity other) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createFrogAttributes() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isPushedByFluids() { throw new UnsupportedOperationException(); }
	protected int computeFallDamage(double fallDistance, float damagePerDistance) { throw new UnsupportedOperationException(); }
	protected void travelInWater(Vec3d movementInput, double gravity, boolean falling, double y) { throw new UnsupportedOperationException(); }
	public static boolean isValidFrogFood(LivingEntity entity) { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	public LivingEntity getTarget() { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<? extends AnimalEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	class FrogLookControl extends LookControl {
		public FrogLookControl(MobEntity entity) { throw new UnsupportedOperationException(); }
		protected boolean shouldStayHorizontal() { throw new UnsupportedOperationException(); }
		public FrogLookControl() {}
	}
	static class FrogSwimNavigation extends AmphibiousSwimNavigation {
		public FrogSwimNavigation(FrogEntity frog, World world) { throw new UnsupportedOperationException(); }
		public boolean canJumpToNext(PathNodeType nodeType) { throw new UnsupportedOperationException(); }
		protected PathNodeNavigator createPathNodeNavigator(int range) { throw new UnsupportedOperationException(); }
		public FrogSwimNavigation() {}
	}
	static class FrogSwimPathNodeMaker extends AmphibiousPathNodeMaker {
		private BlockPos.Mutable pos;
		public FrogSwimPathNodeMaker(boolean bl) { throw new UnsupportedOperationException(); }
		public PathNode getStart() { throw new UnsupportedOperationException(); }
		public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) { throw new UnsupportedOperationException(); }
		public FrogSwimPathNodeMaker() {}
	}
	public FrogEntity() {}
}
