package net.minecraft.entity.passive;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.control.AquaticMoveControl;
import net.minecraft.entity.ai.control.YawAdjustingLookControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.ai.pathing.SwimNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.GuardianEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.StructureTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class DolphinEntity extends WaterAnimalEntity {
	private static TrackedData<Boolean> HAS_FISH;
	private static TrackedData<Integer> MOISTNESS;
	static TargetPredicate CLOSE_PLAYER_PREDICATE;
	public static int MAX_AIR;
	private static int MAX_MOISTNESS;
	public static Predicate<ItemEntity> CAN_TAKE;
	public static float BABY_SCALE_FACTOR;
	private static boolean DEFAULT_HAS_FISH;
	public BlockPos treasurePos;
	public DolphinEntity(EntityType<? extends DolphinEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public DolphinEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public float getScaleFactor() { throw new UnsupportedOperationException(); }
	protected void tickBreathing(int air) { throw new UnsupportedOperationException(); }
	public boolean hasFish() { throw new UnsupportedOperationException(); }
	public void setHasFish(boolean hasFish) { throw new UnsupportedOperationException(); }
	public int getMoistness() { throw new UnsupportedOperationException(); }
	public void setMoistness(int moistness) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createDolphinAttributes() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	public void playAttackSound() { throw new UnsupportedOperationException(); }
	public boolean canTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	public int getMaxAir() { throw new UnsupportedOperationException(); }
	protected int getNextAirOnLand(int air) { throw new UnsupportedOperationException(); }
	public int getMaxLookPitchChange() { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	protected boolean canStartRiding(Entity entity) { throw new UnsupportedOperationException(); }
	protected boolean canDispenserEquipSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected void loot(ServerWorld world, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	private void spawnParticlesAround(ParticleEffect parameters) { throw new UnsupportedOperationException(); }
	protected ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSplashSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSwimSound() { throw new UnsupportedOperationException(); }
	protected boolean isNearTarget() { throw new UnsupportedOperationException(); }
	protected void travelInWater(Vec3d movementInput, double gravity, boolean falling, double y) { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	static class LeadToNearbyTreasureGoal extends Goal {
		private DolphinEntity dolphin;
		private boolean noPathToStructure;
		public LeadToNearbyTreasureGoal(DolphinEntity dolphin) { throw new UnsupportedOperationException(); }
		public boolean canStop() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public LeadToNearbyTreasureGoal() {}
	}
	class PlayWithItemsGoal extends Goal {
		private int nextPlayingTime;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private void spitOutItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	}
	static class SwimWithPlayerGoal extends Goal {
		private DolphinEntity dolphin;
		private double speed;
		private PlayerEntity closestPlayer;
		public SwimWithPlayerGoal(DolphinEntity dolphin, double speed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public SwimWithPlayerGoal() {}
	}
	public DolphinEntity() {}
}
