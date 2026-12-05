package net.minecraft.entity.passive;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.*;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class FoxEntity extends AnimalEntity {
	private static TrackedData<Integer> VARIANT;
	private static TrackedData<Byte> FOX_FLAGS;
	private static int SITTING_FLAG;
	public static int CROUCHING_FLAG;
	public static int ROLLING_HEAD_FLAG;
	public static int CHASING_FLAG;
	private static int SLEEPING_FLAG;
	private static int WALKING_FLAG;
	private static int AGGRESSIVE_FLAG;
	private static TrackedData<Optional<LazyEntityReference<LivingEntity>>> OWNER;
	private static TrackedData<Optional<LazyEntityReference<LivingEntity>>> OTHER_TRUSTED;
	static Predicate<ItemEntity> PICKABLE_DROP_FILTER;
	private static Predicate<Entity> JUST_ATTACKED_SOMETHING_FILTER;
	static Predicate<Entity> CHICKEN_AND_RABBIT_FILTER;
	private static Predicate<Entity> NOTICEABLE_PLAYER_FILTER;
	private static int EATING_DURATION;
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	private static Codec<List<LazyEntityReference<LivingEntity>>> TRUSTED_ENTITIES_CODEC;
	private Goal followChickenAndRabbitGoal;
	private Goal followBabyTurtleGoal;
	private Goal followFishGoal;
	private float headRollProgress;
	private float lastHeadRollProgress;
	public float extraRollingHeight;
	public float lastExtraRollingHeight;
	private int eatingTime;
	public FoxEntity(EntityType<? extends FoxEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected boolean isImmobile() { throw new UnsupportedOperationException(); }
	private boolean canEat(ItemStack stack) { throw new UnsupportedOperationException(); }
	private boolean isConsumableFood(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void initEquipment(Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createFoxAttributes() { throw new UnsupportedOperationException(); }
	public FoxEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<FoxEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	private void addTypeSpecificGoals() { throw new UnsupportedOperationException(); }
	protected void playEatSound() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public FoxEntity.Variant getVariant() { throw new UnsupportedOperationException(); }
	private void setVariant(FoxEntity.Variant variant) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	Stream<LazyEntityReference<LivingEntity>> getTrustedEntities() { throw new UnsupportedOperationException(); }
	void trust(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private void trust(LazyEntityReference<LivingEntity> entity) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	private void clearTrusted() { throw new UnsupportedOperationException(); }
	public boolean isSitting() { throw new UnsupportedOperationException(); }
	public void setSitting(boolean sitting) { throw new UnsupportedOperationException(); }
	public boolean isWalking() { throw new UnsupportedOperationException(); }
	void setWalking(boolean walking) { throw new UnsupportedOperationException(); }
	boolean isAggressive() { throw new UnsupportedOperationException(); }
	void setAggressive(boolean aggressive) { throw new UnsupportedOperationException(); }
	public boolean isSleeping() { throw new UnsupportedOperationException(); }
	void setSleeping(boolean sleeping) { throw new UnsupportedOperationException(); }
	private void setFoxFlag(int mask, boolean value) { throw new UnsupportedOperationException(); }
	private boolean getFoxFlag(int bitmask) { throw new UnsupportedOperationException(); }
	protected boolean canDispenserEquipSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean canPickupItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void spit(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void dropItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void loot(ServerWorld world, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void onPlayerSpawnedChild(PlayerEntity player, MobEntity child) { throw new UnsupportedOperationException(); }
	public boolean isChasing() { throw new UnsupportedOperationException(); }
	public void setChasing(boolean chasing) { throw new UnsupportedOperationException(); }
	public boolean isFullyCrouched() { throw new UnsupportedOperationException(); }
	public void setCrouching(boolean crouching) { throw new UnsupportedOperationException(); }
	public boolean isInSneakingPose() { throw new UnsupportedOperationException(); }
	public void setRollingHead(boolean rollingHead) { throw new UnsupportedOperationException(); }
	public boolean isRollingHead() { throw new UnsupportedOperationException(); }
	public float getHeadRoll(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getBodyRotationHeightOffset(float tickProgress) { throw new UnsupportedOperationException(); }
	public void setTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	void stopSleeping() { throw new UnsupportedOperationException(); }
	void stopActions() { throw new UnsupportedOperationException(); }
	boolean wantsToPickupItem() { throw new UnsupportedOperationException(); }
	public void playAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	boolean canTrust(LivingEntity entity) { throw new UnsupportedOperationException(); }
	protected void drop(ServerWorld world, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public static boolean canJumpChase(FoxEntity fox, LivingEntity chasedEntity) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	class AttackGoal extends MeleeAttackGoal {
		public AttackGoal(double speed, boolean pauseWhenIdle) { throw new UnsupportedOperationException(); }
		protected void attack(LivingEntity target) { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public AttackGoal() {}
	}
	class AvoidDaylightGoal extends EscapeSunlightGoal {
		private int timer;
		public AvoidDaylightGoal(double speed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public AvoidDaylightGoal() {}
	}
	abstract class CalmDownGoal extends Goal {
		private TargetPredicate WORRIABLE_ENTITY_PREDICATE;
		protected boolean isAtFavoredLocation() { throw new UnsupportedOperationException(); }
		protected boolean canCalmDown() { throw new UnsupportedOperationException(); }
	}
	class DefendFriendGoal extends ActiveTargetGoal<LivingEntity> {
		private LivingEntity offender;
		private LivingEntity friend;
		private int lastAttackedTime;
		public DefendFriendGoal(Class<LivingEntity> targetEntityClass, boolean checkVisibility, boolean checkCanNavigate, TargetPredicate.EntityPredicate targetPredicate) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public DefendFriendGoal() {}
	}
	class DelayedCalmDownGoal extends FoxEntity.CalmDownGoal {
		private static int MAX_CALM_DOWN_TIME;
		private int timer;
		public DelayedCalmDownGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		private boolean canNotCalmDown() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
	}
	public class EatBerriesGoal extends MoveToTargetPosGoal {
		private static int EATING_TIME;
		protected int timer;
		public EatBerriesGoal(double speed, int range, int maxYDifference) { throw new UnsupportedOperationException(); }
		public double getDesiredDistanceToTarget() { throw new UnsupportedOperationException(); }
		public boolean shouldResetPath() { throw new UnsupportedOperationException(); }
		protected boolean isTargetPos(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		protected void eatBerries() { throw new UnsupportedOperationException(); }
		private void pickGlowBerries(BlockState state) { throw new UnsupportedOperationException(); }
		private void pickSweetBerries(BlockState state) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public EatBerriesGoal() {}
	}
	class EscapeWhenNotAggressiveGoal extends EscapeDangerGoal {
		public EscapeWhenNotAggressiveGoal(double speed) { throw new UnsupportedOperationException(); }
		public boolean isInDanger() { throw new UnsupportedOperationException(); }
		public EscapeWhenNotAggressiveGoal() {}
	}
	static class FollowParentGoal extends net.minecraft.entity.ai.goal.FollowParentGoal {
		private FoxEntity fox;
		public FollowParentGoal(FoxEntity fox, double speed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public FollowParentGoal() {}
	}
	public static class FoxData extends PassiveEntity.PassiveData {
		public FoxEntity.Variant type;
		public FoxData(FoxEntity.Variant type) { throw new UnsupportedOperationException(); }
		public FoxData() {}
	}
	public class FoxLookControl extends LookControl {
		public FoxLookControl() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		protected boolean shouldStayHorizontal() { throw new UnsupportedOperationException(); }
	}
	class FoxMoveControl extends MoveControl {
		public FoxMoveControl() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	class FoxSwimGoal extends SwimGoal {
		public FoxSwimGoal() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
	}
	class GoToVillageGoal extends net.minecraft.entity.ai.goal.GoToVillageGoal {
		public GoToVillageGoal(int unused, int searchRange) { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		private boolean canGoToVillage() { throw new UnsupportedOperationException(); }
		public GoToVillageGoal() {}
	}
	public class JumpChasingGoal extends DiveJumpingGoal {
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public boolean canStop() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	class LookAtEntityGoal extends net.minecraft.entity.ai.goal.LookAtEntityGoal {
		public LookAtEntityGoal(MobEntity fox, Class<? extends LivingEntity> targetType, float range) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public LookAtEntityGoal() {}
	}
	class MateGoal extends AnimalMateGoal {
		public MateGoal(double chance) { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		protected void breed() { throw new UnsupportedOperationException(); }
		public MateGoal() {}
	}
	class MoveToHuntGoal extends Goal {
		public MoveToHuntGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	class PickupItemGoal extends Goal {
		public PickupItemGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
	}
	class SitDownAndLookAroundGoal extends FoxEntity.CalmDownGoal {
		private double lookX;
		private double lookZ;
		private int timer;
		private int counter;
		public SitDownAndLookAroundGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private void chooseNewAngle() { throw new UnsupportedOperationException(); }
	}
	class StopWanderingGoal extends Goal {
		public int timer;
		public StopWanderingGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	public enum Variant implements StringIdentifiable {
		RED, SNOW;
		Variant() {}
		public static FoxEntity.Variant DEFAULT;
		public static StringIdentifiable.EnumCodec<FoxEntity.Variant> CODEC;
		private static IntFunction<FoxEntity.Variant> INDEX_MAPPER;
		public static PacketCodec<ByteBuf, FoxEntity.Variant> PACKET_CODEC;
		private int index;
		private String id;
		Variant(int index, String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public int getIndex() { throw new UnsupportedOperationException(); }
		public static FoxEntity.Variant byIndex(int index) { throw new UnsupportedOperationException(); }
		public static FoxEntity.Variant fromBiome(RegistryEntry<Biome> biome) { throw new UnsupportedOperationException(); }
	}
	public class WorriableEntityFilter implements TargetPredicate.EntityPredicate {
		public boolean test(LivingEntity livingEntity, ServerWorld serverWorld) { throw new UnsupportedOperationException(); }
	}
	public FoxEntity() {}
}
