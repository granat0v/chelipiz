package net.minecraft.entity.mob;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.provider.EnchantmentProvider;
import net.minecraft.enchantment.provider.EnchantmentProviders;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.BannerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.village.raid.Raid;
import net.minecraft.world.*;
import org.jspecify.annotations.Nullable;

public class PillagerEntity extends IllagerEntity implements CrossbowUser, InventoryOwner {
	private static TrackedData<Boolean> CHARGING;
	private static int INVENTORY_SIZE;
	private static int MULTISHOT_ENCHANT_CHANCE_DENOMINATOR;
	private static int INVENTORY_SLOT_OFFSET;
	private SimpleInventory inventory;
	public PillagerEntity(EntityType<? extends PillagerEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createPillagerAttributes() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean canUseRangedWeapon(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isCharging() { throw new UnsupportedOperationException(); }
	public void setCharging(boolean charging) { throw new UnsupportedOperationException(); }
	public void postShoot() { throw new UnsupportedOperationException(); }
	public TagKey<Item> getPreferredWeapons() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public IllagerEntity.State getState() { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public int getLimitPerChunk() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	protected void initEquipment(Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	protected void enchantMainHandItem(ServerWorldAccess world, Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	public void shootAt(LivingEntity target, float pullProgress) { throw new UnsupportedOperationException(); }
	public SimpleInventory getInventory() { throw new UnsupportedOperationException(); }
	protected void loot(ServerWorld world, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	private boolean isRaidCaptain(ItemStack stack) { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public void addBonusForWave(ServerWorld world, int wave, boolean unused) { throw new UnsupportedOperationException(); }
	public SoundEvent getCelebratingSound() { throw new UnsupportedOperationException(); }
	public PillagerEntity() {}
}
