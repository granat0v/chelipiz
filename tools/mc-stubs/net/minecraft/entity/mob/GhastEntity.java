package net.minecraft.entity.mob;

import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.function.BooleanSupplier;

public class GhastEntity extends MobEntity implements Monster {
	private static TrackedData<Boolean> SHOOTING;
	private static byte DEFAULT_FIREBALL_STRENGTH;
	private int fireballStrength;
	public GhastEntity(EntityType<? extends GhastEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public boolean isShooting() { throw new UnsupportedOperationException(); }
	public void setShooting(boolean shooting) { throw new UnsupportedOperationException(); }
	public int getFireballStrength() { throw new UnsupportedOperationException(); }
	private static boolean isFireballFromPlayer(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean isInvulnerableTo(ServerWorld world, DamageSource source) { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	public boolean isClimbing() { throw new UnsupportedOperationException(); }
	public void travel(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createGhastAttributes() { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<GhastEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public int getLimitPerChunk() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean hasQuadLeashAttachmentPoints() { throw new UnsupportedOperationException(); }
	public double getElasticLeashDistance() { throw new UnsupportedOperationException(); }
	public double getLeashSnappingDistance() { throw new UnsupportedOperationException(); }
	public static void updateYaw(MobEntity ghast) { throw new UnsupportedOperationException(); }
	public static class FlyRandomlyGoal extends Goal {
		private static int MAX_RANDOM_ATTEMPTS;
		private MobEntity ghast;
		private int blockCheckDistance;
		public FlyRandomlyGoal(MobEntity ghast) { throw new UnsupportedOperationException(); }
		public FlyRandomlyGoal(MobEntity ghast, int blockCheckDistance) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public static Vec3d locateTarget(MobEntity ghast, int blockCheckDistance) { throw new UnsupportedOperationException(); }
		private static boolean isTargetValid(World world, Vec3d pos, int blockCheckDistance) { throw new UnsupportedOperationException(); }
		private static Vec3d addRandom(Vec3d pos, Random random) { throw new UnsupportedOperationException(); }
		private static Vec3d getTargetPos(MobEntity ghast, Vec3d pos, Random random) { throw new UnsupportedOperationException(); }
		public FlyRandomlyGoal() {}
	}
	public static class GhastMoveControl extends MoveControl {
		private MobEntity ghast;
		private int collisionCheckCooldown;
		private boolean happy;
		private BooleanSupplier shouldStayStill;
		public GhastMoveControl(MobEntity ghast, boolean happy, BooleanSupplier shouldStayStill) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private boolean willCollide(Vec3d movement) { throw new UnsupportedOperationException(); }
		private boolean canPassThrough(BlockView world, Vec3d oldPos, Vec3d newPos, BlockPos blockPos, boolean waterAllowed, boolean lavaAllowed) { throw new UnsupportedOperationException(); }
		public GhastMoveControl() {}
	}
	public static class LookAtTargetGoal extends Goal {
		private MobEntity ghast;
		public LookAtTargetGoal(MobEntity ghast) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public LookAtTargetGoal() {}
	}
	static class ShootFireballGoal extends Goal {
		private GhastEntity ghast;
		public int cooldown;
		public ShootFireballGoal(GhastEntity ghast) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public ShootFireballGoal() {}
	}
	public GhastEntity() {}
}
