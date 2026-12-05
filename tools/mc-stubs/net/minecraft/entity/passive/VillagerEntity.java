package net.minecraft.entity.passive;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.SharedConstants;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.*;
import net.minecraft.entity.ai.brain.sensor.GolemLastSeenSensor;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.VillagerTaskListProvider;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.conversion.EntityConversionContext;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.WitchEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.village.*;
import net.minecraft.village.raid.Raid;
import net.minecraft.world.Difficulty;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestType;
import net.minecraft.world.poi.PointOfInterestTypes;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiPredicate;

public class VillagerEntity extends MerchantEntity implements InteractionObserver, VillagerDataContainer {
	private static Logger LOGGER;
	private static TrackedData<VillagerData> VILLAGER_DATA;
	public static int MAX_FOOD_LEVEL;
	public static Map<Item, Integer> ITEM_FOOD_VALUES;
	private static int MAX_RESTOCKS_PER_DAY;
	private static int RESTOCK_INTERVAL_MINUTES;
	private static int RESTOCK_COOLDOWN_TICKS;
	private static int TICKS_PER_DAY;
	private static int GOSSIP_UPDATE_INTERVAL;
	private static int GOSSIP_SHARE_COUNT;
	private static long GOSSIP_DECAY_PERIOD_TICKS;
	public static float BREEDING_FOOD_THRESHOLD;
	private static int DEFAULT_FOOD_LEVEL;
	private static byte DEFAULT_GOSSIP_BYTE;
	private static int DEFAULT_EXPERIENCE;
	private static int DEFAULT_RESTOCK_COUNT;
	private static int DEFAULT_LEVEL_UP_TIMER;
	private static boolean DEFAULT_NATURAL;
	private int levelUpTimer;
	private boolean levelingUp;
	private PlayerEntity lastCustomer;
	private boolean needsOffersUpdate;
	private int foodLevel;
	private VillagerGossips gossip;
	private long gossipStartTime;
	private long lastGossipDecayTime;
	private int experience;
	private long lastRestockTime;
	private int restocksToday;
	private long lastRestockCheckTime;
	private boolean natural;
	private static ImmutableList<MemoryModuleType<?>> MEMORY_MODULES;
	private static ImmutableList<SensorType<? extends Sensor<? super VillagerEntity>>> SENSORS;
	public static Map<MemoryModuleType<GlobalPos>, BiPredicate<VillagerEntity, RegistryEntry<PointOfInterestType>>> POINTS_OF_INTEREST;
	public VillagerEntity(EntityType<? extends VillagerEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public VillagerEntity(EntityType<? extends VillagerEntity> entityType, World world, RegistryKey<VillagerType> type) { throw new UnsupportedOperationException(); }
	public VillagerEntity(EntityType<? extends VillagerEntity> entityType, World world, RegistryEntry<VillagerType> type) { throw new UnsupportedOperationException(); }
	public Brain<VillagerEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected Brain.Profile<VillagerEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public void reinitializeBrain(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void initBrain(Brain<VillagerEntity> brain) { throw new UnsupportedOperationException(); }
	protected void onGrowUp() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createVillagerAttributes() { throw new UnsupportedOperationException(); }
	public boolean isNatural() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	private void sayNo() { throw new UnsupportedOperationException(); }
	private void beginTradeWith(PlayerEntity customer) { throw new UnsupportedOperationException(); }
	public void setCustomer(PlayerEntity customer) { throw new UnsupportedOperationException(); }
	protected void resetCustomer() { throw new UnsupportedOperationException(); }
	private void clearSpecialPrices() { throw new UnsupportedOperationException(); }
	public boolean canRefreshTrades() { throw new UnsupportedOperationException(); }
	public void restock() { throw new UnsupportedOperationException(); }
	private void sendOffersToCustomer() { throw new UnsupportedOperationException(); }
	private boolean needsRestock() { throw new UnsupportedOperationException(); }
	private boolean canRestock() { throw new UnsupportedOperationException(); }
	public boolean shouldRestock(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void restockAndUpdateDemandBonus() { throw new UnsupportedOperationException(); }
	private void updateDemandBonus() { throw new UnsupportedOperationException(); }
	private void prepareOffersFor(PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public static VillagerData createVillagerData() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public void playWorkSound() { throw new UnsupportedOperationException(); }
	public void setVillagerData(VillagerData villagerData) { throw new UnsupportedOperationException(); }
	public VillagerData getVillagerData() { throw new UnsupportedOperationException(); }
	protected void afterUsing(TradeOffer offer) { throw new UnsupportedOperationException(); }
	public void setAttacker(LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public void onDeath(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	private void releaseAllTickets() { throw new UnsupportedOperationException(); }
	private void notifyDeath(Entity killer) { throw new UnsupportedOperationException(); }
	public void releaseTicketFor(MemoryModuleType<GlobalPos> pos) { throw new UnsupportedOperationException(); }
	public boolean isReadyToBreed() { throw new UnsupportedOperationException(); }
	private boolean canEatFood() { throw new UnsupportedOperationException(); }
	private void consumeAvailableFood() { throw new UnsupportedOperationException(); }
	public int getReputation(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void depleteFood(int amount) { throw new UnsupportedOperationException(); }
	public void eatForBreeding() { throw new UnsupportedOperationException(); }
	public void setOffers(TradeOfferList offers) { throw new UnsupportedOperationException(); }
	private boolean canLevelUp() { throw new UnsupportedOperationException(); }
	private void levelUp(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected Text getDefaultName() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public VillagerEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public void onStruckByLightning(ServerWorld world, LightningEntity lightning) { throw new UnsupportedOperationException(); }
	protected void loot(ServerWorld world, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	public boolean canGather(ServerWorld world, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canShareFoodForBreeding() { throw new UnsupportedOperationException(); }
	public boolean needsFoodForBreeding() { throw new UnsupportedOperationException(); }
	private int getAvailableFood() { throw new UnsupportedOperationException(); }
	public boolean hasSeedToPlant() { throw new UnsupportedOperationException(); }
	protected void fillRecipes(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void talkWithVillager(ServerWorld world, VillagerEntity villager, long time) { throw new UnsupportedOperationException(); }
	private void decayGossip() { throw new UnsupportedOperationException(); }
	public void summonGolem(ServerWorld world, long time, int requiredCount) { throw new UnsupportedOperationException(); }
	public boolean canSummonGolem(long time) { throw new UnsupportedOperationException(); }
	public void onInteractionWith(EntityInteraction interaction, Entity entity) { throw new UnsupportedOperationException(); }
	public int getExperience() { throw new UnsupportedOperationException(); }
	public void setExperience(int experience) { throw new UnsupportedOperationException(); }
	private void clearDailyRestockCount() { throw new UnsupportedOperationException(); }
	public VillagerGossips getGossip() { throw new UnsupportedOperationException(); }
	public void readGossipData(VillagerGossips gossips) { throw new UnsupportedOperationException(); }
	public void sleep(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void wakeUp() { throw new UnsupportedOperationException(); }
	private boolean hasRecentlySlept(long worldTime) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public VillagerEntity() {}
}
