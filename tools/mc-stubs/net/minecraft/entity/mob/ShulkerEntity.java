package net.minecraft.entity.mob;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.control.BodyControl;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.GolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ShulkerBulletEntity;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.*;
import net.minecraft.world.Difficulty;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.Optional;

public class ShulkerEntity extends GolemEntity implements Monster {
	private static Identifier COVERED_ARMOR_MODIFIER_ID;
	private static EntityAttributeModifier COVERED_ARMOR_BONUS;
	protected static TrackedData<Direction> ATTACHED_FACE;
	protected static TrackedData<Byte> PEEK_AMOUNT;
	protected static TrackedData<Byte> COLOR;
	private static int LOOK_RANGE;
	private static byte NO_COLOR;
	private static int ATTACK_RANGE;
	private static double ATTACK_RANGE_SQUARED;
	private static int TARGET_RANGE;
	private static int TARGET_PRIORITY;
	private static float OPEN_SPEED;
	private static Direction DEFAULT_ATTACHED_FACE;
	private static int TELEPORT_LERP_TICKS;
	private static int TELEPORT_ATTEMPTS;
	private static int TELEPORT_RANDOM_RANGE;
	private static double SPAWN_DENSITY_RADIUS;
	private static int MAX_SHULKER_DENSITY;
	static Vector3f SOUTH_VECTOR;
	private float lastOpenProgress;
	private float openProgress;
	private BlockPos lastAttachedBlock;
	private int teleportLerpTimer;
	public ShulkerEntity(EntityType<? extends ShulkerEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	public void playAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createShulkerAttributes() { throw new UnsupportedOperationException(); }
	protected BodyControl createBodyControl() { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void tryAttachOrTeleport() { throw new UnsupportedOperationException(); }
	protected Box calculateDefaultBoundingBox(Vec3d pos) { throw new UnsupportedOperationException(); }
	private static float getExtraLength(float openProgress) { throw new UnsupportedOperationException(); }
	private boolean tickOpenProgress() { throw new UnsupportedOperationException(); }
	private void moveEntities() { throw new UnsupportedOperationException(); }
	public static Box calculateBoundingBox(float scale, Direction facing, float extraLength, Vec3d pos) { throw new UnsupportedOperationException(); }
	public static Box calculateBoundingBox(float scale, Direction facing, float lastExtraLength, float extraLength, Vec3d pos) { throw new UnsupportedOperationException(); }
	public boolean startRiding(Entity entity, boolean force, boolean emitEvent) { throw new UnsupportedOperationException(); }
	public void stopRiding() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public void move(MovementType type, Vec3d movement) { throw new UnsupportedOperationException(); }
	public Vec3d getVelocity() { throw new UnsupportedOperationException(); }
	public void setVelocity(Vec3d velocity) { throw new UnsupportedOperationException(); }
	public void setPosition(double x, double y, double z) { throw new UnsupportedOperationException(); }
	protected Direction findAttachSide(BlockPos pos) { throw new UnsupportedOperationException(); }
	boolean canStay(BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	private boolean isInvalidPosition(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean tryTeleport() { throw new UnsupportedOperationException(); }
	public PositionInterpolator getInterpolator() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	private boolean isClosed() { throw new UnsupportedOperationException(); }
	private void spawnNewShulker() { throw new UnsupportedOperationException(); }
	public boolean isCollidable(Entity entity) { throw new UnsupportedOperationException(); }
	public Direction getAttachedFace() { throw new UnsupportedOperationException(); }
	private void setAttachedFace(Direction face) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	private int getPeekAmount() { throw new UnsupportedOperationException(); }
	void setPeekAmount(int peekAmount) { throw new UnsupportedOperationException(); }
	public float getOpenProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public int getMaxLookPitchChange() { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	public void pushAwayFrom(Entity entity) { throw new UnsupportedOperationException(); }
	public Vec3d getRenderPositionOffset(float tickProgress) { throw new UnsupportedOperationException(); }
	protected float clampScale(float scale) { throw new UnsupportedOperationException(); }
	private void setColor(Optional<DyeColor> color) { throw new UnsupportedOperationException(); }
	public Optional<DyeColor> getColorOptional() { throw new UnsupportedOperationException(); }
	public DyeColor getColor() { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	class PeekGoal extends Goal {
		private int counter;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	class ShootBulletGoal extends Goal {
		private int counter;
		public ShootBulletGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	static class ShulkerBodyControl extends BodyControl {
		public ShulkerBodyControl(MobEntity mobEntity) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public ShulkerBodyControl() {}
	}
	class ShulkerLookControl extends LookControl {
		public ShulkerLookControl(MobEntity entity) { throw new UnsupportedOperationException(); }
		protected void clampHeadYaw() { throw new UnsupportedOperationException(); }
		protected Optional<Float> getTargetYaw() { throw new UnsupportedOperationException(); }
		protected Optional<Float> getTargetPitch() { throw new UnsupportedOperationException(); }
		public ShulkerLookControl() {}
	}
	static class TargetOtherTeamGoal extends ActiveTargetGoal<LivingEntity> {
		public TargetOtherTeamGoal(ShulkerEntity shulker) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		protected Box getSearchBox(double distance) { throw new UnsupportedOperationException(); }
		public TargetOtherTeamGoal() {}
	}
	class TargetPlayerGoal extends ActiveTargetGoal<PlayerEntity> {
		public TargetPlayerGoal(ShulkerEntity shulker) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		protected Box getSearchBox(double distance) { throw new UnsupportedOperationException(); }
		public TargetPlayerGoal() {}
	}
	public ShulkerEntity() {}
}
