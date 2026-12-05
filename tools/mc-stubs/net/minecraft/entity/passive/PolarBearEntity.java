package net.minecraft.entity.passive;

import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.biome.Biome;
import org.jspecify.annotations.Nullable;

public class PolarBearEntity extends AnimalEntity implements Angerable {
	private static TrackedData<Boolean> WARNING;
	private static float DEFAULT_ATTACK_DAMAGE;
	private static float WARNING_ANIMATION_MAX;
	private static int WARNING_SOUND_COOLDOWN_TICKS;
	private static int WARNING_ATTACK_COOLDOWN_THRESHOLD;
	private static UniformIntProvider ANGER_TIME_RANGE;
	private float lastWarningAnimationProgress;
	private float warningAnimationProgress;
	private int warningSoundCooldown;
	private long angerEndTime;
	private LazyEntityReference<LivingEntity> angryAt;
	public PolarBearEntity(EntityType<? extends PolarBearEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createPolarBearAttributes() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<PolarBearEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void chooseRandomAngerTime() { throw new UnsupportedOperationException(); }
	public void setAngerEndTime(long angerEndTime) { throw new UnsupportedOperationException(); }
	public long getAngerEndTime() { throw new UnsupportedOperationException(); }
	public void setAngryAt(LazyEntityReference<LivingEntity> angryAt) { throw new UnsupportedOperationException(); }
	public LazyEntityReference<LivingEntity> getAngryAt() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void playWarningSound() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public boolean isWarning() { throw new UnsupportedOperationException(); }
	public void setWarning(boolean warning) { throw new UnsupportedOperationException(); }
	public float getWarningAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	protected float getBaseWaterMovementSpeedMultiplier() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	class AttackGoal extends MeleeAttackGoal {
		public AttackGoal() { throw new UnsupportedOperationException(); }
		protected void attack(LivingEntity target) { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
	}
	class PolarBearRevengeGoal extends RevengeGoal {
		public PolarBearRevengeGoal() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		protected void setMobEntityTarget(MobEntity mob, LivingEntity target) { throw new UnsupportedOperationException(); }
	}
	class ProtectBabiesGoal extends ActiveTargetGoal<PlayerEntity> {
		public ProtectBabiesGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		protected double getFollowRange() { throw new UnsupportedOperationException(); }
	}
	public PolarBearEntity() {}
}
