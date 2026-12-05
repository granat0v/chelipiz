package net.minecraft.entity.mob;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.conversion.EntityConversionContext;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Holidays;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.Predicate;

public class ZombieEntity extends HostileEntity {
	public static float REINFORCEMENT_CHANCE;
	public static int BURN_TICKS;
	public static int CONVERSION_TICKS;
	public static int REINFORCEMENT_RADIUS;
	private static float CONVERSION_CHANCE;
	private static int NO_CONVERSION_TIME;
	private static Identifier BABY_SPEED_MODIFIER_ID;
	private static EntityAttributeModifier BABY_SPEED_BONUS;
	private static Identifier REINFORCEMENT_CALLER_CHARGE_MODIFIER_ID;
	private static EntityAttributeModifier REINFORCEMENT_CALLEE_CHARGE_REINFORCEMENT_BONUS;
	private static Identifier LEADER_ZOMBIE_BONUS_MODIFIER_ID;
	private static Identifier ZOMBIE_RANDOM_SPAWN_BONUS_MODIFIER_ID;
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	private static Predicate<Difficulty> DOOR_BREAK_DIFFICULTY_CHECKER;
	private static TrackedData<Boolean> BABY;
	private static TrackedData<Integer> ZOMBIE_TYPE;
	private static TrackedData<Boolean> CONVERTING_IN_WATER;
	private BreakDoorGoal breakDoorsGoal;
	private boolean canBreakDoors;
	private int inWaterTime;
	private int ticksUntilWaterConversion;
	public ZombieEntity(EntityType<? extends ZombieEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public ZombieEntity(World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected void initCustomGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createZombieAttributes() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean isConvertingInWater() { throw new UnsupportedOperationException(); }
	public boolean canBreakDoors() { throw new UnsupportedOperationException(); }
	public void setCanBreakDoors(boolean canBreakDoors) { throw new UnsupportedOperationException(); }
	public boolean isBaby() { throw new UnsupportedOperationException(); }
	protected int getExperienceToDrop(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void setBaby(boolean baby) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	protected boolean canConvertInWater() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void setTicksUntilWaterConversion(int ticks) { throw new UnsupportedOperationException(); }
	protected void convertInWater(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void convertTo(ServerWorld world, EntityType<? extends ZombieEntity> entityType) { throw new UnsupportedOperationException(); }
	public boolean infectVillager(ServerWorld world, VillagerEntity villager) { throw new UnsupportedOperationException(); }
	protected boolean burnsInDaylight() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getStepSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public EntityType<? extends ZombieEntity> getType() { throw new UnsupportedOperationException(); }
	protected boolean canSpawnAsReinforcementInFluid() { throw new UnsupportedOperationException(); }
	protected void initEquipment(Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean onKilledOther(ServerWorld world, LivingEntity other, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public boolean canPickupItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canGather(ServerWorld world, ItemStack stack) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public void setInWaterTime(int inWaterTime) { throw new UnsupportedOperationException(); }
	public void setTicksUntilWaterConversionDirect(int ticks) { throw new UnsupportedOperationException(); }
	public static boolean shouldBeBaby(Random random) { throw new UnsupportedOperationException(); }
	protected void applyAttributeModifiers(float difficultyMultiplier) { throw new UnsupportedOperationException(); }
	protected void initAttributes() { throw new UnsupportedOperationException(); }
	class DestroyEggGoal extends StepAndDestroyBlockGoal {
		public DestroyEggGoal(PathAwareEntity mob, double speed, int maxYDifference) { throw new UnsupportedOperationException(); }
		public void tickStepping(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public void onDestroyBlock(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public double getDesiredDistanceToTarget() { throw new UnsupportedOperationException(); }
		public DestroyEggGoal() {}
	}
	public static class ZombieData implements EntityData {
		public boolean baby;
		public boolean tryChickenJockey;
		public ZombieData(boolean baby, boolean tryChickenJockey) { throw new UnsupportedOperationException(); }
		public ZombieData() {}
	}
	public ZombieEntity() {}
}
