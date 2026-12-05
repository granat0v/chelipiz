package net.minecraft.client;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.minecraft.BanDetails;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserFlag;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.ProfileActionType;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.blaze3d.platform.GLX;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.datafixers.DataFixer;
import com.mojang.jtracy.DiscontinuousFrame;
import com.mojang.jtracy.TracyClient;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.Bootstrap;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.font.FontManager;
import net.minecraft.client.font.FreeTypeUtil;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GlTimer;
import net.minecraft.client.gl.ShaderLoader;
import net.minecraft.client.gl.WindowFramebuffer;
import net.minecraft.client.gui.LogoDrawer;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.DebugHud;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.debug.DebugHudEntries;
import net.minecraft.client.gui.hud.debug.DebugHudProfile;
import net.minecraft.client.gui.hud.debug.chart.PieChart;
import net.minecraft.client.gui.navigation.GuiNavigationType;
import net.minecraft.client.gui.screen.*;
import net.minecraft.client.gui.screen.advancement.AdvancementsScreen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.SocialInteractionsScreen;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.network.*;
import net.minecraft.client.network.message.MessageHandler;
import net.minecraft.client.option.*;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.particle.ParticleSpriteManager;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.RealmsPeriodicCheckers;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.client.render.*;
import net.minecraft.client.render.block.BlockModels;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderManager;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.EntityRendererFactories;
import net.minecraft.client.render.entity.equipment.EquipmentModelLoader;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModelManager;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.resource.*;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.client.resource.language.LanguageManager;
import net.minecraft.client.resource.server.ServerResourcePackLoader;
import net.minecraft.client.resource.waypoint.WaypointStyleAssetManager;
import net.minecraft.client.session.Bans;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.report.ReporterEnvironment;
import net.minecraft.client.session.telemetry.GameLoadTimeEvent;
import net.minecraft.client.session.telemetry.TelemetryEventProperty;
import net.minecraft.client.session.telemetry.TelemetryManager;
import net.minecraft.client.sound.MusicTracker;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.client.texture.*;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.client.toast.TutorialToast;
import net.minecraft.client.tutorial.TutorialManager;
import net.minecraft.client.util.*;
import net.minecraft.client.util.tracy.TracyFrameCapturer;
import net.minecraft.client.world.ClientChunkLoadProgress;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttackRangeComponent;
import net.minecraft.component.type.PiercingWeaponComponent;
import net.minecraft.datafixer.Schemas;
import net.minecraft.dialog.Dialogs;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.PacketApplyBatcher;
import net.minecraft.network.message.ChatVisibility;
import net.minecraft.network.packet.c2s.login.LoginHelloC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.DialogTags;
import net.minecraft.resource.*;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.GameProfileResolver;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.SaveLoader;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.integrated.IntegratedServerLoader;
import net.minecraft.server.world.ChunkLevels;
import net.minecraft.sound.MusicSound;
import net.minecraft.sound.MusicType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.KeybindTranslations;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.crash.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.path.PathUtil;
import net.minecraft.util.path.SymlinkFinder;
import net.minecraft.util.profiler.*;
import net.minecraft.util.thread.ReentrantThreadExecutor;
import net.minecraft.world.World;
import net.minecraft.world.attribute.BackgroundMusic;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.chunk.ChunkLoadProgress;
import net.minecraft.world.chunk.LoggingChunkLoadProgress;
import net.minecraft.world.debug.gizmo.GizmoCollectorImpl;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.tick.TickManager;
import org.apache.commons.io.FileUtils;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;
import org.lwjgl.util.tinyfd.TinyFileDialogs;
import org.slf4j.Logger;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.management.ManagementFactory;
import java.net.Proxy;
import java.net.SocketAddress;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class MinecraftClient extends ReentrantThreadExecutor<Runnable> implements WindowEventHandler {
	static MinecraftClient instance;
	private static Logger LOGGER;
	private static int MAX_TICKS_PER_FRAME;
	private static int PANORAMA_SIZE;
	private static int PANORAMA_FACE_COUNT;
	private static int PANORAMA_DOWNSCALE_FACTOR;
	private static int MAX_FPS_LIMIT;
	private static int ITEM_USE_COOLDOWN_TICKS;
	private static int SOCIAL_INTERACTIONS_TOAST_DURATION_MS;
	public static Identifier DEFAULT_FONT_ID;
	public static Identifier UNICODE_FONT_ID;
	public static Identifier ALT_TEXT_RENDERER_ID;
	private static Identifier REGIONAL_COMPLIANCIES_ID;
	private static CompletableFuture<Unit> COMPLETED_UNIT_FUTURE;
	private static Text SOCIAL_INTERACTIONS_NOT_AVAILABLE;
	private static Text SAVING_LEVEL_TEXT;
	public static String GL_ERROR_DIALOGUE;
	private static int SCREEN_ATTACK_COOLDOWN;
	private static long UNIVERSE;
	private Path resourcePackDir;
	private CompletableFuture< ProfileResult> gameProfileFuture;
	private TextureManager textureManager;
	private ShaderLoader shaderLoader;
	private DataFixer dataFixer;
	private WindowProvider windowProvider;
	private Window window;
	private RenderTickCounter.Dynamic renderTickCounter;
	private BufferBuilderStorage bufferBuilders;
	public WorldRenderer worldRenderer;
	private EntityRenderManager entityRenderManager;
	private ItemModelManager itemModelManager;
	private ItemRenderer itemRenderer;
	private MapRenderer mapRenderer;
	public ParticleManager particleManager;
	private ParticleSpriteManager particleSpriteManager;
	private Session session;
	public TextRenderer textRenderer;
	public TextRenderer advanceValidatingTextRenderer;
	public GameRenderer gameRenderer;
	public InGameHud inGameHud;
	public GameOptions options;
	public DebugHudProfile debugHudEntryList;
	private HotbarStorage creativeHotbarStorage;
	public Mouse mouse;
	public Keyboard keyboard;
	private GuiNavigationType navigationType;
	public File runDirectory;
	private String gameVersion;
	private String versionType;
	private Proxy networkProxy;
	private boolean offlineDeveloperMode;
	private LevelStorage levelStorage;
	private boolean isDemo;
	private boolean multiplayerEnabled;
	private boolean onlineChatEnabled;
	private ReloadableResourceManagerImpl resourceManager;
	private DefaultResourcePack defaultResourcePack;
	private ServerResourcePackLoader serverResourcePackLoader;
	private ResourcePackManager resourcePackManager;
	private LanguageManager languageManager;
	private BlockColors blockColors;
	private Framebuffer framebuffer;
	private TracyFrameCapturer tracyFrameCapturer;
	private SoundManager soundManager;
	private MusicTracker musicTracker;
	private FontManager fontManager;
	private SplashTextResourceSupplier splashTextLoader;
	private VideoWarningManager videoWarningManager;
	private PeriodicNotificationManager regionalComplianciesManager;
	private UserApiService userApiService;
	private CompletableFuture<UserProperties> userPropertiesFuture;
	private PlayerSkinProvider skinProvider;
	private AtlasManager atlasManager;
	private BakedModelManager bakedModelManager;
	private BlockRenderManager blockRenderManager;
	private MapTextureManager mapTextureManager;
	private WaypointStyleAssetManager waypointStyleAssetManager;
	private ToastManager toastManager;
	private TutorialManager tutorialManager;
	private SocialInteractionsManager socialInteractionsManager;
	private BlockEntityRenderManager blockEntityRenderManager;
	private TelemetryManager telemetryManager;
	private ProfileKeys profileKeys;
	private RealmsPeriodicCheckers realmsPeriodicCheckers;
	private QuickPlayLogger quickPlayLogger;
	private ApiServices apiServices;
	private PlayerSkinCache playerSkinCache;
	public ClientPlayerInteractionManager interactionManager;
	public ClientWorld world;
	public ClientPlayerEntity player;
	private IntegratedServer server;
	private ClientConnection integratedServerConnection;
	private boolean integratedServerRunning;
	private Entity cameraEntity;
	public Entity targetedEntity;
	public HitResult crosshairTarget;
	private int itemUseCooldown;
	public int attackCooldown;
	private boolean paused;
	private long lastMetricsSampleTime;
	private long nextDebugInfoUpdateTime;
	private int fpsCounter;
	public boolean skipGameRender;
	public Screen currentScreen;
	private Overlay overlay;
	private boolean disconnecting;
	public Thread thread;
	private boolean running;
	private Supplier<CrashReport> crashReportSupplier;
	private static int currentFps;
	private long renderTime;
	private InactivityFpsLimiter inactivityFpsLimiter;
	public boolean wireFrame;
	public boolean chunkCullingEnabled;
	private boolean windowFocused;
	private CompletableFuture<Void> resourceReloadFuture;
	private TutorialToast socialInteractionsToast;
	private int trackingTick;
	private TickTimeTracker tickTimeTracker;
	private Recorder recorder;
	private ResourceReloadLogger resourceReloadLogger;
	private long metricsSampleDuration;
	private double gpuUtilizationPercentage;
	private GlTimer.Query currentGlTimerQuery;
	private NarratorManager narratorManager;
	private MessageHandler messageHandler;
	private AbuseReportContext abuseReportContext;
	private CommandHistoryManager commandHistoryManager;
	private SymlinkFinder symlinkFinder;
	private boolean finishedLoading;
	private long startTime;
	private long uptimeInTicks;
	private PacketApplyBatcher packetApplyBatcher;
	private GizmoCollectorImpl gizmoCollector;
	private List<GizmoCollectorImpl.Entry> gizmos;
	public MinecraftClient(RunArgs args) { throw new UnsupportedOperationException(); }
	public boolean isShiftPressed() { throw new UnsupportedOperationException(); }
	public boolean isCtrlPressed() { throw new UnsupportedOperationException(); }
	public boolean isAltPressed() { throw new UnsupportedOperationException(); }
	private void onFinishedLoading(MinecraftClient.LoadingContext loadingContext) { throw new UnsupportedOperationException(); }
	private void collectLoadTimes(MinecraftClient.LoadingContext loadingContext) { throw new UnsupportedOperationException(); }
	public boolean isFinishedLoading() { throw new UnsupportedOperationException(); }
	private Runnable onInitFinished(MinecraftClient.LoadingContext loadingContext) { throw new UnsupportedOperationException(); }
	private boolean createInitScreens(List<Function<Runnable, Screen>> list) { throw new UnsupportedOperationException(); }
	private static boolean isCountrySetTo(Object country) { throw new UnsupportedOperationException(); }
	public void updateWindowTitle() { throw new UnsupportedOperationException(); }
	private String getWindowTitle() { throw new UnsupportedOperationException(); }
	private UserApiService createUserApiService(YggdrasilAuthenticationService authService, RunArgs runArgs) { throw new UnsupportedOperationException(); }
	public boolean isOfflineDeveloperMode() { throw new UnsupportedOperationException(); }
	public static ModStatus getModStatus() { throw new UnsupportedOperationException(); }
	private void handleResourceReloadException(Throwable throwable, LoadingContext loadingContext) { throw new UnsupportedOperationException(); }
	public void onResourceReloadFailure(Throwable exception, Text resourceName, LoadingContext loadingContext) { throw new UnsupportedOperationException(); }
	private void onForcedResourceReloadFailure() { throw new UnsupportedOperationException(); }
	private void showResourceReloadFailureToast(Text description) { throw new UnsupportedOperationException(); }
	public void onShaderResourceReloadFailure(Exception exception) { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public void onFontOptionsChanged() { throw new UnsupportedOperationException(); }
	private void handleGlErrorByDisableVsync(int error, long description) { throw new UnsupportedOperationException(); }
	public Framebuffer getFramebuffer() { throw new UnsupportedOperationException(); }
	public String getGameVersion() { throw new UnsupportedOperationException(); }
	public String getVersionType() { throw new UnsupportedOperationException(); }
	public void setCrashReportSupplierAndAddDetails(CrashReport crashReport) { throw new UnsupportedOperationException(); }
	public void setCrashReportSupplier(CrashReport crashReport) { throw new UnsupportedOperationException(); }
	private void printCrashReport() { throw new UnsupportedOperationException(); }
	public void printCrashReport(CrashReport crashReport) { throw new UnsupportedOperationException(); }
	public static int saveCrashReport(File runDir, CrashReport crashReport) { throw new UnsupportedOperationException(); }
	public static void printCrashReport(MinecraftClient client, File runDirectory, CrashReport crashReport) { throw new UnsupportedOperationException(); }
	public boolean forcesUnicodeFont() { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> reloadResources() { throw new UnsupportedOperationException(); }
	private CompletableFuture<Void> reloadResources(boolean force, MinecraftClient.LoadingContext loadingContext) { throw new UnsupportedOperationException(); }
	private void checkGameData() { throw new UnsupportedOperationException(); }
	public LevelStorage getLevelStorage() { throw new UnsupportedOperationException(); }
	public void openChatScreen(ChatHud.ChatMethod method) { throw new UnsupportedOperationException(); }
	public void setScreen(Screen screen) { throw new UnsupportedOperationException(); }
	public void setOverlay(Overlay overlay) { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void render(boolean tick) { throw new UnsupportedOperationException(); }
	private Profiler startMonitor(boolean active, TickDurationMonitor monitor) { throw new UnsupportedOperationException(); }
	private void endMonitor(boolean active, TickDurationMonitor monitor) { throw new UnsupportedOperationException(); }
	public void onResolutionChanged() { throw new UnsupportedOperationException(); }
	public void onCursorEnterChanged() { throw new UnsupportedOperationException(); }
	public int getCurrentFps() { throw new UnsupportedOperationException(); }
	public long getRenderTime() { throw new UnsupportedOperationException(); }
	private void cleanUpAfterCrash() { throw new UnsupportedOperationException(); }
	public boolean toggleDebugProfiler(Consumer<Text> chatMessageSender) { throw new UnsupportedOperationException(); }
	private void stopRecorder() { throw new UnsupportedOperationException(); }
	private void forceStopRecorder() { throw new UnsupportedOperationException(); }
	private Path saveProfilingResult(SystemDetails details, List<Path> files) { throw new UnsupportedOperationException(); }
	public void scheduleStop() { throw new UnsupportedOperationException(); }
	public boolean isRunning() { throw new UnsupportedOperationException(); }
	public void openGameMenu(boolean pauseOnly) { throw new UnsupportedOperationException(); }
	private void handleBlockBreaking(boolean breaking) { throw new UnsupportedOperationException(); }
	private boolean doAttack() { throw new UnsupportedOperationException(); }
	private void doItemUse() { throw new UnsupportedOperationException(); }
	public MusicTracker getMusicTracker() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean shouldTick() { throw new UnsupportedOperationException(); }
	private boolean isConnectedToServer() { throw new UnsupportedOperationException(); }
	private void handleInputEvents() { throw new UnsupportedOperationException(); }
	private Optional<RegistryEntry<Dialog>> getQuickActionsDialog() { throw new UnsupportedOperationException(); }
	public TelemetryManager getTelemetryManager() { throw new UnsupportedOperationException(); }
	public double getGpuUtilizationPercentage() { throw new UnsupportedOperationException(); }
	public ProfileKeys getProfileKeys() { throw new UnsupportedOperationException(); }
	public IntegratedServerLoader createIntegratedServerLoader() { throw new UnsupportedOperationException(); }
	public void startIntegratedServer(LevelStorage.Session session, ResourcePackManager dataPackManager, SaveLoader saveLoader, boolean newWorld) { throw new UnsupportedOperationException(); }
	public void joinWorld(ClientWorld world) { throw new UnsupportedOperationException(); }
	public void disconnect(Text reasonText) { throw new UnsupportedOperationException(); }
	public void disconnectWithSavingScreen() { throw new UnsupportedOperationException(); }
	public void disconnectWithProgressScreen() { throw new UnsupportedOperationException(); }
	public void disconnectWithProgress(boolean stopSounds) { throw new UnsupportedOperationException(); }
	public void disconnectWithScreen(Screen screen, boolean transferring) { throw new UnsupportedOperationException(); }
	public void disconnect(Screen disconnectionScreen, boolean transferring, boolean stopSounds) { throw new UnsupportedOperationException(); }
	public void onDisconnected() { throw new UnsupportedOperationException(); }
	public void enterReconfiguration(Screen reconfigurationScreen) { throw new UnsupportedOperationException(); }
	public void setScreenAndRender(Screen screen) { throw new UnsupportedOperationException(); }
	private void resetWorld(ClientWorld clientWorld) { throw new UnsupportedOperationException(); }
	private void setWorld(ClientWorld world, boolean bl) { throw new UnsupportedOperationException(); }
	private UserProperties getUserProperties() { throw new UnsupportedOperationException(); }
	public boolean isOptionalTelemetryEnabled() { throw new UnsupportedOperationException(); }
	public boolean isOptionalTelemetryEnabledByApi() { throw new UnsupportedOperationException(); }
	public boolean isTelemetryEnabledByApi() { throw new UnsupportedOperationException(); }
	public boolean isMultiplayerEnabled() { throw new UnsupportedOperationException(); }
	public boolean isRealmsEnabled() { throw new UnsupportedOperationException(); }
	public BanDetails getMultiplayerBanDetails() { throw new UnsupportedOperationException(); }
	public boolean isUsernameBanned() { throw new UnsupportedOperationException(); }
	public boolean shouldBlockMessages(UUID sender) { throw new UnsupportedOperationException(); }
	public MinecraftClient.ChatRestriction getChatRestriction() { throw new UnsupportedOperationException(); }
	public final boolean isDemo() { throw new UnsupportedOperationException(); }
	public final boolean canSwitchGameMode() { throw new UnsupportedOperationException(); }
	public ClientPlayNetworkHandler getNetworkHandler() { throw new UnsupportedOperationException(); }
	public static boolean isHudEnabled() { throw new UnsupportedOperationException(); }
	public static boolean usesImprovedTransparency() { throw new UnsupportedOperationException(); }
	public static boolean isAmbientOcclusionEnabled() { throw new UnsupportedOperationException(); }
	private void doItemPick() { throw new UnsupportedOperationException(); }
	public CrashReport addDetailsToCrashReport(CrashReport report) { throw new UnsupportedOperationException(); }
	public static void addSystemDetailsToCrashReport(MinecraftClient client, LanguageManager languageManager, String version, GameOptions options, CrashReport report) { throw new UnsupportedOperationException(); }
	private static String formatSeconds(double seconds) { throw new UnsupportedOperationException(); }
	private void addUptimesToCrashReport(CrashReportSection section) { throw new UnsupportedOperationException(); }
	private static SystemDetails addSystemDetailsToCrashReport(SystemDetails systemDetails, MinecraftClient client, LanguageManager languageManager, String version, GameOptions options) { throw new UnsupportedOperationException(); }
	public static MinecraftClient getInstance() { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> reloadResourcesConcurrently() { throw new UnsupportedOperationException(); }
	public void ensureAbuseReportContext(ReporterEnvironment environment) { throw new UnsupportedOperationException(); }
	public ServerInfo getCurrentServerEntry() { throw new UnsupportedOperationException(); }
	public boolean isInSingleplayer() { throw new UnsupportedOperationException(); }
	public boolean isIntegratedServerRunning() { throw new UnsupportedOperationException(); }
	public IntegratedServer getServer() { throw new UnsupportedOperationException(); }
	public boolean isConnectedToLocalServer() { throw new UnsupportedOperationException(); }
	public boolean uuidEquals(UUID uuid) { throw new UnsupportedOperationException(); }
	public Session getSession() { throw new UnsupportedOperationException(); }
	public GameProfile getGameProfile() { throw new UnsupportedOperationException(); }
	public Proxy getNetworkProxy() { throw new UnsupportedOperationException(); }
	public TextureManager getTextureManager() { throw new UnsupportedOperationException(); }
	public ShaderLoader getShaderLoader() { throw new UnsupportedOperationException(); }
	public ResourceManager getResourceManager() { throw new UnsupportedOperationException(); }
	public ResourcePackManager getResourcePackManager() { throw new UnsupportedOperationException(); }
	public DefaultResourcePack getDefaultResourcePack() { throw new UnsupportedOperationException(); }
	public ServerResourcePackLoader getServerResourcePackProvider() { throw new UnsupportedOperationException(); }
	public Path getResourcePackDir() { throw new UnsupportedOperationException(); }
	public LanguageManager getLanguageManager() { throw new UnsupportedOperationException(); }
	public boolean isPaused() { throw new UnsupportedOperationException(); }
	public VideoWarningManager getVideoWarningManager() { throw new UnsupportedOperationException(); }
	public SoundManager getSoundManager() { throw new UnsupportedOperationException(); }
	public MusicSound getMusicInstance() { throw new UnsupportedOperationException(); }
	public float getMusicVolume() { throw new UnsupportedOperationException(); }
	public ApiServices getApiServices() { throw new UnsupportedOperationException(); }
	public PlayerSkinProvider getSkinProvider() { throw new UnsupportedOperationException(); }
	public Entity getCameraEntity() { throw new UnsupportedOperationException(); }
	public void setCameraEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean hasOutline(Entity entity) { throw new UnsupportedOperationException(); }
	protected Thread getThread() { throw new UnsupportedOperationException(); }
	public Runnable createTask(Runnable runnable) { throw new UnsupportedOperationException(); }
	protected boolean canExecute(Runnable task) { throw new UnsupportedOperationException(); }
	public BlockRenderManager getBlockRenderManager() { throw new UnsupportedOperationException(); }
	public EntityRenderManager getEntityRenderDispatcher() { throw new UnsupportedOperationException(); }
	public BlockEntityRenderManager getBlockEntityRenderDispatcher() { throw new UnsupportedOperationException(); }
	public ItemRenderer getItemRenderer() { throw new UnsupportedOperationException(); }
	public MapRenderer getMapRenderer() { throw new UnsupportedOperationException(); }
	public DataFixer getDataFixer() { throw new UnsupportedOperationException(); }
	public RenderTickCounter getRenderTickCounter() { throw new UnsupportedOperationException(); }
	public BlockColors getBlockColors() { throw new UnsupportedOperationException(); }
	public boolean hasReducedDebugInfo() { throw new UnsupportedOperationException(); }
	public ToastManager getToastManager() { throw new UnsupportedOperationException(); }
	public TutorialManager getTutorialManager() { throw new UnsupportedOperationException(); }
	public boolean isWindowFocused() { throw new UnsupportedOperationException(); }
	public HotbarStorage getCreativeHotbarStorage() { throw new UnsupportedOperationException(); }
	public BakedModelManager getBakedModelManager() { throw new UnsupportedOperationException(); }
	public AtlasManager getAtlasManager() { throw new UnsupportedOperationException(); }
	public MapTextureManager getMapTextureManager() { throw new UnsupportedOperationException(); }
	public WaypointStyleAssetManager getWaypointStyleAssetManager() { throw new UnsupportedOperationException(); }
	public void onWindowFocusChanged(boolean focused) { throw new UnsupportedOperationException(); }
	public Text takePanorama(File directory) { throw new UnsupportedOperationException(); }
	public SplashTextResourceSupplier getSplashTextLoader() { throw new UnsupportedOperationException(); }
	public Overlay getOverlay() { throw new UnsupportedOperationException(); }
	public SocialInteractionsManager getSocialInteractionsManager() { throw new UnsupportedOperationException(); }
	public Window getWindow() { throw new UnsupportedOperationException(); }
	public InactivityFpsLimiter getInactivityFpsLimiter() { throw new UnsupportedOperationException(); }
	public DebugHud getDebugHud() { throw new UnsupportedOperationException(); }
	public BufferBuilderStorage getBufferBuilders() { throw new UnsupportedOperationException(); }
	public void setMipmapLevels(int mipmapLevels) { throw new UnsupportedOperationException(); }
	public LoadedEntityModels getLoadedEntityModels() { throw new UnsupportedOperationException(); }
	public boolean shouldFilterText() { throw new UnsupportedOperationException(); }
	public void loadBlockList() { throw new UnsupportedOperationException(); }
	public GuiNavigationType getNavigationType() { throw new UnsupportedOperationException(); }
	public void setNavigationType(GuiNavigationType navigationType) { throw new UnsupportedOperationException(); }
	public NarratorManager getNarratorManager() { throw new UnsupportedOperationException(); }
	public MessageHandler getMessageHandler() { throw new UnsupportedOperationException(); }
	public AbuseReportContext getAbuseReportContext() { throw new UnsupportedOperationException(); }
	public RealmsPeriodicCheckers getRealmsPeriodicCheckers() { throw new UnsupportedOperationException(); }
	public QuickPlayLogger getQuickPlayLogger() { throw new UnsupportedOperationException(); }
	public CommandHistoryManager getCommandHistoryManager() { throw new UnsupportedOperationException(); }
	public SymlinkFinder getSymlinkFinder() { throw new UnsupportedOperationException(); }
	public PlayerSkinCache getPlayerSkinCache() { throw new UnsupportedOperationException(); }
	private float getTargetMillisPerTick(float millis) { throw new UnsupportedOperationException(); }
	public ItemModelManager getItemModelManager() { throw new UnsupportedOperationException(); }
	public boolean canCurrentScreenInterruptOtherScreen() { throw new UnsupportedOperationException(); }
	public static String getLauncherBrand() { throw new UnsupportedOperationException(); }
	public PacketApplyBatcher getPacketApplyBatcher() { throw new UnsupportedOperationException(); }
	public GizmoDrawing.CollectorScope newGizmoScope() { throw new UnsupportedOperationException(); }
	public Collection<GizmoCollectorImpl.Entry> getGizmos() { throw new UnsupportedOperationException(); }
	public enum ChatRestriction {
		ENABLED, DISABLED_BY_OPTIONS, DISABLED_BY_LAUNCHER, DISABLED_BY_PROFILE;
		ChatRestriction() {}
		static Text MORE_INFO_TEXT;
		private Text description;
		ChatRestriction(Text description) { throw new UnsupportedOperationException(); }
		public Text getDescription() { throw new UnsupportedOperationException(); }
		public boolean allowsChat(boolean singlePlayer) { throw new UnsupportedOperationException(); }
	}
	record LoadingContext(RealmsClient realmsClient, RunArgs.QuickPlay quickPlayData) {
	}
	public MinecraftClient() {}
}
