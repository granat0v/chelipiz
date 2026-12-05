package net.minecraft.entity.mob;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.provider.EnchantmentProviders;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LazyEntityReference;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.potion.Potions;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Identifier;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.Optional;

public class EndermanEntity extends HostileEntity implements Angerable {
	private static Identifier ATTACKING_SPEED_MODIFIER_ID;
	private static EntityAttributeModifier ATTACKING_SPEED_BOOST;
	private static int ANGRY_SOUND_COOLDOWN;
	private static int TARGET_ABANDON_AGE_OFFSET;
	private static TrackedData<Optional<BlockState>> CARRIED_BLOCK;
	private static TrackedData<Boolean> ANGRY;
	private static TrackedData<Boolean> PROVOKED;
	private int lastAngrySoundAge;
	private int ageWhenTargetSet;
	private static UniformIntProvider ANGER_TIME_RANGE;
	private long angerEndTime;
	private LazyEntityReference<LivingEntity> angryAt;
	public EndermanEntity(EntityType<? extends EndermanEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createEndermanAttributes() { throw new UnsupportedOperationException(); }
	public void setTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void chooseRandomAngerTime() { throw new UnsupportedOperationException(); }
	public void setAngerEndTime(long angerEndTime) { throw new UnsupportedOperationException(); }
	public long getAngerEndTime() { throw new UnsupportedOperationException(); }
	public void setAngryAt(LazyEntityReference<LivingEntity> angryAt) { throw new UnsupportedOperationException(); }
	public LazyEntityReference<LivingEntity> getAngryAt() { throw new UnsupportedOperationException(); }
	public void playAngrySound() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	boolean isPlayerStaring(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public boolean hurtByWater() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected boolean teleportRandomly() { throw new UnsupportedOperationException(); }
	boolean teleportTo(Entity entity) { throw new UnsupportedOperationException(); }
	private boolean teleportTo(double x, double y, double z) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) { throw new UnsupportedOperationException(); }
	public void setCarriedBlock(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState getCarriedBlock() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	private boolean damageFromPotion(ServerWorld world, DamageSource source, PotionEntity potion, float amount) { throw new UnsupportedOperationException(); }
	public boolean isAngry() { throw new UnsupportedOperationException(); }
	public boolean isProvoked() { throw new UnsupportedOperationException(); }
	public void setProvoked() { throw new UnsupportedOperationException(); }
	public boolean cannotDespawn() { throw new UnsupportedOperationException(); }
	static class ChasePlayerGoal extends Goal {
		private EndermanEntity enderman;
		private LivingEntity target;
		public ChasePlayerGoal(EndermanEntity enderman) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public ChasePlayerGoal() {}
	}
	static class PickUpBlockGoal extends Goal {
		private EndermanEntity enderman;
		public PickUpBlockGoal(EndermanEntity enderman) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public PickUpBlockGoal() {}
	}
	static class PlaceBlockGoal extends Goal {
		private EndermanEntity enderman;
		public PlaceBlockGoal(EndermanEntity enderman) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private boolean canPlaceOn(World world, BlockPos posAbove, BlockState carriedState, BlockState stateAbove, BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
		public PlaceBlockGoal() {}
	}
	static class TeleportTowardsPlayerGoal extends ActiveTargetGoal<PlayerEntity> {
		private EndermanEntity enderman;
		private PlayerEntity targetPlayer;
		private int lookAtPlayerWarmup;
		private int ticksSinceUnseenTeleport;
		private TargetPredicate staringPlayerPredicate;
		private TargetPredicate validTargetPredicate;
		private TargetPredicate.EntityPredicate angerPredicate;
		public TeleportTowardsPlayerGoal(EndermanEntity enderman, TargetPredicate.EntityPredicate targetPredicate) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public TeleportTowardsPlayerGoal() {}
	}
	public EndermanEntity() {}
}
