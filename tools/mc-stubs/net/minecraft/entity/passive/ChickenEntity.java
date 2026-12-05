package net.minecraft.entity.passive;

import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.spawn.SpawnContext;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTables;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.LazyRegistryEntryReference;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class ChickenEntity extends AnimalEntity {
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	private static TrackedData<RegistryEntry<ChickenVariant>> VARIANT;
	private static int EGG_LAY_MIN_TICKS;
	private static int EGG_LAY_RANDOM_TICKS;
	private static int JOCKEY_EXPERIENCE;
	public float flapProgress;
	public float maxWingDeviation;
	public float lastMaxWingDeviation;
	public float lastFlapProgress;
	public float flapSpeed;
	private float wingFlapSpeedThreshold;
	public int eggLayTime;
	public boolean hasJockey;
	public ChickenEntity(EntityType<? extends ChickenEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createChickenAttributes() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected boolean isFlappingWings() { throw new UnsupportedOperationException(); }
	protected void addFlapEffects() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public ChickenEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected int getExperienceToDrop(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void setVariant(RegistryEntry<ChickenVariant> variant) { throw new UnsupportedOperationException(); }
	public RegistryEntry<ChickenVariant> getVariant() { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater positionUpdater) { throw new UnsupportedOperationException(); }
	public boolean hasJockey() { throw new UnsupportedOperationException(); }
	public void setHasJockey(boolean hasJockey) { throw new UnsupportedOperationException(); }
	public ChickenEntity() {}
}
