package net.minecraft.entity.passive;

import com.google.common.collect.Lists;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.village.Merchant;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;
import net.minecraft.village.TradeOffers;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;

public abstract class MerchantEntity extends PassiveEntity implements InventoryOwner, Npc, Merchant {
	private static TrackedData<Integer> HEAD_ROLLING_TIME_LEFT;
	public static int HEAD_ROLLING_DURATION;
	private static int INVENTORY_SIZE;
	private static int INVENTORY_SLOT_OFFSET;
	private static int PRODUCE_PARTICLE_COUNT;
	private static int INTERACT_DISTANCE;
	private PlayerEntity customer;
	protected TradeOfferList offers;
	private SimpleInventory inventory;
	public MerchantEntity(EntityType<? extends MerchantEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public int getHeadRollingTimeLeft() { throw new UnsupportedOperationException(); }
	public void setHeadRollingTimeLeft(int ticks) { throw new UnsupportedOperationException(); }
	public int getExperience() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void setCustomer(PlayerEntity customer) { throw new UnsupportedOperationException(); }
	public PlayerEntity getCustomer() { throw new UnsupportedOperationException(); }
	public boolean hasCustomer() { throw new UnsupportedOperationException(); }
	public TradeOfferList getOffers() { throw new UnsupportedOperationException(); }
	public void setOffersFromServer(TradeOfferList offers) { throw new UnsupportedOperationException(); }
	public void setExperienceFromServer(int experience) { throw new UnsupportedOperationException(); }
	public void trade(TradeOffer offer) { throw new UnsupportedOperationException(); }
	protected abstract void afterUsing(TradeOffer offer);
	public boolean isLeveledMerchant() { throw new UnsupportedOperationException(); }
	public void onSellingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public SoundEvent getYesSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getTradingSound(boolean sold) { throw new UnsupportedOperationException(); }
	public void playCelebrateSound() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public Entity teleportTo(TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	protected void resetCustomer() { throw new UnsupportedOperationException(); }
	public void onDeath(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void produceParticles(ParticleEffect parameters) { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	public SimpleInventory getInventory() { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	protected abstract void fillRecipes(ServerWorld world);
	protected void fillRecipesFromPool(ServerWorld world, TradeOfferList recipeList, TradeOffers.Factory[] pool, int count) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashPos(float tickProgress) { throw new UnsupportedOperationException(); }
	public boolean isClient() { throw new UnsupportedOperationException(); }
	public boolean canInteract(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public MerchantEntity() {}
}
