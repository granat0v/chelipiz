package net.minecraft.entity.mob;

import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.AmphibiousSwimNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.passive.TurtleEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.biome.Biome;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class DrownedEntity extends ZombieEntity implements RangedAttackMob {
	public static float NAUTILUS_SHELL_CHANCE;
	private static float TRIDENT_CHANCE;
	private static float WEAPON_SPAWN_CHANCE;
	public boolean targetingUnderwater;
	public DrownedEntity(EntityType<? extends DrownedEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createDrownedAttributes() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	protected void initCustomGoals() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<DrownedEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private static boolean isValidSpawnDepth(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getStepSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSwimSound() { throw new UnsupportedOperationException(); }
	protected boolean canSpawnAsReinforcementInFluid() { throw new UnsupportedOperationException(); }
	protected void initEquipment(Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	protected boolean prefersNewEquipment(ItemStack newStack, ItemStack currentStack, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected boolean canConvertInWater() { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public boolean canDrownedAttackTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	public boolean isPushedByFluids() { throw new UnsupportedOperationException(); }
	boolean isTargetingUnderwater() { throw new UnsupportedOperationException(); }
	protected void travelInWater(Vec3d movementInput, double gravity, boolean falling, double y) { throw new UnsupportedOperationException(); }
	public void updateSwimming() { throw new UnsupportedOperationException(); }
	public boolean isInSwimmingPose() { throw new UnsupportedOperationException(); }
	protected boolean hasFinishedCurrentPath() { throw new UnsupportedOperationException(); }
	public void shootAt(LivingEntity target, float pullProgress) { throw new UnsupportedOperationException(); }
	public TagKey<Item> getPreferredWeapons() { throw new UnsupportedOperationException(); }
	public void setTargetingUnderwater(boolean targetingUnderwater) { throw new UnsupportedOperationException(); }
	public void tickRiding() { throw new UnsupportedOperationException(); }
	public boolean canGather(ServerWorld world, ItemStack stack) { throw new UnsupportedOperationException(); }
	static class DrownedAttackGoal extends ZombieAttackGoal {
		private DrownedEntity drowned;
		public DrownedAttackGoal(DrownedEntity drowned, double speed, boolean pauseWhenMobIdle) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public DrownedAttackGoal() {}
	}
	static class DrownedMoveControl extends MoveControl {
		private DrownedEntity drowned;
		public DrownedMoveControl(DrownedEntity drowned) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public DrownedMoveControl() {}
	}
	static class LeaveWaterGoal extends MoveToTargetPosGoal {
		private DrownedEntity drowned;
		public LeaveWaterGoal(DrownedEntity drowned, double speed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		protected boolean isTargetPos(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public LeaveWaterGoal() {}
	}
	static class TargetAboveWaterGoal extends Goal {
		private DrownedEntity drowned;
		private double speed;
		private int minY;
		private boolean foundTarget;
		public TargetAboveWaterGoal(DrownedEntity drowned, double speed, int minY) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public TargetAboveWaterGoal() {}
	}
	static class TridentAttackGoal extends ProjectileAttackGoal {
		private DrownedEntity drowned;
		public TridentAttackGoal(RangedAttackMob rangedAttackMob, double speed, int attackInterval, float attackRange) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public TridentAttackGoal() {}
	}
	static class WanderAroundOnSurfaceGoal extends Goal {
		private PathAwareEntity mob;
		private double targetX;
		private double targetY;
		private double targetZ;
		private double speed;
		private World world;
		public WanderAroundOnSurfaceGoal(PathAwareEntity mob, double speed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		private Vec3d getWanderTarget() { throw new UnsupportedOperationException(); }
		public WanderAroundOnSurfaceGoal() {}
	}
	public DrownedEntity() {}
}
