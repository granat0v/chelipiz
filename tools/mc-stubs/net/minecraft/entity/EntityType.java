package net.minecraft.entity;

import com.google.common.collect.ImmutableSet;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.entity.ai.pathing.PathNodeMaker;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.decoration.*;
import net.minecraft.entity.decoration.painting.PaintingEntity;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.*;
import net.minecraft.entity.projectile.thrown.*;
import net.minecraft.entity.vehicle.*;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureFlag;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.featuretoggle.ToggleableFeature;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.ReadView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.Util;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class EntityType<T> implements ToggleableFeature, TypeFilter<Entity, T> {
	private static Logger LOGGER;
	private RegistryEntry.Reference<EntityType<?>> registryEntry;
	public static Codec<EntityType<?>> CODEC;
	public static PacketCodec<RegistryByteBuf, EntityType<?>> PACKET_CODEC;
	private static float HORSE_WIDTH;
	private static int DEFAULT_TRACKING_RANGE;
	public static EntityType<BoatEntity> ACACIA_BOAT;
	public static EntityType<ChestBoatEntity> ACACIA_CHEST_BOAT;
	public static EntityType<AllayEntity> ALLAY;
	public static EntityType<AreaEffectCloudEntity> AREA_EFFECT_CLOUD;
	public static EntityType<ArmadilloEntity> ARMADILLO;
	public static EntityType<ArmorStandEntity> ARMOR_STAND;
	public static EntityType<ArrowEntity> ARROW;
	public static EntityType<AxolotlEntity> AXOLOTL;
	public static EntityType<ChestRaftEntity> BAMBOO_CHEST_RAFT;
	public static EntityType<RaftEntity> BAMBOO_RAFT;
	public static EntityType<BatEntity> BAT;
	public static EntityType<BeeEntity> BEE;
	public static EntityType<BoatEntity> BIRCH_BOAT;
	public static EntityType<ChestBoatEntity> BIRCH_CHEST_BOAT;
	public static EntityType<BlazeEntity> BLAZE;
	public static EntityType<DisplayEntity.BlockDisplayEntity> BLOCK_DISPLAY;
	public static EntityType<BoggedEntity> BOGGED;
	public static EntityType<BreezeEntity> BREEZE;
	public static EntityType<BreezeWindChargeEntity> BREEZE_WIND_CHARGE;
	public static EntityType<CamelEntity> CAMEL;
	public static EntityType<CamelHuskEntity> CAMEL_HUSK;
	public static EntityType<CatEntity> CAT;
	public static EntityType<CaveSpiderEntity> CAVE_SPIDER;
	public static EntityType<BoatEntity> CHERRY_BOAT;
	public static EntityType<ChestBoatEntity> CHERRY_CHEST_BOAT;
	public static EntityType<ChestMinecartEntity> CHEST_MINECART;
	public static EntityType<ChickenEntity> CHICKEN;
	public static EntityType<CodEntity> COD;
	public static EntityType<CopperGolemEntity> COPPER_GOLEM;
	public static EntityType<CommandBlockMinecartEntity> COMMAND_BLOCK_MINECART;
	public static EntityType<CowEntity> COW;
	public static EntityType<CreakingEntity> CREAKING;
	public static EntityType<CreeperEntity> CREEPER;
	public static EntityType<BoatEntity> DARK_OAK_BOAT;
	public static EntityType<ChestBoatEntity> DARK_OAK_CHEST_BOAT;
	public static EntityType<DolphinEntity> DOLPHIN;
	public static EntityType<DonkeyEntity> DONKEY;
	public static EntityType<DragonFireballEntity> DRAGON_FIREBALL;
	public static EntityType<DrownedEntity> DROWNED;
	public static EntityType<EggEntity> EGG;
	public static EntityType<ElderGuardianEntity> ELDER_GUARDIAN;
	public static EntityType<EndermanEntity> ENDERMAN;
	public static EntityType<EndermiteEntity> ENDERMITE;
	public static EntityType<EnderDragonEntity> ENDER_DRAGON;
	public static EntityType<EnderPearlEntity> ENDER_PEARL;
	public static EntityType<EndCrystalEntity> END_CRYSTAL;
	public static EntityType<EvokerEntity> EVOKER;
	public static EntityType<EvokerFangsEntity> EVOKER_FANGS;
	public static EntityType<ExperienceBottleEntity> EXPERIENCE_BOTTLE;
	public static EntityType<ExperienceOrbEntity> EXPERIENCE_ORB;
	public static EntityType<EyeOfEnderEntity> EYE_OF_ENDER;
	public static EntityType<FallingBlockEntity> FALLING_BLOCK;
	public static EntityType<FireballEntity> FIREBALL;
	public static EntityType<FireworkRocketEntity> FIREWORK_ROCKET;
	public static EntityType<FoxEntity> FOX;
	public static EntityType<FrogEntity> FROG;
	public static EntityType<FurnaceMinecartEntity> FURNACE_MINECART;
	public static EntityType<GhastEntity> GHAST;
	public static EntityType<HappyGhastEntity> HAPPY_GHAST;
	public static EntityType<GiantEntity> GIANT;
	public static EntityType<GlowItemFrameEntity> GLOW_ITEM_FRAME;
	public static EntityType<GlowSquidEntity> GLOW_SQUID;
	public static EntityType<GoatEntity> GOAT;
	public static EntityType<GuardianEntity> GUARDIAN;
	public static EntityType<HoglinEntity> HOGLIN;
	public static EntityType<HopperMinecartEntity> HOPPER_MINECART;
	public static EntityType<HorseEntity> HORSE;
	public static EntityType<HuskEntity> HUSK;
	public static EntityType<IllusionerEntity> ILLUSIONER;
	public static EntityType<InteractionEntity> INTERACTION;
	public static EntityType<IronGolemEntity> IRON_GOLEM;
	public static EntityType<ItemEntity> ITEM;
	public static EntityType<DisplayEntity.ItemDisplayEntity> ITEM_DISPLAY;
	public static EntityType<ItemFrameEntity> ITEM_FRAME;
	public static EntityType<BoatEntity> JUNGLE_BOAT;
	public static EntityType<ChestBoatEntity> JUNGLE_CHEST_BOAT;
	public static EntityType<LeashKnotEntity> LEASH_KNOT;
	public static EntityType<LightningEntity> LIGHTNING_BOLT;
	public static EntityType<LlamaEntity> LLAMA;
	public static EntityType<LlamaSpitEntity> LLAMA_SPIT;
	public static EntityType<MagmaCubeEntity> MAGMA_CUBE;
	public static EntityType<BoatEntity> MANGROVE_BOAT;
	public static EntityType<ChestBoatEntity> MANGROVE_CHEST_BOAT;
	public static EntityType<MannequinEntity> MANNEQUIN;
	public static EntityType<MarkerEntity> MARKER;
	public static EntityType<MinecartEntity> MINECART;
	public static EntityType<MooshroomEntity> MOOSHROOM;
	public static EntityType<MuleEntity> MULE;
	public static EntityType<NautilusEntity> NAUTILUS;
	public static EntityType<BoatEntity> OAK_BOAT;
	public static EntityType<ChestBoatEntity> OAK_CHEST_BOAT;
	public static EntityType<OcelotEntity> OCELOT;
	public static EntityType<OminousItemSpawnerEntity> OMINOUS_ITEM_SPAWNER;
	public static EntityType<PaintingEntity> PAINTING;
	public static EntityType<BoatEntity> PALE_OAK_BOAT;
	public static EntityType<ChestBoatEntity> PALE_OAK_CHEST_BOAT;
	public static EntityType<PandaEntity> PANDA;
	public static EntityType<ParchedEntity> PARCHED;
	public static EntityType<ParrotEntity> PARROT;
	public static EntityType<PhantomEntity> PHANTOM;
	public static EntityType<PigEntity> PIG;
	public static EntityType<PiglinEntity> PIGLIN;
	public static EntityType<PiglinBruteEntity> PIGLIN_BRUTE;
	public static EntityType<PillagerEntity> PILLAGER;
	public static EntityType<PolarBearEntity> POLAR_BEAR;
	public static EntityType<SplashPotionEntity> SPLASH_POTION;
	public static EntityType<LingeringPotionEntity> LINGERING_POTION;
	public static EntityType<PufferfishEntity> PUFFERFISH;
	public static EntityType<RabbitEntity> RABBIT;
	public static EntityType<RavagerEntity> RAVAGER;
	public static EntityType<SalmonEntity> SALMON;
	public static EntityType<SheepEntity> SHEEP;
	public static EntityType<ShulkerEntity> SHULKER;
	public static EntityType<ShulkerBulletEntity> SHULKER_BULLET;
	public static EntityType<SilverfishEntity> SILVERFISH;
	public static EntityType<SkeletonEntity> SKELETON;
	public static EntityType<SkeletonHorseEntity> SKELETON_HORSE;
	public static EntityType<SlimeEntity> SLIME;
	public static EntityType<SmallFireballEntity> SMALL_FIREBALL;
	public static EntityType<SnifferEntity> SNIFFER;
	public static EntityType<SnowballEntity> SNOWBALL;
	public static EntityType<SnowGolemEntity> SNOW_GOLEM;
	public static EntityType<SpawnerMinecartEntity> SPAWNER_MINECART;
	public static EntityType<SpectralArrowEntity> SPECTRAL_ARROW;
	public static EntityType<SpiderEntity> SPIDER;
	public static EntityType<BoatEntity> SPRUCE_BOAT;
	public static EntityType<ChestBoatEntity> SPRUCE_CHEST_BOAT;
	public static EntityType<SquidEntity> SQUID;
	public static EntityType<StrayEntity> STRAY;
	public static EntityType<StriderEntity> STRIDER;
	public static EntityType<TadpoleEntity> TADPOLE;
	public static EntityType<DisplayEntity.TextDisplayEntity> TEXT_DISPLAY;
	public static EntityType<TntEntity> TNT;
	public static EntityType<TntMinecartEntity> TNT_MINECART;
	public static EntityType<TraderLlamaEntity> TRADER_LLAMA;
	public static EntityType<TridentEntity> TRIDENT;
	public static EntityType<TropicalFishEntity> TROPICAL_FISH;
	public static EntityType<TurtleEntity> TURTLE;
	public static EntityType<VexEntity> VEX;
	public static EntityType<VillagerEntity> VILLAGER;
	public static EntityType<VindicatorEntity> VINDICATOR;
	public static EntityType<WanderingTraderEntity> WANDERING_TRADER;
	public static EntityType<WardenEntity> WARDEN;
	public static EntityType<WindChargeEntity> WIND_CHARGE;
	public static EntityType<WitchEntity> WITCH;
	public static EntityType<WitherEntity> WITHER;
	public static EntityType<WitherSkeletonEntity> WITHER_SKELETON;
	public static EntityType<WitherSkullEntity> WITHER_SKULL;
	public static EntityType<WolfEntity> WOLF;
	public static EntityType<ZoglinEntity> ZOGLIN;
	public static EntityType<ZombieEntity> ZOMBIE;
	public static EntityType<ZombieHorseEntity> ZOMBIE_HORSE;
	public static EntityType<ZombieNautilusEntity> ZOMBIE_NAUTILUS;
	public static EntityType<ZombieVillagerEntity> ZOMBIE_VILLAGER;
	public static EntityType<ZombifiedPiglinEntity> ZOMBIFIED_PIGLIN;
	public static EntityType<PlayerEntity> PLAYER;
	public static EntityType<FishingBobberEntity> FISHING_BOBBER;
	private static Set<EntityType<?>> POTENTIALLY_EXECUTES_COMMANDS;
	private EntityType.EntityFactory<T> factory;
	private SpawnGroup spawnGroup;
	private ImmutableSet<Block> canSpawnInside;
	private boolean saveable;
	private boolean summonable;
	private boolean fireImmune;
	private boolean spawnableFarFromPlayer;
	private int maxTrackDistance;
	private int trackTickInterval;
	private String translationKey;
	private Text name;
	private Optional<RegistryKey<LootTable>> lootTableKey;
	private EntityDimensions dimensions;
	private float spawnBoxScale;
	private FeatureSet requiredFeatures;
	private boolean allowedInPeaceful;
	private static <T extends Entity>EntityType<T> register(RegistryKey<EntityType<?>> key, EntityType.Builder<T> type) { throw new UnsupportedOperationException(); }
	private static RegistryKey<EntityType<?>> keyOf(String id) { throw new UnsupportedOperationException(); }
	private static <T extends Entity>EntityType<T> register(String id, EntityType.Builder<T> type) { throw new UnsupportedOperationException(); }
	public static Identifier getId(EntityType<?> type) { throw new UnsupportedOperationException(); }
	public static Optional<EntityType<?>> get(String id) { throw new UnsupportedOperationException(); }
	public EntityType(EntityFactory<T> factory, SpawnGroup spawnGroup, boolean saveable, boolean summonable, boolean fireImmune, boolean spawnableFarFromPlayer, ImmutableSet<Block> canSpawnInside, EntityDimensions dimensions, float spawnBoxScale, int maxTrackDistance, int trackTickInterval, String translationKey, Optional<RegistryKey<LootTable>> lootTable, FeatureSet requiredFeatures, boolean allowedInPeaceful) { throw new UnsupportedOperationException(); }
	public T spawnFromItemStack(ServerWorld world, ItemStack stack, LivingEntity spawner, BlockPos pos, SpawnReason spawnReason, boolean alignPosition, boolean invertY) { throw new UnsupportedOperationException(); }
	public static <T extends Entity>Consumer<T> copier(World world, ItemStack stack, LivingEntity spawner) { throw new UnsupportedOperationException(); }
	public static <T extends Entity>Consumer<T> copier(Consumer<T> chained, World world, ItemStack stack, LivingEntity spawner) { throw new UnsupportedOperationException(); }
	public static <T extends Entity>Consumer<T> componentsCopier(Consumer<T> chained, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static <T extends Entity>Consumer<T> nbtCopier(Consumer<T> chained, World world, ItemStack stack, LivingEntity spawner) { throw new UnsupportedOperationException(); }
	public T spawn(ServerWorld world, BlockPos pos, SpawnReason reason) { throw new UnsupportedOperationException(); }
	public T spawn(ServerWorld world, Consumer<T> afterConsumer, BlockPos pos, SpawnReason reason, boolean alignPosition, boolean invertY) { throw new UnsupportedOperationException(); }
	public T create(ServerWorld world, Consumer<T> afterConsumer, BlockPos pos, SpawnReason reason, boolean alignPosition, boolean invertY) { throw new UnsupportedOperationException(); }
	protected static double getOriginY(WorldView world, BlockPos pos, boolean invertY, Box boundingBox) { throw new UnsupportedOperationException(); }
	public static void loadFromEntityNbt(World world, LivingEntity spawner, Entity entity, TypedEntityData<EntityType<?>> data) { throw new UnsupportedOperationException(); }
	public boolean isSaveable() { throw new UnsupportedOperationException(); }
	public boolean isSummonable() { throw new UnsupportedOperationException(); }
	public boolean isFireImmune() { throw new UnsupportedOperationException(); }
	public boolean isSpawnableFarFromPlayer() { throw new UnsupportedOperationException(); }
	public SpawnGroup getSpawnGroup() { throw new UnsupportedOperationException(); }
	public String getTranslationKey() { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String getUntranslatedName() { throw new UnsupportedOperationException(); }
	public Optional<RegistryKey<LootTable>> getLootTableKey() { throw new UnsupportedOperationException(); }
	public float getWidth() { throw new UnsupportedOperationException(); }
	public float getHeight() { throw new UnsupportedOperationException(); }
	public FeatureSet getRequiredFeatures() { throw new UnsupportedOperationException(); }
	public T create(World world, SpawnReason reason) { throw new UnsupportedOperationException(); }
	public static Optional<Entity> getEntityFromData(ReadView view, World world, SpawnReason reason) { throw new UnsupportedOperationException(); }
	public static Optional<Entity> getEntityFromData(EntityType<?> type, ReadView readView, World world, SpawnReason spawnReason) { throw new UnsupportedOperationException(); }
	public Box getSpawnBox(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public boolean isInvalidSpawn(BlockState state) { throw new UnsupportedOperationException(); }
	public EntityDimensions getDimensions() { throw new UnsupportedOperationException(); }
	public static Optional<EntityType<?>> fromData(ReadView view) { throw new UnsupportedOperationException(); }
	public static Entity loadEntityWithPassengers(NbtCompound nbt, World world, SpawnReason reason, LoadedEntityProcessor processor) { throw new UnsupportedOperationException(); }
	public static Entity loadEntityWithPassengers(EntityType<?> type, NbtCompound data, World world, SpawnReason reason, LoadedEntityProcessor processor) { throw new UnsupportedOperationException(); }
	public static Entity loadEntityWithPassengers(ReadView view, World world, SpawnReason reason, LoadedEntityProcessor processor) { throw new UnsupportedOperationException(); }
	public static Entity loadEntityWithPassengers(EntityType<?> type, ReadView view, World world, SpawnReason reason, LoadedEntityProcessor processor) { throw new UnsupportedOperationException(); }
	private static Entity loadEntityPassengers(Entity entity, ReadView view, World world, SpawnReason reason, LoadedEntityProcessor processor) { throw new UnsupportedOperationException(); }
	public static Stream<Entity> streamFromData(ReadView.ListReadView view, World world, SpawnReason reason) { throw new UnsupportedOperationException(); }
	private static Optional<Entity> loadEntityFromData(ReadView view, World world, SpawnReason reason) { throw new UnsupportedOperationException(); }
	private static Optional<Entity> loadEntityFromData(EntityType<?> type, ReadView view, World world, SpawnReason reason) { throw new UnsupportedOperationException(); }
	public int getMaxTrackDistance() { throw new UnsupportedOperationException(); }
	public int getTrackTickInterval() { throw new UnsupportedOperationException(); }
	public boolean alwaysUpdateVelocity() { throw new UnsupportedOperationException(); }
	public boolean isIn(TagKey<EntityType<?>> tag) { throw new UnsupportedOperationException(); }
	public boolean isIn(RegistryEntryList<EntityType<?>> entityTypeEntryList) { throw new UnsupportedOperationException(); }
	public T downcast(Entity entity) { throw new UnsupportedOperationException(); }
	public Class<? extends Entity> getBaseClass() { throw new UnsupportedOperationException(); }
	public RegistryEntry.Reference<EntityType<?>> getRegistryEntry() { throw new UnsupportedOperationException(); }
	public boolean isAllowedInPeaceful() { throw new UnsupportedOperationException(); }
	private static EntityFactory<BoatEntity> getBoatFactory(Supplier<Item> itemSupplier) { throw new UnsupportedOperationException(); }
	private static EntityFactory<ChestBoatEntity> getChestBoatFactory(Supplier<Item> itemSupplier) { throw new UnsupportedOperationException(); }
	private static EntityFactory<RaftEntity> getRaftFactory(Supplier<Item> itemSupplier) { throw new UnsupportedOperationException(); }
	private static EntityFactory<ChestRaftEntity> getChestRaftFactory(Supplier<Item> itemSupplier) { throw new UnsupportedOperationException(); }
	public boolean canPotentiallyExecuteCommands() { throw new UnsupportedOperationException(); }
	public static class Builder<T> implements net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType.Builder<T> {
		private EntityType.EntityFactory<T> factory;
		private SpawnGroup spawnGroup;
		private ImmutableSet<Block> canSpawnInside;
		private boolean saveable;
		private boolean summonable;
		private boolean fireImmune;
		private boolean spawnableFarFromPlayer;
		private int maxTrackingRange;
		private int trackingTickInterval;
		private EntityDimensions dimensions;
		private float spawnBoxScale;
		private EntityAttachments.Builder attachments;
		private FeatureSet requiredFeatures;
		private RegistryKeyedValue<EntityType<?>, Optional<RegistryKey<LootTable>>> lootTable;
		private RegistryKeyedValue<EntityType<?>, String> translationKey;
		private boolean allowedInPeaceful;
		public Builder(EntityFactory<T> factory, SpawnGroup spawnGroup) { throw new UnsupportedOperationException(); }
		public static <T extends Entity>Builder<T> create(EntityFactory<T> factory, SpawnGroup spawnGroup) { throw new UnsupportedOperationException(); }
		public static <T extends Entity>Builder<T> create(SpawnGroup spawnGroup) { throw new UnsupportedOperationException(); }
		public Builder<T> dimensions(float width, float height) { throw new UnsupportedOperationException(); }
		public Builder<T> spawnBoxScale(float spawnBoxScale) { throw new UnsupportedOperationException(); }
		public Builder<T> eyeHeight(float eyeHeight) { throw new UnsupportedOperationException(); }
		public Builder<T> passengerAttachments(float... offsetYs) { throw new UnsupportedOperationException(); }
		public Builder<T> passengerAttachments(Vec3d... passengerAttachments) { throw new UnsupportedOperationException(); }
		public Builder<T> vehicleAttachment(Vec3d vehicleAttachment) { throw new UnsupportedOperationException(); }
		public Builder<T> vehicleAttachment(float offsetY) { throw new UnsupportedOperationException(); }
		public Builder<T> nameTagAttachment(float offsetY) { throw new UnsupportedOperationException(); }
		public Builder<T> attachment(EntityAttachmentType type, float offsetX, float offsetY, float offsetZ) { throw new UnsupportedOperationException(); }
		public Builder<T> attachment(EntityAttachmentType type, Vec3d offset) { throw new UnsupportedOperationException(); }
		public Builder<T> disableSummon() { throw new UnsupportedOperationException(); }
		public Builder<T> disableSaving() { throw new UnsupportedOperationException(); }
		public Builder<T> makeFireImmune() { throw new UnsupportedOperationException(); }
		public Builder<T> allowSpawningInside(Block... blocks) { throw new UnsupportedOperationException(); }
		public Builder<T> spawnableFarFromPlayer() { throw new UnsupportedOperationException(); }
		public Builder<T> maxTrackingRange(int maxTrackingRange) { throw new UnsupportedOperationException(); }
		public Builder<T> trackingTickInterval(int trackingTickInterval) { throw new UnsupportedOperationException(); }
		public Builder<T> requires(FeatureFlag... features) { throw new UnsupportedOperationException(); }
		public Builder<T> dropsNothing() { throw new UnsupportedOperationException(); }
		public Builder<T> notAllowedInPeaceful() { throw new UnsupportedOperationException(); }
		public EntityType<T> build(RegistryKey<EntityType<?>> registryKey) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public interface EntityFactory<T> {
		T create(EntityType<T> type, World world);
	}
	public EntityType() {}
}
