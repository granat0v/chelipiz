package net.minecraft.entity.mob;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.conversion.EntityConversionContext;
import net.minecraft.entity.conversion.EntityConversionType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class SlimeEntity extends MobEntity implements Monster {
	private static TrackedData<Integer> SLIME_SIZE;
	public static int MIN_SIZE;
	public static int MAX_SIZE;
	public static int DEFAULT_SIZE;
	public float targetStretch;
	public float stretch;
	public float lastStretch;
	private boolean onGroundLastTick;
	public SlimeEntity(EntityType<? extends SlimeEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void setSize(int size, boolean heal) { throw new UnsupportedOperationException(); }
	public int getSize() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean isSmall() { throw new UnsupportedOperationException(); }
	protected ParticleEffect getParticles() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void updateStretch() { throw new UnsupportedOperationException(); }
	protected int getTicksUntilNextJump() { throw new UnsupportedOperationException(); }
	public void calculateDimensions() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public EntityType<? extends SlimeEntity> getType() { throw new UnsupportedOperationException(); }
	public void remove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public void pushAwayFrom(Entity entity) { throw new UnsupportedOperationException(); }
	public void onPlayerCollision(PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected void damage(LivingEntity target) { throw new UnsupportedOperationException(); }
	protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) { throw new UnsupportedOperationException(); }
	protected boolean canAttack() { throw new UnsupportedOperationException(); }
	protected float getDamageAmount() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSquishSound() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<SlimeEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	public int getMaxLookPitchChange() { throw new UnsupportedOperationException(); }
	protected boolean makesJumpSound() { throw new UnsupportedOperationException(); }
	public void jump() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	float getJumpSoundPitch() { throw new UnsupportedOperationException(); }
	protected SoundEvent getJumpSound() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	static class FaceTowardTargetGoal extends Goal {
		private SlimeEntity slime;
		private int ticksLeft;
		public FaceTowardTargetGoal(SlimeEntity slime) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public FaceTowardTargetGoal() {}
	}
	static class MoveGoal extends Goal {
		private SlimeEntity slime;
		public MoveGoal(SlimeEntity slime) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public MoveGoal() {}
	}
	static class RandomLookGoal extends Goal {
		private SlimeEntity slime;
		private float targetYaw;
		private int timer;
		public RandomLookGoal(SlimeEntity slime) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public RandomLookGoal() {}
	}
	static class SlimeMoveControl extends MoveControl {
		private float targetYaw;
		private int ticksUntilJump;
		private SlimeEntity slime;
		private boolean jumpOften;
		public SlimeMoveControl(SlimeEntity slime) { throw new UnsupportedOperationException(); }
		public void look(float targetYaw, boolean jumpOften) { throw new UnsupportedOperationException(); }
		public void move(double speed) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public SlimeMoveControl() {}
	}
	static class SwimmingGoal extends Goal {
		private SlimeEntity slime;
		public SwimmingGoal(SlimeEntity slime) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public SwimmingGoal() {}
	}
	public SlimeEntity() {}
}
