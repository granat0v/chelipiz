package net.minecraft.entity.mob;

import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.control.BodyControl;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;

public class PhantomEntity extends MobEntity implements Monster {
	public static float WING_FLAP_ANGULAR_VELOCITY;
	public static int WING_FLAP_TICKS;
	private static int CAT_CHECK_INTERVAL;
	private static TrackedData<Integer> SIZE;
	public Vec3d targetPosition;
	public BlockPos circlingCenter;
	public PhantomEntity.PhantomMovementType movementType;
	public PhantomEntity(EntityType<? extends PhantomEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public boolean isFlappingWings() { throw new UnsupportedOperationException(); }
	protected BodyControl createBodyControl() { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void setPhantomSize(int size) { throw new UnsupportedOperationException(); }
	private void onSizeChanged() { throw new UnsupportedOperationException(); }
	public int getPhantomSize() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public int getWingFlapTickOffset() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	public boolean isClimbing() { throw new UnsupportedOperationException(); }
	public void travel(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	public boolean canTarget(EntityType<?> type) { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	boolean testTargetPredicate(ServerWorld world, LivingEntity target, TargetPredicate predicate) { throw new UnsupportedOperationException(); }
	class CircleMovementGoal extends PhantomEntity.MovementGoal {
		private float angle;
		private float radius;
		private float yOffset;
		private float circlingDirection;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private void adjustDirection() { throw new UnsupportedOperationException(); }
	}
	class FindTargetGoal extends Goal {
		private static double PLAYER_DETECTION_RANGE;
		private static TargetPredicate PLAYERS_IN_RANGE_PREDICATE;
		private int delay;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	}
	abstract class MovementGoal extends Goal {
		public MovementGoal() { throw new UnsupportedOperationException(); }
		protected boolean isNearTarget() { throw new UnsupportedOperationException(); }
	}
	class PhantomBodyControl extends BodyControl {
		public PhantomBodyControl(MobEntity entity) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public PhantomBodyControl() {}
	}
	static class PhantomLookControl extends LookControl {
		public PhantomLookControl(MobEntity mobEntity) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public PhantomLookControl() {}
	}
	class PhantomMoveControl extends MoveControl {
		private float targetSpeed;
		public PhantomMoveControl(MobEntity owner) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public PhantomMoveControl() {}
	}
	enum PhantomMovementType {
		CIRCLE, SWOOP;
	}
	class StartAttackGoal extends Goal {
		private int cooldown;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private void startSwoop() { throw new UnsupportedOperationException(); }
	}
	class SwoopMovementGoal extends PhantomEntity.MovementGoal {
		private boolean catsNearby;
		private int nextCatCheckAge;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	public PhantomEntity() {}
}
