package net.minecraft.entity.passive;

import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.AbstractSkeletonEntity;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.GhastEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.spawn.SpawnContext;
import net.minecraft.item.DyeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class WolfEntity extends TameableEntity implements Angerable {
	private static TrackedData<Boolean> BEGGING;
	private static TrackedData<Integer> COLLAR_COLOR;
	private static TrackedData<Long> ANGER_END_TIME;
	private static TrackedData<RegistryEntry<WolfVariant>> VARIANT;
	private static TrackedData<RegistryEntry<WolfSoundVariant>> SOUND_VARIANT;
	public static TargetPredicate.EntityPredicate FOLLOW_TAMED_PREDICATE;
	private static float WILD_MAX_HEALTH;
	private static float TAMED_MAX_HEALTH;
	private static float ARMOR_REPAIR_FRACTION;
	public static float TAIL_ANGLE;
	private static DyeColor DEFAULT_COLLAR_COLOR;
	private static UniformIntProvider ANGER_TIME_RANGE;
	private float begAnimationProgress;
	private float lastBegAnimationProgress;
	private boolean furWet;
	private boolean canShakeWaterOff;
	private float shakeProgress;
	private float lastShakeProgress;
	private LazyEntityReference<LivingEntity> angryAt;
	public WolfEntity(EntityType<? extends WolfEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public Identifier getTextureId() { throw new UnsupportedOperationException(); }
	private RegistryEntry<WolfVariant> getVariant() { throw new UnsupportedOperationException(); }
	private void setVariant(RegistryEntry<WolfVariant> variant) { throw new UnsupportedOperationException(); }
	private RegistryEntry<WolfSoundVariant> getSoundVariant() { throw new UnsupportedOperationException(); }
	private void setSoundVariant(RegistryEntry<WolfSoundVariant> soundVariant) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createWolfAttributes() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void resetShake() { throw new UnsupportedOperationException(); }
	public void onDeath(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public float getFurWetBrightnessMultiplier(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getShakeProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getBegAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public int getMaxLookPitchChange() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void applyDamage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	private boolean shouldArmorAbsorbDamage(DamageSource source) { throw new UnsupportedOperationException(); }
	protected void updateAttributesForTamed() { throw new UnsupportedOperationException(); }
	public void damageArmor(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean canRemoveSaddle(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	private void tryTame(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public float getTailAngle() { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getLimitPerChunk() { throw new UnsupportedOperationException(); }
	public long getAngerEndTime() { throw new UnsupportedOperationException(); }
	public void setAngerEndTime(long angerEndTime) { throw new UnsupportedOperationException(); }
	public void chooseRandomAngerTime() { throw new UnsupportedOperationException(); }
	public LazyEntityReference<LivingEntity> getAngryAt() { throw new UnsupportedOperationException(); }
	public void setAngryAt(LazyEntityReference<LivingEntity> angryAt) { throw new UnsupportedOperationException(); }
	public DyeColor getCollarColor() { throw new UnsupportedOperationException(); }
	private void setCollarColor(DyeColor color) { throw new UnsupportedOperationException(); }
	public WolfEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public void setBegging(boolean begging) { throw new UnsupportedOperationException(); }
	public boolean canBreedWith(AnimalEntity other) { throw new UnsupportedOperationException(); }
	public boolean isBegging() { throw new UnsupportedOperationException(); }
	public boolean canAttackWithOwner(LivingEntity target, LivingEntity owner) { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<WolfEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	class AvoidLlamaGoal<T> extends FleeEntityGoal<T> {
		private WolfEntity wolf;
		public AvoidLlamaGoal(WolfEntity wolf, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		private boolean isScaredOf(LlamaEntity llama) { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public AvoidLlamaGoal() {}
	}
	public static class WolfData extends PassiveEntity.PassiveData {
		public RegistryEntry<WolfVariant> variant;
		public WolfData(RegistryEntry<WolfVariant> variant) { throw new UnsupportedOperationException(); }
		public WolfData() {}
	}
	public WolfEntity() {}
}
