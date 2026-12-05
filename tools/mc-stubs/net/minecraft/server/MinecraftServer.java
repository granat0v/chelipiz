package net.minecraft.server;

import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import com.mojang.datafixers.DataFixer;
import com.mojang.jtracy.DiscontinuousFrame;
import com.mojang.jtracy.TracyClient;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import net.fabricmc.fabric.api.resource.v1.DataResourceStore;
import net.fabricmc.fabric.impl.resource.DataResourceStoreImpl;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.command.DataCommandStorage;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.entity.boss.BossBarManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.FuelRegistry;
import net.minecraft.nbt.NbtElement;
import net.minecraft.network.PacketApplyBatcher;
import net.minecraft.network.QueryableServer;
import net.minecraft.network.encryption.NetworkEncryptionException;
import net.minecraft.network.encryption.NetworkEncryptionUtils;
import net.minecraft.network.message.MessageDecorator;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.obfuscate.DontObfuscate;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.recipe.ServerRecipeManager;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.TagGroupLoader;
import net.minecraft.resource.*;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.scoreboard.ScoreboardState;
import net.minecraft.scoreboard.ServerScoreboard;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.CommandOutput;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.debug.SubscriberTracker;
import net.minecraft.server.dedicated.management.ActivityNotifier;
import net.minecraft.server.dedicated.management.listener.CompositeManagementListener;
import net.minecraft.server.filter.TextStream;
import net.minecraft.server.function.CommandFunctionManager;
import net.minecraft.server.network.*;
import net.minecraft.server.world.*;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.test.TestManager;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.crash.*;
import net.minecraft.util.function.Finishable;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.RandomSequencesState;
import net.minecraft.util.path.PathUtil;
import net.minecraft.util.profiler.*;
import net.minecraft.util.profiler.log.DebugSampleLog;
import net.minecraft.util.profiling.jfr.FlightProfiler;
import net.minecraft.util.profiling.jfr.InstanceType;
import net.minecraft.util.thread.ReentrantThreadExecutor;
import net.minecraft.village.ZombieSiegeManager;
import net.minecraft.world.*;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.ChunkLoadMap;
import net.minecraft.world.chunk.ChunkLoadProgress;
import net.minecraft.world.chunk.ChunkLoadingCounter;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.feature.MiscConfiguredFeatures;
import net.minecraft.world.level.LevelInfo;
import net.minecraft.world.level.ServerWorldProperties;
import net.minecraft.world.level.UnmodifiableLevelProperties;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.rule.GameRule;
import net.minecraft.world.rule.GameRuleVisitor;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.spawner.CatSpawner;
import net.minecraft.world.spawner.PatrolSpawner;
import net.minecraft.world.spawner.PhantomSpawner;
import net.minecraft.world.spawner.SpecialSpawner;
import net.minecraft.world.storage.StorageKey;
import net.minecraft.world.timer.stopwatch.StopwatchPersistentState;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.io.IOException;
import java.io.Writer;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.net.Proxy;
import java.nio.file.FileStore;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class MinecraftServer extends ReentrantThreadExecutor<ServerTask> implements QueryableServer, CommandOutput, ChunkErrorHandler, DataResourceStore {
	private static Logger LOGGER;
	public static String VANILLA;
	private static float TICK_TIME_EMA_DECAY;
	private static int TICK_TIMES_ARRAY_SIZE;
	private static long OVERLOAD_THRESHOLD_NANOS;
	private static int TICKS_PER_SECOND;
	private static long OVERLOAD_WARNING_INTERVAL_NANOS;
	private static long PLAYER_SAMPLE_UPDATE_INTERVAL_NANOS;
	private static long PREPARE_START_REGION_TICK_DELAY_NANOS;
	private static int DEFAULT_SPAWN_PROTECTION_RADIUS;
	private static int MAX_PLAYER_SAMPLE_COUNT;
	private static int RECENT_TICK_TIMES_WINDOW;
	private static int NETWORK_COMPRESSION_THRESHOLD;
	private static int MAX_CHAINED_NEIGHBOR_UPDATES;
	private static int FAVICON_SIZE;
	private static long MIN_CHUNK_REPORT_DISK_SPACE;
	public static int MAX_OP_PERMISSION_LEVEL;
	public static int MAX_WORLD_BORDER_RADIUS;
	public static LevelInfo DEMO_LEVEL_INFO;
	public static PlayerConfigEntry ANONYMOUS_PLAYER_PROFILE;
	private static AtomicReference< RuntimeException> WORLD_GEN_EXCEPTION;
	protected LevelStorage.Session session;
	protected PlayerSaveHandler saveHandler;
	protected SaveProperties saveProperties;
	protected Proxy proxy;
	protected ApiServices apiServices;
	private List<Runnable> serverGuiTickables;
	private Recorder recorder;
	private Consumer<ProfileResult> recorderResultConsumer;
	private Consumer<Path> recorderDumpConsumer;
	private boolean needsRecorderSetup;
	private MinecraftServer.DebugStart debugStart;
	private boolean needsDebugSetup;
	private ServerNetworkIo networkIo;
	private ChunkLoadProgress chunkLoadProgress;
	private ServerMetadata metadata;
	private ServerMetadata.Favicon favicon;
	private Random random;
	private DataFixer dataFixer;
	private String serverIp;
	private int serverPort;
	private CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries;
	private Map<RegistryKey<World>, ServerWorld> worlds;
	private PlayerManager playerManager;
	private boolean running;
	private boolean stopped;
	private int ticks;
	private int ticksUntilAutosave;
	private boolean onlineMode;
	private boolean preventProxyConnections;
	private String motd;
	private int playerIdleTimeout;
	private long[] tickTimes;
	private long recentTickTimesNanos;
	private KeyPair keyPair;
	private GameProfile hostProfile;
	private boolean demo;
	private boolean loading;
	private long lastOverloadWarningNanos;
	private CompositeManagementListener managementListener;
	private ActivityNotifier activityNotifier;
	private long lastPlayerSampleUpdate;
	private Thread serverThread;
	private long lastFullTickLogTime;
	private long tasksStartTime;
	private long waitTime;
	private long tickStartTimeNanos;
	private boolean waitingForNextTick;
	private long tickEndTimeNanos;
	private boolean hasJustExecutedTask;
	private ResourcePackManager dataPackManager;
	private ServerScoreboard scoreboard;
	private StopwatchPersistentState stopwatchPersistentState;
	private DataCommandStorage dataCommandStorage;
	private BossBarManager bossBarManager;
	private CommandFunctionManager commandFunctionManager;
	private boolean enforceWhitelist;
	private boolean useAllowlist;
	private float averageTickTime;
	private Executor workerExecutor;
	private String serverId;
	private MinecraftServer.ResourceManagerHolder resourceManagerHolder;
	private StructureTemplateManager structureTemplateManager;
	private ServerTickManager tickManager;
	private SubscriberTracker subscriberTracker;
	private WorldProperties.SpawnPoint spawnPoint;
	private BrewingRecipeRegistry brewingRecipeRegistry;
	private FuelRegistry fuelRegistry;
	private int idleTickCount;
	private boolean saving;
	private SuppressedExceptionsTracker suppressedExceptionsTracker;
	private DiscontinuousFrame discontinuousFrame;
	private PacketApplyBatcher packetApplyBatcher;
	private DataResourceStoreImpl dataResourceStore;
	public static <S extends MinecraftServer>S startServer(Function<Thread, S> serverFactory) { throw new UnsupportedOperationException(); }
	public MinecraftServer(Thread serverThread, LevelStorage.Session session, ResourcePackManager dataPackManager, SaveLoader saveLoader, Proxy proxy, DataFixer dataFixer, ApiServices apiServices, ChunkLoadProgress chunkLoadProgress) { throw new UnsupportedOperationException(); }
	protected abstract boolean setupServer() throws IOException;
	public ChunkLoadMap createChunkLoadMap(int radius) { throw new UnsupportedOperationException(); }
	protected void loadWorld() { throw new UnsupportedOperationException(); }
	protected void updateDifficulty() { throw new UnsupportedOperationException(); }
	protected void createWorlds() { throw new UnsupportedOperationException(); }
	private static void setupSpawn(ServerWorld world, ServerWorldProperties worldProperties, boolean bonusChest, boolean debugWorld, ChunkLoadProgress loadProgress) { throw new UnsupportedOperationException(); }
	private void setToDebugWorldProperties(SaveProperties properties) { throw new UnsupportedOperationException(); }
	private void prepareStartRegion() { throw new UnsupportedOperationException(); }
	protected GlobalPos getSpawnPos() { throw new UnsupportedOperationException(); }
	public GameMode getDefaultGameMode() { throw new UnsupportedOperationException(); }
	public boolean isHardcore() { throw new UnsupportedOperationException(); }
	public abstract LeveledPermissionPredicate getOpPermissionLevel();
	public abstract PermissionPredicate getFunctionPermissions();
	public abstract boolean shouldBroadcastRconToOps();
	public boolean save(boolean suppressLogs, boolean flush, boolean force) { throw new UnsupportedOperationException(); }
	public boolean saveAll(boolean suppressLogs, boolean flush, boolean force) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void shutdown() { throw new UnsupportedOperationException(); }
	public String getServerIp() { throw new UnsupportedOperationException(); }
	public void setServerIp(String serverIp) { throw new UnsupportedOperationException(); }
	public boolean isRunning() { throw new UnsupportedOperationException(); }
	public void stop(boolean waitForShutdown) { throw new UnsupportedOperationException(); }
	protected void runServer() { throw new UnsupportedOperationException(); }
	private void pushFullTickLog() { throw new UnsupportedOperationException(); }
	private void startTaskPerformanceLog() { throw new UnsupportedOperationException(); }
	private void pushPerformanceLogs() { throw new UnsupportedOperationException(); }
	private static CrashReport createCrashReport(Throwable throwable) { throw new UnsupportedOperationException(); }
	private boolean shouldKeepTicking() { throw new UnsupportedOperationException(); }
	public static boolean checkWorldGenException() { throw new UnsupportedOperationException(); }
	public static void setWorldGenException(RuntimeException exception) { throw new UnsupportedOperationException(); }
	public void runTasks(BooleanSupplier stopCondition) { throw new UnsupportedOperationException(); }
	public CompositeManagementListener getManagementListener() { throw new UnsupportedOperationException(); }
	protected void runTasksTillTickEnd() { throw new UnsupportedOperationException(); }
	public void waitForTasks() { throw new UnsupportedOperationException(); }
	public ServerTask createTask(Runnable runnable) { throw new UnsupportedOperationException(); }
	protected boolean canExecute(ServerTask serverTask) { throw new UnsupportedOperationException(); }
	public boolean runTask() { throw new UnsupportedOperationException(); }
	private boolean runOneTask() { throw new UnsupportedOperationException(); }
	public void executeTask(ServerTask serverTask) { throw new UnsupportedOperationException(); }
	private Optional<ServerMetadata.Favicon> loadFavicon() { throw new UnsupportedOperationException(); }
	public Optional<Path> getIconFile() { throw new UnsupportedOperationException(); }
	public Path getRunDirectory() { throw new UnsupportedOperationException(); }
	public ActivityNotifier getActivityNotifier() { throw new UnsupportedOperationException(); }
	public void setCrashReport(CrashReport report) { throw new UnsupportedOperationException(); }
	public void exit() { throw new UnsupportedOperationException(); }
	public boolean isPaused() { throw new UnsupportedOperationException(); }
	public void tick(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	protected void processPacketsAndTick(boolean sprint) { throw new UnsupportedOperationException(); }
	private void runAutosave() { throw new UnsupportedOperationException(); }
	private void pushTickLog(long tickStartTime) { throw new UnsupportedOperationException(); }
	private int getAutosaveInterval() { throw new UnsupportedOperationException(); }
	public void updateAutosaveTicks() { throw new UnsupportedOperationException(); }
	protected abstract DebugSampleLog getDebugSampleLog();
	public abstract boolean shouldPushTickTimeLog();
	private ServerMetadata createMetadata() { throw new UnsupportedOperationException(); }
	private ServerMetadata.Players createMetadataPlayers() { throw new UnsupportedOperationException(); }
	protected void tickWorlds(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	private void refreshSpawnPoint() { throw new UnsupportedOperationException(); }
	public void tickNetworkIo() { throw new UnsupportedOperationException(); }
	private void sendTimeUpdatePackets(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void sendTimeUpdatePackets() { throw new UnsupportedOperationException(); }
	public void addServerGuiTickable(Runnable tickable) { throw new UnsupportedOperationException(); }
	protected void setServerId(String serverId) { throw new UnsupportedOperationException(); }
	public boolean isStopping() { throw new UnsupportedOperationException(); }
	public Path getPath(String path) { throw new UnsupportedOperationException(); }
	public final ServerWorld getOverworld() { throw new UnsupportedOperationException(); }
	public ServerWorld getWorld(RegistryKey<World> key) { throw new UnsupportedOperationException(); }
	public Set<RegistryKey<World>> getWorldRegistryKeys() { throw new UnsupportedOperationException(); }
	public Iterable<ServerWorld> getWorlds() { throw new UnsupportedOperationException(); }
	public String getVersion() { throw new UnsupportedOperationException(); }
	public int getCurrentPlayerCount() { throw new UnsupportedOperationException(); }
	public String[] getPlayerNames() { throw new UnsupportedOperationException(); }
	public String getServerModName() { throw new UnsupportedOperationException(); }
	public SystemDetails addSystemDetails(SystemDetails details) { throw new UnsupportedOperationException(); }
	public abstract SystemDetails addExtraSystemDetails(SystemDetails details);
	public ModStatus getModStatus() { throw new UnsupportedOperationException(); }
	public void sendMessage(Text message) { throw new UnsupportedOperationException(); }
	public KeyPair getKeyPair() { throw new UnsupportedOperationException(); }
	public int getServerPort() { throw new UnsupportedOperationException(); }
	public void setServerPort(int serverPort) { throw new UnsupportedOperationException(); }
	public GameProfile getHostProfile() { throw new UnsupportedOperationException(); }
	public void setHostProfile(GameProfile hostProfile) { throw new UnsupportedOperationException(); }
	public boolean isSingleplayer() { throw new UnsupportedOperationException(); }
	protected void generateKeyPair() { throw new UnsupportedOperationException(); }
	public void setDifficulty(Difficulty difficulty, boolean forceUpdate) { throw new UnsupportedOperationException(); }
	public int adjustTrackingDistance(int initialDistance) { throw new UnsupportedOperationException(); }
	public void updateMobSpawnOptions() { throw new UnsupportedOperationException(); }
	public void setDifficultyLocked(boolean locked) { throw new UnsupportedOperationException(); }
	private void sendDifficulty(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean isDemo() { throw new UnsupportedOperationException(); }
	public void setDemo(boolean demo) { throw new UnsupportedOperationException(); }
	public Map<String, String> getCodeOfConductLanguages() { throw new UnsupportedOperationException(); }
	public Optional<MinecraftServer.ServerResourcePackProperties> getResourcePackProperties() { throw new UnsupportedOperationException(); }
	public boolean requireResourcePack() { throw new UnsupportedOperationException(); }
	public abstract boolean isDedicated();
	public abstract int getRateLimit();
	public boolean isOnlineMode() { throw new UnsupportedOperationException(); }
	public void setOnlineMode(boolean onlineMode) { throw new UnsupportedOperationException(); }
	public boolean shouldPreventProxyConnections() { throw new UnsupportedOperationException(); }
	public void setPreventProxyConnections(boolean preventProxyConnections) { throw new UnsupportedOperationException(); }
	public abstract boolean isUsingNativeTransport();
	public boolean isFlightEnabled() { throw new UnsupportedOperationException(); }
	public String getServerMotd() { throw new UnsupportedOperationException(); }
	public void setMotd(String motd) { throw new UnsupportedOperationException(); }
	public boolean isStopped() { throw new UnsupportedOperationException(); }
	public PlayerManager getPlayerManager() { throw new UnsupportedOperationException(); }
	public void setPlayerManager(PlayerManager playerManager) { throw new UnsupportedOperationException(); }
	public abstract boolean isRemote();
	public void setDefaultGameMode(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public int changeGameModeGlobally(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public ServerNetworkIo getNetworkIo() { throw new UnsupportedOperationException(); }
	public boolean isLoading() { throw new UnsupportedOperationException(); }
	public boolean openToLan(GameMode gameMode, boolean cheatsAllowed, int port) { throw new UnsupportedOperationException(); }
	public int getTicks() { throw new UnsupportedOperationException(); }
	public boolean isSpawnProtected(ServerWorld world, BlockPos pos, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean acceptsStatusQuery() { throw new UnsupportedOperationException(); }
	public boolean hideOnlinePlayers() { throw new UnsupportedOperationException(); }
	public Proxy getProxy() { throw new UnsupportedOperationException(); }
	public int getPlayerIdleTimeout() { throw new UnsupportedOperationException(); }
	public void setPlayerIdleTimeout(int playerIdleTimeout) { throw new UnsupportedOperationException(); }
	public ApiServices getApiServices() { throw new UnsupportedOperationException(); }
	public ServerMetadata getServerMetadata() { throw new UnsupportedOperationException(); }
	public void forcePlayerSampleUpdate() { throw new UnsupportedOperationException(); }
	public int getMaxWorldBorderRadius() { throw new UnsupportedOperationException(); }
	public boolean shouldExecuteAsync() { throw new UnsupportedOperationException(); }
	public void executeSync(Runnable runnable) { throw new UnsupportedOperationException(); }
	public Thread getThread() { throw new UnsupportedOperationException(); }
	public int getNetworkCompressionThreshold() { throw new UnsupportedOperationException(); }
	public boolean shouldEnforceSecureProfile() { throw new UnsupportedOperationException(); }
	public long getTimeReference() { throw new UnsupportedOperationException(); }
	public DataFixer getDataFixer() { throw new UnsupportedOperationException(); }
	public ServerAdvancementLoader getAdvancementLoader() { throw new UnsupportedOperationException(); }
	public CommandFunctionManager getCommandFunctionManager() { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> reloadResources(Collection<String> dataPacks) { throw new UnsupportedOperationException(); }
	public static DataConfiguration loadDataPacks(ResourcePackManager resourcePackManager, DataConfiguration dataConfiguration, boolean initMode, boolean safeMode) { throw new UnsupportedOperationException(); }
	private static DataConfiguration loadDataPacks(ResourcePackManager resourcePackManager, Collection<String> enabledProfiles, FeatureSet enabledFeatures, boolean allowEnabling) { throw new UnsupportedOperationException(); }
	private static void forceEnableRequestedFeatures(ResourcePackManager resourcePackManager, FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	private static DataPackSettings createDataPackSettings(ResourcePackManager dataPackManager, boolean allowEnabling) { throw new UnsupportedOperationException(); }
	public void kickNonWhitelistedPlayers() { throw new UnsupportedOperationException(); }
	public ResourcePackManager getDataPackManager() { throw new UnsupportedOperationException(); }
	public CommandManager getCommandManager() { throw new UnsupportedOperationException(); }
	public ServerCommandSource getCommandSource() { throw new UnsupportedOperationException(); }
	public ServerWorld getSpawnWorld() { throw new UnsupportedOperationException(); }
	public void setSpawnPoint(WorldProperties.SpawnPoint newSpawnPoint) { throw new UnsupportedOperationException(); }
	public WorldProperties.SpawnPoint getSpawnPoint() { throw new UnsupportedOperationException(); }
	public boolean shouldReceiveFeedback() { throw new UnsupportedOperationException(); }
	public boolean shouldTrackOutput() { throw new UnsupportedOperationException(); }
	public abstract boolean shouldBroadcastConsoleToOps();
	public ServerRecipeManager getRecipeManager() { throw new UnsupportedOperationException(); }
	public ServerScoreboard getScoreboard() { throw new UnsupportedOperationException(); }
	public DataCommandStorage getDataCommandStorage() { throw new UnsupportedOperationException(); }
	public StopwatchPersistentState getStopwatchPersistentState() { throw new UnsupportedOperationException(); }
	public BossBarManager getBossBarManager() { throw new UnsupportedOperationException(); }
	public boolean isEnforceWhitelist() { throw new UnsupportedOperationException(); }
	public void setEnforceWhitelist(boolean enforceWhitelist) { throw new UnsupportedOperationException(); }
	public boolean getUseAllowlist() { throw new UnsupportedOperationException(); }
	public void setUseAllowlist(boolean useAllowlist) { throw new UnsupportedOperationException(); }
	public float getAverageTickTime() { throw new UnsupportedOperationException(); }
	public ServerTickManager getTickManager() { throw new UnsupportedOperationException(); }
	public long getAverageNanosPerTick() { throw new UnsupportedOperationException(); }
	public long[] getTickTimes() { throw new UnsupportedOperationException(); }
	public LeveledPermissionPredicate getPermissionLevel(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public abstract boolean isHost(PlayerConfigEntry player);
	public void dumpProperties(Path file) throws IOException { throw new UnsupportedOperationException(); }
	private void dump(Path path) { throw new UnsupportedOperationException(); }
	private void dumpStats(Path path) throws IOException { throw new UnsupportedOperationException(); }
	private void dumpGamerules(Path path) throws IOException { throw new UnsupportedOperationException(); }
	private void dumpClasspath(Path path) throws IOException { throw new UnsupportedOperationException(); }
	private void dumpThreads(Path path) throws IOException { throw new UnsupportedOperationException(); }
	private void dumpNativeModules(Path path) throws IOException { throw new UnsupportedOperationException(); }
	private Profiler startTickMetrics() { throw new UnsupportedOperationException(); }
	public void endTickMetrics() { throw new UnsupportedOperationException(); }
	public boolean isRecorderActive() { throw new UnsupportedOperationException(); }
	public void setupRecorder(Consumer<ProfileResult> resultConsumer, Consumer<Path> dumpConsumer) { throw new UnsupportedOperationException(); }
	public void resetRecorder() { throw new UnsupportedOperationException(); }
	public void stopRecorder() { throw new UnsupportedOperationException(); }
	public void forceStopRecorder() { throw new UnsupportedOperationException(); }
	public Path getSavePath(WorldSavePath worldSavePath) { throw new UnsupportedOperationException(); }
	public boolean syncChunkWrites() { throw new UnsupportedOperationException(); }
	public StructureTemplateManager getStructureTemplateManager() { throw new UnsupportedOperationException(); }
	public SaveProperties getSaveProperties() { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager.Immutable getRegistryManager() { throw new UnsupportedOperationException(); }
	public CombinedDynamicRegistries<ServerDynamicRegistryType> getCombinedDynamicRegistries() { throw new UnsupportedOperationException(); }
	public ReloadableRegistries.Lookup getReloadableRegistries() { throw new UnsupportedOperationException(); }
	public TextStream createFilterer(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public ServerPlayerInteractionManager getPlayerInteractionManager(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public GameMode getForcedGameMode() { throw new UnsupportedOperationException(); }
	public ResourceManager getResourceManager() { throw new UnsupportedOperationException(); }
	public boolean isSaving() { throw new UnsupportedOperationException(); }
	public boolean isDebugRunning() { throw new UnsupportedOperationException(); }
	public void startDebug() { throw new UnsupportedOperationException(); }
	public ProfileResult stopDebug() { throw new UnsupportedOperationException(); }
	public int getMaxChainedNeighborUpdates() { throw new UnsupportedOperationException(); }
	public void logChatMessage(Text message, MessageType.Parameters params, String prefix) { throw new UnsupportedOperationException(); }
	public MessageDecorator getMessageDecorator() { throw new UnsupportedOperationException(); }
	public boolean shouldLogIps() { throw new UnsupportedOperationException(); }
	public void handleCustomClickAction(Identifier id, Optional<NbtElement> payload) { throw new UnsupportedOperationException(); }
	public ChunkLoadProgress getChunkLoadProgress() { throw new UnsupportedOperationException(); }
	public boolean setAutosave(boolean autosave) { throw new UnsupportedOperationException(); }
	public boolean getAutosave() { throw new UnsupportedOperationException(); }
	public <T>void onGameRuleUpdated(GameRule<T> gameRule, T value) { throw new UnsupportedOperationException(); }
	public boolean acceptsTransfers() { throw new UnsupportedOperationException(); }
	private void writeChunkIoReport(CrashReport report, ChunkPos pos, StorageKey key) { throw new UnsupportedOperationException(); }
	public void onChunkLoadFailure(Throwable exception, StorageKey key, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void onChunkSaveFailure(Throwable exception, StorageKey key, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void onPacketException(Throwable exception, PacketType<?> type) { throw new UnsupportedOperationException(); }
	public BrewingRecipeRegistry getBrewingRecipeRegistry() { throw new UnsupportedOperationException(); }
	public FuelRegistry getFuelRegistry() { throw new UnsupportedOperationException(); }
	public ServerLinks getServerLinks() { throw new UnsupportedOperationException(); }
	protected int getPauseWhenEmptySeconds() { throw new UnsupportedOperationException(); }
	public PacketApplyBatcher getPacketApplyBatcher() { throw new UnsupportedOperationException(); }
	public SubscriberTracker getSubscriberTracker() { throw new UnsupportedOperationException(); }
	public <T>T getOrThrow(DataResourceStore.Key<T> key) { throw new UnsupportedOperationException(); }
	static class DebugStart {
		public long time;
		public int tick;
		public DebugStart(long time, int tick) { throw new UnsupportedOperationException(); }
		ProfileResult end(long endTime, int endTick) { throw new UnsupportedOperationException(); }
		public DebugStart() {}
	}
	record ResourceManagerHolder(LifecycledResourceManager resourceManager, DataPackContents dataPackContents) implements AutoCloseable {
		public void close() { throw new UnsupportedOperationException(); }
	}
	public record ServerResourcePackProperties(UUID id, String url, String hash, boolean isRequired, Text prompt) {
	}
	public MinecraftServer() {}
}
