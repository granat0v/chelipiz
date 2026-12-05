package net.minecraft.client.network;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.hash.HashCode;
import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.block.entity.CommandBlockBlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.screen.*;
import net.minecraft.client.gui.screen.dialog.DialogNetworkAccess;
import net.minecraft.client.gui.screen.ingame.*;
import net.minecraft.client.gui.screen.recipebook.RecipeBookProvider;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.particle.ItemPickupParticle;
import net.minecraft.client.recipebook.ClientRecipeBook;
import net.minecraft.client.recipebook.ClientRecipeManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.search.SearchManager;
import net.minecraft.client.sound.*;
import net.minecraft.client.toast.RecipeToast;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.world.ClientChunkLoadProgress;
import net.minecraft.client.world.ClientWaypointHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.world.DataCache;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.SignedArgumentList;
import net.minecraft.command.permission.Permission;
import net.minecraft.command.permission.PermissionCheck;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.command.suggestion.SuggestionProviders;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.GuardianEntity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.AbstractNautilusEntity;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.entity.passive.SnifferEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.ExplosiveProjectileEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.ExperimentalMinecartController;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.FuelRegistry;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapState;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.encryption.*;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.listener.TickablePacketListener;
import net.minecraft.network.message.*;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.ClientOptionsC2SPacket;
import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
import net.minecraft.network.packet.c2s.play.*;
import net.minecraft.network.packet.s2c.common.SynchronizeTagsS2CPacket;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
import net.minecraft.network.state.ConfigurationStates;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.recipe.NetworkRecipeId;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.recipe.display.CuttingRecipeDisplay;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagPacketSerializer;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.scoreboard.*;
import net.minecraft.screen.*;
import net.minecraft.screen.sync.ComponentChangesHash;
import net.minecraft.server.command.CommandManager;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stat;
import net.minecraft.stat.StatHandler;
import net.minecraft.storage.NbtReadView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.HashCodeOps;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.light.LightingProvider;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.tick.TickManager;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.lang.ref.WeakReference;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public class ClientPlayNetworkHandler extends ClientCommonNetworkHandler implements ClientPlayPacketListener, TickablePacketListener {
	private static Logger LOGGER;
	private static Text UNSECURE_SERVER_TOAST_TITLE;
	private static Text UNSECURE_SERVER_TOAST_TEXT;
	private static Text INVALID_PACKET_TEXT;
	private static Text RECONFIGURING_TEXT;
	private static Text BAD_CHAT_INDEX_TEXT;
	private static Text CONFIRM_COMMAND_TITLE_TEXT;
	private static Text CONFIRM_RUN_COMMAND_TEXT;
	private static Text CONFIRM_SUGGEST_COMMAND_TEXT;
	private static int ACKNOWLEDGMENT_BATCH_SIZE;
	public static int CHUNK_BATCH_SIZE;
	private static Permission RESTRICTED_PERMISSION;
	static PermissionCheck RESTRICTED_PERMISSION_CHECK;
	private static PermissionPredicate RESTRICTED_PERMISSION_PREDICATE;
	private static CommandTreeS2CPacket.NodeFactory<ClientCommandSource> COMMAND_NODE_FACTORY;
	private GameProfile profile;
	private ClientWorld world;
	private ClientWorld.Properties worldProperties;
	private Map<UUID, PlayerListEntry> playerListEntries;
	private Set<PlayerListEntry> listedPlayerListEntries;
	private ClientAdvancementManager advancementHandler;
	private ClientCommandSource commandSource;
	private ClientCommandSource restrictedCommandSource;
	private DataQueryHandler dataQueryHandler;
	private int chunkLoadDistance;
	private int simulationDistance;
	private Random random;
	private CommandDispatcher<ClientCommandSource> commandDispatcher;
	private ClientRecipeManager recipeManager;
	private UUID sessionId;
	private Set<RegistryKey<World>> worldKeys;
	private DynamicRegistryManager.Immutable combinedDynamicRegistries;
	private FeatureSet enabledFeatures;
	private BrewingRecipeRegistry brewingRecipeRegistry;
	private FuelRegistry fuelRegistry;
	private ComponentChangesHash.ComponentHasher componentHasher;
	private OptionalInt removedPlayerVehicleId;
	private ClientPlayerSession session;
	private MessageChain.Packer messagePacker;
	private int globalChatMessageIndex;
	private LastSeenMessagesCollector lastSeenMessagesCollector;
	private MessageSignatureStorage signatureStorage;
	private CompletableFuture<Optional<PlayerKeyPair>> profileKeyPairFuture;
	private SyncedClientOptions syncedOptions;
	private ChunkBatchSizeCalculator chunkBatchSizeCalculator;
	private PingMeasurer pingMeasurer;
	private ClientDebugSubscriptionManager debugSubscriptionManager;
	private ClientChunkLoadProgress chunkLoadProgress;
	private boolean secureChatEnforced;
	private boolean worldCleared;
	private Scoreboard scoreboard;
	private ClientWaypointHandler waypointHandler;
	private SearchManager searchManager;
	private List<WeakReference<DataCache<?, ?>>> cachedData;
	private boolean playerLoaded;
	public ClientPlayNetworkHandler(MinecraftClient client, ClientConnection clientConnection, ClientConnectionState clientConnectionState) { throw new UnsupportedOperationException(); }
	public ClientCommandSource getCommandSource() { throw new UnsupportedOperationException(); }
	public void unloadWorld() { throw new UnsupportedOperationException(); }
	public void clearWorld() { throw new UnsupportedOperationException(); }
	private void clearCachedData() { throw new UnsupportedOperationException(); }
	public RecipeManager getRecipeManager() { throw new UnsupportedOperationException(); }
	public void onGameJoin(GameJoinS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntitySpawn(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	private Entity createEntity(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	private void playSpawnSound(Entity entity) { throw new UnsupportedOperationException(); }
	public void onEntityVelocityUpdate(EntityVelocityUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntityTrackerUpdate(EntityTrackerUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntityPositionSync(EntityPositionSyncS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntityPosition(EntityPositionS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onUpdateTickRate(UpdateTickRateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onTickStep(TickStepS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onUpdateSelectedSlot(UpdateSelectedSlotS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntity(EntityS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onMoveMinecartAlongTrack(MoveMinecartAlongTrackS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntitySetHeadYaw(EntitySetHeadYawS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntitiesDestroy(EntitiesDestroyS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerPositionLook(PlayerPositionLookS2CPacket packet) { throw new UnsupportedOperationException(); }
	private static boolean setPosition(EntityPosition pos, Set<PositionFlag> flags, Entity entity, boolean bl) { throw new UnsupportedOperationException(); }
	public void onPlayerRotation(PlayerRotationS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onChunkDeltaUpdate(ChunkDeltaUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onChunkData(ChunkDataS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onChunkBiomeData(ChunkBiomeDataS2CPacket packet) { throw new UnsupportedOperationException(); }
	private void loadChunk(int x, int z, ChunkData chunkData) { throw new UnsupportedOperationException(); }
	private void scheduleRenderChunk(WorldChunk chunk, int x, int z) { throw new UnsupportedOperationException(); }
	public void onUnloadChunk(UnloadChunkS2CPacket packet) { throw new UnsupportedOperationException(); }
	private void unloadChunk(UnloadChunkS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onBlockUpdate(BlockUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEnterReconfiguration(EnterReconfigurationS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onItemPickupAnimation(ItemPickupAnimationS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onGameMessage(GameMessageS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onChatMessage(ChatMessageS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onProfilelessChatMessage(ProfilelessChatMessageS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onRemoveMessage(RemoveMessageS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntityAnimation(EntityAnimationS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onDamageTilt(DamageTiltS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onWorldTimeUpdate(WorldTimeUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerSpawnPosition(PlayerSpawnPositionS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntityPassengersSet(EntityPassengersSetS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntityAttach(EntityAttachS2CPacket packet) { throw new UnsupportedOperationException(); }
	private static ItemStack getActiveDeathProtector(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onEntityStatus(EntityStatusS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntityDamage(EntityDamageS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onHealthUpdate(HealthUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onExperienceBarUpdate(ExperienceBarUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerRespawn(PlayerRespawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	private LevelLoadingScreen.WorldEntryReason getWorldEntryReason(boolean dead, RegistryKey<World> from, RegistryKey<World> to) { throw new UnsupportedOperationException(); }
	public void onExplosion(ExplosionS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onOpenMountScreen(OpenMountScreenS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onOpenScreen(OpenScreenS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onScreenHandlerSlotUpdate(ScreenHandlerSlotUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSetCursorItem(SetCursorItemS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSetPlayerInventory(SetPlayerInventoryS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onInventory(InventoryS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSignEditorOpen(SignEditorOpenS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onBlockEntityUpdate(BlockEntityUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onScreenHandlerPropertyUpdate(ScreenHandlerPropertyUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntityEquipmentUpdate(EntityEquipmentUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCloseScreen(CloseScreenS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onBlockEvent(BlockEventS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onBlockBreakingProgress(BlockBreakingProgressS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onGameStateChange(GameStateChangeS2CPacket packet) { throw new UnsupportedOperationException(); }
	private void startWorldLoading(ClientPlayerEntity player, ClientWorld world, LevelLoadingScreen.WorldEntryReason reason) { throw new UnsupportedOperationException(); }
	public void onMapUpdate(MapUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onWorldEvent(WorldEventS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onAdvancements(AdvancementUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSelectAdvancementTab(SelectAdvancementTabS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCommandTree(CommandTreeS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onStopSound(StopSoundS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCommandSuggestions(CommandSuggestionsS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSynchronizeRecipes(SynchronizeRecipesS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onLookAt(LookAtS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onNbtQueryResponse(NbtQueryResponseS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onStatistics(StatisticsS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onRecipeBookAdd(RecipeBookAddS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onRecipeBookRemove(RecipeBookRemoveS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onRecipeBookSettings(RecipeBookSettingsS2CPacket packet) { throw new UnsupportedOperationException(); }
	private void refreshRecipeBook(ClientRecipeBook recipeBook) { throw new UnsupportedOperationException(); }
	public void onEntityStatusEffect(EntityStatusEffectS2CPacket packet) { throw new UnsupportedOperationException(); }
	private <T>Registry.PendingTagLoad<T> startTagReload(RegistryKey<? extends Registry<? extends T>> registryRef, TagPacketSerializer.Serialized serialized) { throw new UnsupportedOperationException(); }
	public void onSynchronizeTags(SynchronizeTagsS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEndCombat(EndCombatS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEnterCombat(EnterCombatS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onDeathMessage(DeathMessageS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onDifficulty(DifficultyS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSetCameraEntity(SetCameraEntityS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onWorldBorderInitialize(WorldBorderInitializeS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onWorldBorderCenterChanged(WorldBorderCenterChangedS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onWorldBorderInterpolateSize(WorldBorderInterpolateSizeS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onWorldBorderSizeChanged(WorldBorderSizeChangedS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onWorldBorderWarningBlocksChanged(WorldBorderWarningBlocksChangedS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onWorldBorderWarningTimeChanged(WorldBorderWarningTimeChangedS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onTitleClear(ClearTitleS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onServerMetadata(ServerMetadataS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onChatSuggestions(ChatSuggestionsS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onOverlayMessage(OverlayMessageS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onTitle(TitleS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSubtitle(SubtitleS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onTitleFade(TitleFadeS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerListHeader(PlayerListHeaderS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onRemoveEntityStatusEffect(RemoveEntityStatusEffectS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerRemove(PlayerRemoveS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerList(PlayerListS2CPacket packet) { throw new UnsupportedOperationException(); }
	private void handlePlayerListAction(PlayerListS2CPacket.Action action, PlayerListS2CPacket.Entry receivedEntry, PlayerListEntry currentEntry) { throw new UnsupportedOperationException(); }
	private void setPublicSession(PlayerListS2CPacket.Entry receivedEntry, PlayerListEntry currentEntry) { throw new UnsupportedOperationException(); }
	private boolean isSecureChatEnforced() { throw new UnsupportedOperationException(); }
	public void onPlayerAbilities(PlayerAbilitiesS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlaySound(PlaySoundS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlaySoundFromEntity(PlaySoundFromEntityS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onBossBar(BossBarS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCooldownUpdate(CooldownUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onVehicleMove(VehicleMoveS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onOpenWrittenBook(OpenWrittenBookS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCustomPayload(CustomPayload payload) { throw new UnsupportedOperationException(); }
	private void warnOnUnknownPayload(CustomPayload payload) { throw new UnsupportedOperationException(); }
	public void onScoreboardObjectiveUpdate(ScoreboardObjectiveUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onScoreboardScoreUpdate(ScoreboardScoreUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onScoreboardScoreReset(ScoreboardScoreResetS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onScoreboardDisplay(ScoreboardDisplayS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onTeam(TeamS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onParticle(ParticleS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntityAttributes(EntityAttributesS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCraftFailedResponse(CraftFailedResponseS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onLightUpdate(LightUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	private void readLightData(int x, int z, LightData data, boolean scheduleBlockRenders) { throw new UnsupportedOperationException(); }
	public void onSetTradeOffers(SetTradeOffersS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onChunkLoadDistance(ChunkLoadDistanceS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSimulationDistance(SimulationDistanceS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onChunkRenderDistanceCenter(ChunkRenderDistanceCenterS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerActionResponse(PlayerActionResponseS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onBundle(BundleS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onProjectilePower(ProjectilePowerS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onStartChunkSend(StartChunkSendS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onChunkSent(ChunkSentS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onDebugSample(DebugSampleS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPingResult(PingResultS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onTestInstanceBlockStatus(TestInstanceBlockStatusS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onWaypoint(WaypointS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onChunkValueDebug(ChunkValueDebugS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onBlockValueDebug(BlockValueDebugS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEntityValueDebug(EntityValueDebugS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onEventDebug(EventDebugS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onGameTestHighlightPos(GameTestHighlightPosS2CPacket packet) { throw new UnsupportedOperationException(); }
	private void updateLighting(int chunkX, int chunkZ, LightingProvider provider, LightType type, BitSet inited, BitSet uninited, Iterator<byte[]> nibbles, boolean scheduleBlockRenders) { throw new UnsupportedOperationException(); }
	public ClientConnection getConnection() { throw new UnsupportedOperationException(); }
	public boolean isConnectionOpen() { throw new UnsupportedOperationException(); }
	public Collection<PlayerListEntry> getListedPlayerListEntries() { throw new UnsupportedOperationException(); }
	public Collection<PlayerListEntry> getPlayerList() { throw new UnsupportedOperationException(); }
	public Collection<UUID> getPlayerUuids() { throw new UnsupportedOperationException(); }
	public PlayerListEntry getPlayerListEntry(UUID uuid) { throw new UnsupportedOperationException(); }
	public PlayerListEntry getPlayerListEntry(String profileName) { throw new UnsupportedOperationException(); }
	public Map<UUID, PlayerListEntry> getSeenPlayers() { throw new UnsupportedOperationException(); }
	public PlayerListEntry getCaseInsensitivePlayerInfo(String name) { throw new UnsupportedOperationException(); }
	public GameProfile getProfile() { throw new UnsupportedOperationException(); }
	public ClientAdvancementManager getAdvancementHandler() { throw new UnsupportedOperationException(); }
	public CommandDispatcher<ClientCommandSource> getCommandDispatcher() { throw new UnsupportedOperationException(); }
	public ClientWorld getWorld() { throw new UnsupportedOperationException(); }
	public DataQueryHandler getDataQueryHandler() { throw new UnsupportedOperationException(); }
	public UUID getSessionId() { throw new UnsupportedOperationException(); }
	public Set<RegistryKey<World>> getWorldKeys() { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager.Immutable getRegistryManager() { throw new UnsupportedOperationException(); }
	public void acknowledge(MessageSignatureData signature, boolean displayed) { throw new UnsupportedOperationException(); }
	private void sendAcknowledgment() { throw new UnsupportedOperationException(); }
	public void sendChatMessage(String content) { throw new UnsupportedOperationException(); }
	public void sendChatCommand(String command) { throw new UnsupportedOperationException(); }
	public void runClickEventCommand(String command, Screen afterActionScreen) { throw new UnsupportedOperationException(); }
	private ClientPlayNetworkHandler.CommandRunResult parseCommand(String command) { throw new UnsupportedOperationException(); }
	private static boolean validate(ParseResults<?> parseResults) { throw new UnsupportedOperationException(); }
	private void openConfirmCommandScreen(String command, String message, Text yesText, Runnable action) { throw new UnsupportedOperationException(); }
	private void openConfirmRunCommandScreen(String command, String message, Screen screenAfterRun) { throw new UnsupportedOperationException(); }
	private void suggestCommand(String command, String message, Screen afterActionScreen) { throw new UnsupportedOperationException(); }
	public void syncOptions(SyncedClientOptions newOptions) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void setPlayerLoaded() { throw new UnsupportedOperationException(); }
	public void fetchProfileKey() { throw new UnsupportedOperationException(); }
	private void updateKeyPair(PlayerKeyPair keyPair) { throw new UnsupportedOperationException(); }
	protected DialogNetworkAccess createDialogNetworkAccess() { throw new UnsupportedOperationException(); }
	public ServerInfo getServerInfo() { throw new UnsupportedOperationException(); }
	public FeatureSet getEnabledFeatures() { throw new UnsupportedOperationException(); }
	public boolean hasFeature(FeatureSet feature) { throw new UnsupportedOperationException(); }
	public Scoreboard getScoreboard() { throw new UnsupportedOperationException(); }
	public BrewingRecipeRegistry getBrewingRecipeRegistry() { throw new UnsupportedOperationException(); }
	public FuelRegistry getFuelRegistry() { throw new UnsupportedOperationException(); }
	public void refreshSearchManager() { throw new UnsupportedOperationException(); }
	public SearchManager getSearchManager() { throw new UnsupportedOperationException(); }
	public void registerForCleaning(DataCache<?, ?> dataCache) { throw new UnsupportedOperationException(); }
	public ComponentChangesHash.ComponentHasher getComponentHasher() { throw new UnsupportedOperationException(); }
	public ClientWaypointHandler getWaypointHandler() { throw new UnsupportedOperationException(); }
	public DebugDataStore getDebugDataStore() { throw new UnsupportedOperationException(); }
	public boolean isPlayerLoaded() { throw new UnsupportedOperationException(); }
	private void setPlayerLoadedState(boolean loaded) { throw new UnsupportedOperationException(); }
	static enum CommandRunResult {
		NO_ISSUES, PARSE_ERRORS, SIGNATURE_REQUIRED, PERMISSIONS_REQUIRED;
	}
	public ClientPlayNetworkHandler() {}
}
