package net.minecraft.server.network;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.hash.HashCode;
import com.google.common.net.InetAddresses;
import com.mojang.authlib.GameProfile;
import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.PlayerAdvancementTracker;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.CommandBlockBlockEntity;
import net.minecraft.block.entity.SculkShriekerWarningManager;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.component.Component;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.component.type.WrittenBookContentComponent;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.FilledMapItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.map.MapState;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketCallbacks;
import net.minecraft.network.encryption.PublicPlayerSession;
import net.minecraft.network.message.ChatVisibility;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.message.SentMessage;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
import net.minecraft.network.packet.s2c.common.ShowDialogS2CPacket;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.ParticlesMode;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.scoreboard.*;
import net.minecraft.screen.*;
import net.minecraft.screen.slot.CraftingResultSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.sync.TrackedSlot;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.ServerMetadata;
import net.minecraft.server.command.CommandOutput;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.filter.TextStream;
import net.minecraft.server.world.ChunkTicketType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.ServerStatHandler;
import net.minecraft.stat.Stat;
import net.minecraft.stat.Stats;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.dynamic.HashCodeOps;
import net.minecraft.util.math.*;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.village.TradeOfferList;
import net.minecraft.world.*;
import net.minecraft.world.attribute.BedRule;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.debug.DebugSubscriptionType;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.InetSocketAddress;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class ServerPlayerEntity extends PlayerEntity {
	private static Logger LOGGER;
	private static int FORGIVE_ANGER_RADIUS_XZ;
	private static int FORGIVE_ANGER_RADIUS_Y;
	private static int MIN_FLY_STAT_DISTANCE;
	public static double BED_RANGE_Y;
	public static double BED_RANGE_XZ;
	public static int DEFAULT_VIEW_DISTANCE;
	public static String ENDER_PEARLS_KEY;
	public static String ENDER_PEARLS_DIMENSION_KEY;
	public static String DIMENSION_KEY;
	private static EntityAttributeModifier CREATIVE_BLOCK_INTERACTION_RANGE_MODIFIER;
	private static EntityAttributeModifier CREATIVE_ENTITY_INTERACTION_RANGE_MODIFIER;
	private static Text SET_SPAWN_TEXT;
	private static EntityAttributeModifier WAYPOINT_TRANSMIT_RANGE_CROUCH_MODIFIER;
	private static boolean DEFAULT_SEEN_CREDITS;
	private static boolean DEFAULT_SPAWN_EXTRA_PARTICLES_ON_FALL;
	public ServerPlayNetworkHandler networkHandler;
	private MinecraftServer server;
	public ServerPlayerInteractionManager interactionManager;
	private PlayerAdvancementTracker advancementTracker;
	private ServerStatHandler statHandler;
	private float lastHealthScore;
	private int lastFoodScore;
	private int lastAirScore;
	private int lastArmorScore;
	private int lastLevelScore;
	private int lastExperienceScore;
	private float syncedHealth;
	private int syncedFoodLevel;
	private boolean syncedSaturationIsZero;
	private int syncedExperience;
	private ChatVisibility clientChatVisibility;
	private ParticlesMode particlesMode;
	private boolean clientChatColorsEnabled;
	private long lastActionTime;
	private Entity cameraEntity;
	private boolean inTeleportationState;
	public boolean seenCredits;
	private ServerRecipeBook recipeBook;
	private Vec3d levitationStartPos;
	private int levitationStartTick;
	private boolean disconnected;
	private int viewDistance;
	private String language;
	private Vec3d fallStartPos;
	private Vec3d enteredNetherPos;
	private Vec3d vehicleInLavaRidingPos;
	private ChunkSectionPos watchedSection;
	private ChunkFilter chunkFilter;
	private ServerPlayerEntity.Respawn respawn;
	private TextStream textStream;
	private boolean filterText;
	private boolean allowServerListing;
	private boolean spawnExtraParticlesOnFall;
	private SculkShriekerWarningManager sculkShriekerWarningManager;
	private BlockPos startRaidPos;
	private Vec3d movement;
	private PlayerInput playerInput;
	private Set<EnderPearlEntity> enderPearls;
	private long shoulderMountTime;
	private NbtCompound leftShoulderNbt;
	private NbtCompound rightShoulderNbt;
	private ScreenHandlerSyncHandler screenHandlerSyncHandler;
	private ScreenHandlerListener screenHandlerListener;
	private PublicPlayerSession session;
	public Object fabricApiExtension;
	private CommandOutput commandOutput;
	private Set<DebugSubscriptionType<?>> subscribedTypes;
	private int screenHandlerSyncId;
	public boolean notInAnyWorld;
	public ServerPlayerEntity(MinecraftServer server, ServerWorld world, GameProfile profile, SyncedClientOptions clientOptions) { throw new UnsupportedOperationException(); }
	public BlockPos getWorldSpawnPos(ServerWorld world, BlockPos basePos) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	private void writeRootVehicle(WriteView view) { throw new UnsupportedOperationException(); }
	public void readRootVehicle(ReadView view) { throw new UnsupportedOperationException(); }
	private void writeEnderPearls(WriteView view) { throw new UnsupportedOperationException(); }
	public void readEnderPearls(ReadView view) { throw new UnsupportedOperationException(); }
	private void readEnderPearl(ReadView view) { throw new UnsupportedOperationException(); }
	public void setExperiencePoints(int points) { throw new UnsupportedOperationException(); }
	public void setExperienceLevel(int level) { throw new UnsupportedOperationException(); }
	public void addExperienceLevels(int levels) { throw new UnsupportedOperationException(); }
	public void applyEnchantmentCosts(ItemStack enchantedItem, int experienceLevels) { throw new UnsupportedOperationException(); }
	private void onScreenHandlerOpened(ScreenHandler screenHandler) { throw new UnsupportedOperationException(); }
	public void onSpawn() { throw new UnsupportedOperationException(); }
	public void enterCombat() { throw new UnsupportedOperationException(); }
	public void endCombat() { throw new UnsupportedOperationException(); }
	public void onBlockCollision(BlockState state) { throw new UnsupportedOperationException(); }
	protected ItemCooldownManager createCooldownManager() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void updateCreativeInteractionRangeModifiers() { throw new UnsupportedOperationException(); }
	public void playerTick() { throw new UnsupportedOperationException(); }
	private void sendMapPacket(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void tickHunger() { throw new UnsupportedOperationException(); }
	public void handleShoulderEntities() { throw new UnsupportedOperationException(); }
	private void playShoulderEntitySound(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public boolean mountOntoShoulder(NbtCompound shoulderNbt) { throw new UnsupportedOperationException(); }
	protected void dropShoulderEntities() { throw new UnsupportedOperationException(); }
	private void spawnShoulderEntity(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public void onLanding() { throw new UnsupportedOperationException(); }
	public void tickFallStartPos() { throw new UnsupportedOperationException(); }
	public void tickVehicleInLavaRiding() { throw new UnsupportedOperationException(); }
	private void updateScores(ScoreboardCriterion criterion, int score) { throw new UnsupportedOperationException(); }
	public void onDeath(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	private void forgiveMobAnger() { throw new UnsupportedOperationException(); }
	public void updateKilledAdvancementCriterion(Entity entityKilled, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	private void updateScoreboardScore(ScoreHolder targetScoreHolder, ScoreHolder aboutScoreHolder, ScoreboardCriterion[] criterions) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean shouldDamagePlayer(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private boolean isPvpEnabled() { throw new UnsupportedOperationException(); }
	public TeleportTarget getRespawnTarget(boolean alive, TeleportTarget.PostDimensionTransition postDimensionTransition) { throw new UnsupportedOperationException(); }
	public boolean canReceiveWaypoints() { throw new UnsupportedOperationException(); }
	protected void updateAttribute(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	private static Optional<ServerPlayerEntity.RespawnPos> findRespawnPosition(ServerWorld world, ServerPlayerEntity.Respawn respawn, boolean bl) { throw new UnsupportedOperationException(); }
	public void detachForDimensionChange() { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity teleportTo(TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	public void rotate(float yaw, boolean relativeYaw, float pitch, boolean relativePitch) { throw new UnsupportedOperationException(); }
	private void worldChanged(ServerWorld origin) { throw new UnsupportedOperationException(); }
	public boolean canBeSpectated(ServerPlayerEntity spectator) { throw new UnsupportedOperationException(); }
	public void sendPickup(Entity item, int count) { throw new UnsupportedOperationException(); }
	public Either<PlayerEntity.SleepFailureReason, Unit> trySleep(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void sleep(BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean isBedWithinRange(BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	private boolean isBedWithinRange(BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean isBedObstructed(BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public void wakeUp(boolean skipSleepTimer, boolean updateSleepingPlayers) { throw new UnsupportedOperationException(); }
	public boolean isInvulnerableTo(ServerWorld world, DamageSource source) { throw new UnsupportedOperationException(); }
	protected void applyMovementEffects(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	public void onExplodedBy(Entity entity) { throw new UnsupportedOperationException(); }
	protected void tickCramming() { throw new UnsupportedOperationException(); }
	public void openEditSignScreen(SignBlockEntity sign, boolean front) { throw new UnsupportedOperationException(); }
	public void openDialog(RegistryEntry<Dialog> dialog) { throw new UnsupportedOperationException(); }
	private void incrementScreenHandlerSyncId() { throw new UnsupportedOperationException(); }
	public OptionalInt openHandledScreen(NamedScreenHandlerFactory factory) { throw new UnsupportedOperationException(); }
	public void sendTradeOffers(int syncId, TradeOfferList offers, int levelProgress, int experience, boolean leveled, boolean refreshable) { throw new UnsupportedOperationException(); }
	public void openHorseInventory(AbstractHorseEntity horse, Inventory inventory) { throw new UnsupportedOperationException(); }
	public void openNautilusInventory(AbstractNautilusEntity nautilus, Inventory inventory) { throw new UnsupportedOperationException(); }
	public void useBook(ItemStack book, Hand hand) { throw new UnsupportedOperationException(); }
	public void openCommandBlockScreen(CommandBlockBlockEntity commandBlock) { throw new UnsupportedOperationException(); }
	public void closeHandledScreen() { throw new UnsupportedOperationException(); }
	public void onHandledScreenClosed() { throw new UnsupportedOperationException(); }
	public void tickRiding() { throw new UnsupportedOperationException(); }
	public void increaseTravelMotionStats(double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	private void increaseRidingMotionStats(double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	private static boolean isZero(double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	public void increaseStat(Stat<?> stat, int amount) { throw new UnsupportedOperationException(); }
	public void resetStat(Stat<?> stat) { throw new UnsupportedOperationException(); }
	public int unlockRecipes(Collection<RecipeEntry<?>> recipes) { throw new UnsupportedOperationException(); }
	public void onRecipeCrafted(RecipeEntry<?> recipe, List<ItemStack> ingredients) { throw new UnsupportedOperationException(); }
	public void unlockRecipes(List<RegistryKey<Recipe<?>>> recipes) { throw new UnsupportedOperationException(); }
	public int lockRecipes(Collection<RecipeEntry<?>> recipes) { throw new UnsupportedOperationException(); }
	public void jump() { throw new UnsupportedOperationException(); }
	public void addExperience(int experience) { throw new UnsupportedOperationException(); }
	public void onDisconnect() { throw new UnsupportedOperationException(); }
	public boolean isDisconnected() { throw new UnsupportedOperationException(); }
	public void markHealthDirty() { throw new UnsupportedOperationException(); }
	public void sendMessage(Text message, boolean overlay) { throw new UnsupportedOperationException(); }
	protected void consumeItem() { throw new UnsupportedOperationException(); }
	public void lookAt(EntityAnchorArgumentType.EntityAnchor anchorPoint, Vec3d target) { throw new UnsupportedOperationException(); }
	public void lookAtEntity(EntityAnchorArgumentType.EntityAnchor anchorPoint, Entity targetEntity, EntityAnchorArgumentType.EntityAnchor targetAnchor) { throw new UnsupportedOperationException(); }
	public void copyFrom(ServerPlayerEntity oldPlayer, boolean alive) { throw new UnsupportedOperationException(); }
	private void copyInventoryAndExperience(PlayerEntity playerEntity) { throw new UnsupportedOperationException(); }
	protected void onStatusEffectApplied(StatusEffectInstance effect, Entity source) { throw new UnsupportedOperationException(); }
	protected void onStatusEffectUpgraded(StatusEffectInstance effect, boolean reapplyEffect, Entity source) { throw new UnsupportedOperationException(); }
	protected void onStatusEffectsRemoved(Collection<StatusEffectInstance> effects) { throw new UnsupportedOperationException(); }
	public void requestTeleport(double destX, double destY, double destZ) { throw new UnsupportedOperationException(); }
	public void requestTeleportOffset(double offsetX, double offsetY, double offsetZ) { throw new UnsupportedOperationException(); }
	public boolean teleport(ServerWorld world, double destX, double destY, double destZ, Set<PositionFlag> flags, float yaw, float pitch, boolean resetCamera) { throw new UnsupportedOperationException(); }
	public void refreshPositionAfterTeleport(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void addCritParticles(Entity target) { throw new UnsupportedOperationException(); }
	public void addEnchantedHitParticles(Entity target) { throw new UnsupportedOperationException(); }
	public void sendAbilitiesUpdate() { throw new UnsupportedOperationException(); }
	public ServerWorld getEntityWorld() { throw new UnsupportedOperationException(); }
	public boolean changeGameMode(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public GameMode getGameMode() { throw new UnsupportedOperationException(); }
	public CommandOutput getCommandOutput() { throw new UnsupportedOperationException(); }
	public ServerCommandSource getCommandSource() { throw new UnsupportedOperationException(); }
	public void sendMessage(Text message) { throw new UnsupportedOperationException(); }
	public void sendMessageToClient(Text message, boolean overlay) { throw new UnsupportedOperationException(); }
	public void sendChatMessage(SentMessage message, boolean filterMaskEnabled, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	public String getIp() { throw new UnsupportedOperationException(); }
	public void setClientOptions(SyncedClientOptions clientOptions) { throw new UnsupportedOperationException(); }
	public SyncedClientOptions getClientOptions() { throw new UnsupportedOperationException(); }
	public boolean areClientChatColorsEnabled() { throw new UnsupportedOperationException(); }
	public ChatVisibility getClientChatVisibility() { throw new UnsupportedOperationException(); }
	private boolean acceptsMessage(boolean overlay) { throw new UnsupportedOperationException(); }
	private boolean acceptsChatMessage() { throw new UnsupportedOperationException(); }
	public int getViewDistance() { throw new UnsupportedOperationException(); }
	public void sendServerMetadata(ServerMetadata metadata) { throw new UnsupportedOperationException(); }
	public PermissionPredicate getPermissions() { throw new UnsupportedOperationException(); }
	public void updateLastActionTime() { throw new UnsupportedOperationException(); }
	public ServerStatHandler getStatHandler() { throw new UnsupportedOperationException(); }
	public ServerRecipeBook getRecipeBook() { throw new UnsupportedOperationException(); }
	protected void updatePotionVisibility() { throw new UnsupportedOperationException(); }
	public Entity getCameraEntity() { throw new UnsupportedOperationException(); }
	public void setCameraEntity(Entity entity) { throw new UnsupportedOperationException(); }
	protected void tickPortalCooldown() { throw new UnsupportedOperationException(); }
	public void attack(Entity target) { throw new UnsupportedOperationException(); }
	public long getLastActionTime() { throw new UnsupportedOperationException(); }
	public Text getPlayerListName() { throw new UnsupportedOperationException(); }
	public int getPlayerListOrder() { throw new UnsupportedOperationException(); }
	public void swingHand(Hand hand) { throw new UnsupportedOperationException(); }
	public boolean isInTeleportationState() { throw new UnsupportedOperationException(); }
	public void onTeleportationDone() { throw new UnsupportedOperationException(); }
	public PlayerAdvancementTracker getAdvancementTracker() { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity.Respawn getRespawn() { throw new UnsupportedOperationException(); }
	public void setSpawnPointFrom(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void setSpawnPoint(ServerPlayerEntity.Respawn respawn, boolean sendMessage) { throw new UnsupportedOperationException(); }
	public ChunkSectionPos getWatchedSection() { throw new UnsupportedOperationException(); }
	public void setWatchedSection(ChunkSectionPos section) { throw new UnsupportedOperationException(); }
	public ChunkFilter getChunkFilter() { throw new UnsupportedOperationException(); }
	public void setChunkFilter(ChunkFilter chunkFilter) { throw new UnsupportedOperationException(); }
	public ItemEntity dropItem(ItemStack stack, boolean dropAtSelf, boolean retainOwnership) { throw new UnsupportedOperationException(); }
	public TextStream getTextStream() { throw new UnsupportedOperationException(); }
	public void setServerWorld(ServerWorld world) { throw new UnsupportedOperationException(); }
	private static GameMode gameModeFromData(ReadView view, String key) { throw new UnsupportedOperationException(); }
	private GameMode getServerGameMode(GameMode backupGameMode) { throw new UnsupportedOperationException(); }
	private void writeGameModeData(WriteView view) { throw new UnsupportedOperationException(); }
	public boolean shouldFilterText() { throw new UnsupportedOperationException(); }
	public boolean shouldFilterMessagesSentTo(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canModifyAt(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void tickItemStackUsage(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void dropSelectedItem(boolean entireStack) { throw new UnsupportedOperationException(); }
	public void giveOrDropStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean allowsServerListing() { throw new UnsupportedOperationException(); }
	public Optional<SculkShriekerWarningManager> getSculkShriekerWarningManager() { throw new UnsupportedOperationException(); }
	public void setSpawnExtraParticlesOnFall(boolean spawnExtraParticlesOnFall) { throw new UnsupportedOperationException(); }
	public void triggerItemPickedUpByEntityCriteria(ItemEntity item) { throw new UnsupportedOperationException(); }
	public void setSession(PublicPlayerSession session) { throw new UnsupportedOperationException(); }
	public PublicPlayerSession getSession() { throw new UnsupportedOperationException(); }
	public void tiltScreen(double deltaX, double deltaZ) { throw new UnsupportedOperationException(); }
	public boolean startRiding(Entity entity, boolean force, boolean emitEvent) { throw new UnsupportedOperationException(); }
	public void dismountVehicle() { throw new UnsupportedOperationException(); }
	public CommonPlayerSpawnInfo createCommonPlayerSpawnInfo(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void setStartRaidPos(BlockPos startRaidPos) { throw new UnsupportedOperationException(); }
	public void clearStartRaidPos() { throw new UnsupportedOperationException(); }
	public BlockPos getStartRaidPos() { throw new UnsupportedOperationException(); }
	public Vec3d getMovement() { throw new UnsupportedOperationException(); }
	public Vec3d getKineticAttackMovement() { throw new UnsupportedOperationException(); }
	public void setMovement(Vec3d movement) { throw new UnsupportedOperationException(); }
	protected float getDamageAgainst(Entity target, float baseDamage, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void sendEquipmentBreakStatus(Item item, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public PlayerInput getPlayerInput() { throw new UnsupportedOperationException(); }
	public void setPlayerInput(PlayerInput playerInput) { throw new UnsupportedOperationException(); }
	public Vec3d getInputVelocityForMinecart() { throw new UnsupportedOperationException(); }
	public void addEnderPearl(EnderPearlEntity enderPearl) { throw new UnsupportedOperationException(); }
	public void removeEnderPearl(EnderPearlEntity enderPearl) { throw new UnsupportedOperationException(); }
	public Set<EnderPearlEntity> getEnderPearls() { throw new UnsupportedOperationException(); }
	public NbtCompound getLeftShoulderNbt() { throw new UnsupportedOperationException(); }
	protected void setLeftShoulderNbt(NbtCompound leftShoulderNbt) { throw new UnsupportedOperationException(); }
	public NbtCompound getRightShoulderNbt() { throw new UnsupportedOperationException(); }
	protected void setRightShoulderNbt(NbtCompound rightShoulderNbt) { throw new UnsupportedOperationException(); }
	public long handleThrownEnderPearl(EnderPearlEntity enderPearl) { throw new UnsupportedOperationException(); }
	public static long addEnderPearlTicket(ServerWorld world, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void setSubscribedTypes(Set<DebugSubscriptionType<?>> subscribedTypes) { throw new UnsupportedOperationException(); }
	public Set<DebugSubscriptionType<?>> getSubscribedTypes() { throw new UnsupportedOperationException(); }
	public record Respawn(WorldProperties.SpawnPoint respawnData, boolean forced) {
		public static Codec<ServerPlayerEntity.Respawn> CODEC;
		static RegistryKey<World> getDimension(ServerPlayerEntity.Respawn respawn) { throw new UnsupportedOperationException(); }
		public boolean posEquals(ServerPlayerEntity.Respawn respawn) { throw new UnsupportedOperationException(); }
	}
	record RespawnPos(Vec3d pos, float yaw, float pitch) {
		public static ServerPlayerEntity.RespawnPos fromCurrentPos(Vec3d respawnPos, BlockPos currentPos, float f) { throw new UnsupportedOperationException(); }
		private static float getYaw(Vec3d respawnPos, BlockPos currentPos) { throw new UnsupportedOperationException(); }
	}
	public record SavePos(Optional<RegistryKey<World>> dimension, Optional<Vec3d> position, Optional<Vec2f> rotation) {
		public static MapCodec<ServerPlayerEntity.SavePos> CODEC;
		public static ServerPlayerEntity.SavePos EMPTY;
	}
	public ServerPlayerEntity() {}
}
