package net.minecraft.entity.passive;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.TurtleEggBlock;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.AmphibiousSwimNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTables;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;

public class TurtleEntity extends AnimalEntity {
	private static TrackedData<Boolean> HAS_EGG;
	private static TrackedData<Boolean> DIGGING_SAND;
	private static float BABY_SCALE;
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	private static boolean DEFAULT_HAS_EGG;
	public int sandDiggingCounter;
	public static TargetPredicate.EntityPredicate BABY_TURTLE_ON_LAND_FILTER;
	public BlockPos homePos;
	public BlockPos travelPos;
	public boolean landBound;
	public TurtleEntity(EntityType<? extends TurtleEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public void setHomePos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean hasEgg() { throw new UnsupportedOperationException(); }
	void setHasEgg(boolean hasEgg) { throw new UnsupportedOperationException(); }
	public boolean isDiggingSand() { throw new UnsupportedOperationException(); }
	void setDiggingSand(boolean diggingSand) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<TurtleEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createTurtleAttributes() { throw new UnsupportedOperationException(); }
	public boolean isPushedByFluids() { throw new UnsupportedOperationException(); }
	public int getMinAmbientSoundDelay() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected void playSwimSound(float volume) { throw new UnsupportedOperationException(); }
	protected SoundEvent getSwimSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canEat() { throw new UnsupportedOperationException(); }
	protected float calculateNextStepSoundDistance() { throw new UnsupportedOperationException(); }
	public float getScaleFactor() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void onGrowUp() { throw new UnsupportedOperationException(); }
	protected void travelInWater(Vec3d movementInput, double gravity, boolean falling, double y) { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	public void onStruckByLightning(ServerWorld world, LightningEntity lightning) { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	static class GoHomeGoal extends Goal {
		private TurtleEntity turtle;
		private double speed;
		private boolean noPath;
		private int homeReachingTryTicks;
		private static int MAX_TRY_TICKS;
		public GoHomeGoal(TurtleEntity turtle, double speed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public GoHomeGoal() {}
	}
	static class LayEggGoal extends MoveToTargetPosGoal {
		private TurtleEntity turtle;
		public LayEggGoal(TurtleEntity turtle, double speed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		protected boolean isTargetPos(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public LayEggGoal() {}
	}
	static class MateGoal extends AnimalMateGoal {
		private TurtleEntity turtle;
		public MateGoal(TurtleEntity turtle, double speed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		protected void breed() { throw new UnsupportedOperationException(); }
		public MateGoal() {}
	}
	static class TravelGoal extends Goal {
		private TurtleEntity turtle;
		private double speed;
		private boolean noPath;
		public TravelGoal(TurtleEntity turtle, double speed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public TravelGoal() {}
	}
	static class TurtleEscapeDangerGoal extends EscapeDangerGoal {
		public TurtleEscapeDangerGoal(TurtleEntity turtle, double speed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public TurtleEscapeDangerGoal() {}
	}
	static class TurtleMoveControl extends MoveControl {
		private TurtleEntity turtle;
		public TurtleMoveControl(TurtleEntity turtle) { throw new UnsupportedOperationException(); }
		private void updateVelocity() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public TurtleMoveControl() {}
	}
	static class TurtleSwimNavigation extends AmphibiousSwimNavigation {
		public TurtleSwimNavigation(TurtleEntity owner, World world) { throw new UnsupportedOperationException(); }
		public boolean isValidPosition(BlockPos pos) { throw new UnsupportedOperationException(); }
		public TurtleSwimNavigation() {}
	}
	static class WanderInWaterGoal extends MoveToTargetPosGoal {
		private static int MAX_WANDER_TRYING_TIME;
		private TurtleEntity turtle;
		public WanderInWaterGoal(TurtleEntity turtle, double speed) { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldResetPath() { throw new UnsupportedOperationException(); }
		protected boolean isTargetPos(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public WanderInWaterGoal() {}
	}
	static class WanderOnLandGoal extends WanderAroundGoal {
		private TurtleEntity turtle;
		public WanderOnLandGoal(TurtleEntity turtle, double speed, int chance) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public WanderOnLandGoal() {}
	}
	public TurtleEntity() {}
}
