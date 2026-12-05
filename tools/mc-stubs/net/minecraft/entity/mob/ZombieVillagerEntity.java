package net.minecraft.entity.mob;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.conversion.EntityConversionContext;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.*;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public class ZombieVillagerEntity extends ZombieEntity implements VillagerDataContainer {
	private static TrackedData<Boolean> CONVERTING;
	private static TrackedData<VillagerData> VILLAGER_DATA;
	private static int BASE_CONVERSION_DELAY;
	private static int MAX_CONVERSION_DELAY;
	private static int MAX_CONVERSION_BOOST_BLOCKS;
	private static int CONVERSION_BOOST_RADIUS;
	private static int DEFAULT_CONVERSION_TIME;
	private static Set<SpawnReason> SPAWN_REASONS_WITHOUT_PROFESSION;
	private int conversionTimer;
	private UUID converter;
	private VillagerGossips gossip;
	private TradeOfferList offerData;
	private int experience;
	public ZombieVillagerEntity(EntityType<? extends ZombieVillagerEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	private VillagerData createVillagerData() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected boolean canConvertInWater() { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	public boolean isConverting() { throw new UnsupportedOperationException(); }
	private void setConverting(UUID converterUuid, int delay) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	private void finishConversion(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void setConversionTimer(int conversionTimer) { throw new UnsupportedOperationException(); }
	private int getConversionRate() { throw new UnsupportedOperationException(); }
	public float getSoundPitch() { throw new UnsupportedOperationException(); }
	public SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	public SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	public SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public SoundEvent getStepSound() { throw new UnsupportedOperationException(); }
	public void setOfferData(TradeOfferList offerData) { throw new UnsupportedOperationException(); }
	public void setGossip(VillagerGossips gossip) { throw new UnsupportedOperationException(); }
	public void setVillagerData(VillagerData villagerData) { throw new UnsupportedOperationException(); }
	public VillagerData getVillagerData() { throw new UnsupportedOperationException(); }
	public int getExperience() { throw new UnsupportedOperationException(); }
	public void setExperience(int experience) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public ZombieVillagerEntity() {}
}
