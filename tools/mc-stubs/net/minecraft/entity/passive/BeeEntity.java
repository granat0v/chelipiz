package net.minecraft.entity.passive;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import net.minecraft.block.*;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.AboveGroundTargeting;
import net.minecraft.entity.ai.NoPenaltySolidTargeting;
import net.minecraft.entity.ai.NoWaterTargeting;
import net.minecraft.entity.ai.control.FlightMoveControl;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.PointOfInterestTypeTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.DebugTrackable;
import net.minecraft.world.debug.data.BeeDebugData;
import net.minecraft.world.poi.PointOfInterest;
import net.minecraft.world.poi.PointOfInterestStorage;
import org.jspecify.annotations.Nullable;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class BeeEntity extends AnimalEntity implements Angerable, Flutterer {
	public static float WING_FLAP_FREQUENCY;
	public static int WING_FLAP_TICKS;
	private static TrackedData<Byte> BEE_FLAGS;
	private static TrackedData<Long> ANGER_END_TIME;
	private static int NEAR_TARGET_FLAG;
	private static int HAS_STUNG_FLAG;
	private static int HAS_NECTAR_FLAG;
	private static int MAX_LIFETIME_AFTER_STINGING;
	private static int FLOWER_NAVIGATION_START_TICKS;
	private static int POLLINATION_FAIL_TICKS;
	private static int MIN_CROPS_TO_GROW;
	private static int MAX_POLLINATED_CROPS;
	private static int NORMAL_DIFFICULTY_STING_POISON_DURATION;
	private static int HARD_DIFFICULTY_STING_POISON_DURATION;
	private static int TOO_FAR_DISTANCE;
	private static int HIVE_SEARCH_RANGE;
	private static int MAX_HIVE_SEARCH_DISTANCE;
	private static int HIVE_RETURN_DISTANCE;
	private static int MIN_HIVE_RETURN_DISTANCE;
	private static int POLLINATE_TICKS_MIN;
	public static String CROPS_GROWN_SINCE_POLLINATION_KEY;
	public static String CANNOT_ENTER_HIVE_TICKS_KEY;
	public static String TICKS_SINCE_POLLINATION_KEY;
	public static String HAS_STUNG_KEY;
	public static String HAS_NECTAR_KEY;
	public static String FLOWER_POS_KEY;
	public static String HIVE_POS_KEY;
	public static boolean DEFAULT_HAS_NECTAR;
	private static boolean DEFAULT_HAS_STUNG;
	private static int DEFAULT_TICKS_SINCE_POLLINATION;
	private static int DEFAULT_CANNOT_ENTER_HIVE_TICKS;
	private static int DEFAULT_CROPS_GROWN_SINCE_POLLINATION;
	private static UniformIntProvider ANGER_TIME_RANGE;
	private LazyEntityReference<LivingEntity> angryAt;
	private float currentPitch;
	private float lastPitch;
	private int ticksSinceSting;
	public int ticksSincePollination;
	private int cannotEnterHiveTicks;
	private int cropsGrownSincePollination;
	private static int MAX_TICKS_TO_FIND_HIVE;
	public int ticksLeftToFindHive;
	private static int MAX_TICKS_UNTIL_POLLINATE;
	private static int MIN_TICKS_UNTIL_POLLINATE;
	private static int MAX_TICKS_UNTIL_POLLINATE_INIT;
	public int ticksUntilCanPollinate;
	public BlockPos flowerPos;
	public BlockPos hivePos;
	public BeeEntity.PollinateGoal pollinateGoal;
	public BeeEntity.MoveToHiveGoal moveToHiveGoal;
	private BeeEntity.MoveToFlowerGoal moveToFlowerGoal;
	private int ticksInsideWater;
	public BeeEntity(EntityType<? extends BeeEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void addParticle(World world, double lastX, double x, double lastZ, double z, double y, ParticleEffect effect) { throw new UnsupportedOperationException(); }
	void startMovingTo(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPos getFlowerPos() { throw new UnsupportedOperationException(); }
	public boolean hasFlower() { throw new UnsupportedOperationException(); }
	public void setFlowerPos(BlockPos flowerPos) { throw new UnsupportedOperationException(); }
	public int getMoveGoalTicks() { throw new UnsupportedOperationException(); }
	public List<BlockPos> getPossibleHives() { throw new UnsupportedOperationException(); }
	private boolean failedPollinatingTooLong() { throw new UnsupportedOperationException(); }
	void clearHivePos() { throw new UnsupportedOperationException(); }
	void clearFlowerPos() { throw new UnsupportedOperationException(); }
	boolean canEnterHive() { throw new UnsupportedOperationException(); }
	public void setCannotEnterHiveTicks(int cannotEnterHiveTicks) { throw new UnsupportedOperationException(); }
	public float getBodyPitch(float tickProgress) { throw new UnsupportedOperationException(); }
	private void updateBodyPitch() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void resetPollinationTicks() { throw new UnsupportedOperationException(); }
	private boolean isHiveNearFire() { throw new UnsupportedOperationException(); }
	public long getAngerEndTime() { throw new UnsupportedOperationException(); }
	public void setAngerEndTime(long angerEndTime) { throw new UnsupportedOperationException(); }
	public LazyEntityReference<LivingEntity> getAngryAt() { throw new UnsupportedOperationException(); }
	public void setAngryAt(LazyEntityReference<LivingEntity> angryAt) { throw new UnsupportedOperationException(); }
	public void chooseRandomAngerTime() { throw new UnsupportedOperationException(); }
	private boolean doesHiveHaveSpace(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean hasHivePos() { throw new UnsupportedOperationException(); }
	public BlockPos getHivePos() { throw new UnsupportedOperationException(); }
	public GoalSelector getGoalSelector() { throw new UnsupportedOperationException(); }
	int getCropsGrownSincePollination() { throw new UnsupportedOperationException(); }
	private void resetCropCounter() { throw new UnsupportedOperationException(); }
	void addCropCounter() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	BeehiveBlockEntity getHive() { throw new UnsupportedOperationException(); }
	boolean hasValidHive() { throw new UnsupportedOperationException(); }
	public boolean hasNectar() { throw new UnsupportedOperationException(); }
	void setHasNectar(boolean hasNectar) { throw new UnsupportedOperationException(); }
	public boolean hasStung() { throw new UnsupportedOperationException(); }
	private void setHasStung(boolean hasStung) { throw new UnsupportedOperationException(); }
	private boolean isNearTarget() { throw new UnsupportedOperationException(); }
	private void setNearTarget(boolean nearTarget) { throw new UnsupportedOperationException(); }
	boolean isTooFar(BlockPos pos) { throw new UnsupportedOperationException(); }
	private void setBeeFlag(int bit, boolean value) { throw new UnsupportedOperationException(); }
	private boolean getBeeFlag(int location) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createBeeAttributes() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	public BeeEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	public boolean isFlappingWings() { throw new UnsupportedOperationException(); }
	public boolean isInAir() { throw new UnsupportedOperationException(); }
	public void onHoneyDelivered() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void swimUpward(TagKey<Fluid> fluid) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	boolean isWithinDistance(BlockPos pos, int distance) { throw new UnsupportedOperationException(); }
	public void setHivePos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean isAttractive(BlockState state) { throw new UnsupportedOperationException(); }
	public void registerTracking(ServerWorld world, DebugTrackable.Tracker tracker) { throw new UnsupportedOperationException(); }
	class BeeLookControl extends LookControl {
		public BeeLookControl(MobEntity entity) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		protected boolean shouldStayHorizontal() { throw new UnsupportedOperationException(); }
		public BeeLookControl() {}
	}
	class BeeRevengeGoal extends RevengeGoal {
		public BeeRevengeGoal(BeeEntity bee) { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		protected void setMobEntityTarget(MobEntity mob, LivingEntity target) { throw new UnsupportedOperationException(); }
		public BeeRevengeGoal() {}
	}
	class BeeWanderAroundGoal extends Goal {
		public BeeWanderAroundGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		private Vec3d getRandomLocation() { throw new UnsupportedOperationException(); }
		private int getMaxWanderDistance() { throw new UnsupportedOperationException(); }
	}
	class EnterHiveGoal extends BeeEntity.NotAngryGoal {
		public boolean canBeeStart() { throw new UnsupportedOperationException(); }
		public boolean canBeeContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
	}
	class FindHiveGoal extends BeeEntity.NotAngryGoal {
		public boolean canBeeStart() { throw new UnsupportedOperationException(); }
		public boolean canBeeContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		private List<BlockPos> getNearbyFreeHives() { throw new UnsupportedOperationException(); }
	}
	class GrowCropsGoal extends BeeEntity.NotAngryGoal {
		static int GROW_CROPS_INTERVAL;
		public boolean canBeeStart() { throw new UnsupportedOperationException(); }
		public boolean canBeeContinue() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	public class MoveToFlowerGoal extends BeeEntity.NotAngryGoal {
		private static int MAX_FLOWER_NAVIGATION_TICKS;
		public int ticks;
		public MoveToFlowerGoal() { throw new UnsupportedOperationException(); }
		public boolean canBeeStart() { throw new UnsupportedOperationException(); }
		public boolean canBeeContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private boolean shouldMoveToFlower() { throw new UnsupportedOperationException(); }
	}
	public class MoveToHiveGoal extends BeeEntity.NotAngryGoal {
		public static int MAX_HIVE_NAVIGATION_TICKS;
		public int ticks;
		private static int MAX_POSSIBLE_HIVES;
		public List<BlockPos> possibleHives;
		private Path path;
		private static int TICKS_UNTIL_LOST;
		private int ticksUntilLost;
		public MoveToHiveGoal() { throw new UnsupportedOperationException(); }
		public boolean canBeeStart() { throw new UnsupportedOperationException(); }
		public boolean canBeeContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private boolean startMovingToFar(BlockPos pos) { throw new UnsupportedOperationException(); }
		boolean isPossibleHive(BlockPos pos) { throw new UnsupportedOperationException(); }
		private void addPossibleHive(BlockPos pos) { throw new UnsupportedOperationException(); }
		void clearPossibleHives() { throw new UnsupportedOperationException(); }
		private void makeChosenHivePossibleHive() { throw new UnsupportedOperationException(); }
		private boolean isCloseEnough(BlockPos pos) { throw new UnsupportedOperationException(); }
	}
	abstract class NotAngryGoal extends Goal {
		public abstract boolean canBeeStart();
		public abstract boolean canBeeContinue();
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	}
	class PollinateGoal extends BeeEntity.NotAngryGoal {
		private static int POLLINATION_TICKS;
		private static double VERTICAL_STEP;
		private static int FLOWER_SEARCH_RADIUS;
		private static float FLOWER_SEARCH_Y_MIN;
		private static float FLOWER_SEARCH_Y_MAX;
		private static float CHANGE_TARGET_CHANCE;
		private static int MIN_FLOWER_DISTANCE;
		private int pollinationTicks;
		private int lastPollinationTick;
		private boolean running;
		private Vec3d nextTarget;
		private int ticks;
		private static int MAX_POLLINATION_TICKS;
		private Long2LongOpenHashMap unreachableFlowerPosCache;
		public PollinateGoal() { throw new UnsupportedOperationException(); }
		public boolean canBeeStart() { throw new UnsupportedOperationException(); }
		public boolean canBeeContinue() { throw new UnsupportedOperationException(); }
		private boolean completedPollination() { throw new UnsupportedOperationException(); }
		boolean isRunning() { throw new UnsupportedOperationException(); }
		void cancel() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private void moveToNextTarget() { throw new UnsupportedOperationException(); }
		private float getRandomOffset() { throw new UnsupportedOperationException(); }
		private Optional<BlockPos> getFlower() { throw new UnsupportedOperationException(); }
	}
	class StingGoal extends MeleeAttackGoal {
		public StingGoal(PathAwareEntity mob, double speed, boolean pauseWhenMobIdle) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public StingGoal() {}
	}
	static class StingTargetGoal extends ActiveTargetGoal<PlayerEntity> {
		public StingTargetGoal(BeeEntity bee) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		private boolean canSting() { throw new UnsupportedOperationException(); }
		public StingTargetGoal() {}
	}
	class ValidateFlowerGoal extends BeeEntity.NotAngryGoal {
		private int ticksUntilNextValidate;
		private long lastValidateTime;
		public void start() { throw new UnsupportedOperationException(); }
		public boolean canBeeStart() { throw new UnsupportedOperationException(); }
		public boolean canBeeContinue() { throw new UnsupportedOperationException(); }
		private boolean isFlower(BlockPos pos) { throw new UnsupportedOperationException(); }
	}
	class ValidateHiveGoal extends BeeEntity.NotAngryGoal {
		private int ticksUntilNextValidate;
		private long lastValidateTime;
		public void start() { throw new UnsupportedOperationException(); }
		public boolean canBeeStart() { throw new UnsupportedOperationException(); }
		public boolean canBeeContinue() { throw new UnsupportedOperationException(); }
	}
	public BeeEntity() {}
}
