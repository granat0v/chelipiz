package net.minecraft.entity.passive;

import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;
import net.minecraft.village.TradeOffers;
import net.minecraft.world.World;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class WanderingTraderEntity extends MerchantEntity implements ConsumableComponent.ConsumableSoundProvider {
	private static int DEFAULT_DESPAWN_DELAY;
	private BlockPos wanderTarget;
	private int despawnDelay;
	public WanderingTraderEntity(EntityType<? extends WanderingTraderEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public boolean isLeveledMerchant() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected void fillRecipes(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	protected void afterUsing(TradeOffer offer) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public SoundEvent getConsumeSound(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected SoundEvent getTradingSound(boolean sold) { throw new UnsupportedOperationException(); }
	public SoundEvent getYesSound() { throw new UnsupportedOperationException(); }
	public void setDespawnDelay(int despawnDelay) { throw new UnsupportedOperationException(); }
	public int getDespawnDelay() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	private void tickDespawnDelay() { throw new UnsupportedOperationException(); }
	public void setWanderTarget(BlockPos wanderTarget) { throw new UnsupportedOperationException(); }
	BlockPos getWanderTarget() { throw new UnsupportedOperationException(); }
	class WanderToTargetGoal extends Goal {
		public WanderingTraderEntity trader;
		public double proximityDistance;
		public double speed;
		public WanderToTargetGoal(WanderingTraderEntity trader, double proximityDistance, double speed) { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private boolean isTooFarFrom(BlockPos pos, double proximityDistance) { throw new UnsupportedOperationException(); }
		public WanderToTargetGoal() {}
	}
	public WanderingTraderEntity() {}
}
