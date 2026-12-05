package net.minecraft.server.dedicated;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.common.collect.Lists;
import com.google.common.net.HostAndPort;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import io.netty.handler.ssl.SslContext;
import net.minecraft.SharedConstants;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.encryption.BearerToken;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.server.*;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.dedicated.gui.DedicatedServerGui;
import net.minecraft.server.dedicated.management.ManagementServer;
import net.minecraft.server.dedicated.management.ManagementServerEncryption;
import net.minecraft.server.dedicated.management.dispatch.ManagementHandlerDispatcher;
import net.minecraft.server.dedicated.management.listener.NotificationManagementListener;
import net.minecraft.server.dedicated.management.network.BearerAuthenticationHandler;
import net.minecraft.server.filter.AbstractTextFilterer;
import net.minecraft.server.filter.TextStream;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.rcon.QueryResponseHandler;
import net.minecraft.server.rcon.RconCommandOutput;
import net.minecraft.server.rcon.RconListener;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.*;
import net.minecraft.util.logging.UncaughtExceptionHandler;
import net.minecraft.util.logging.UncaughtExceptionLogger;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.profiler.ServerTickType;
import net.minecraft.util.profiler.log.DebugSampleLog;
import net.minecraft.util.profiler.log.DebugSampleType;
import net.minecraft.util.profiler.log.SubscribableDebugSampleLog;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.WorldProperties;
import net.minecraft.world.chunk.LoggingChunkLoadProgress;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.*;
import java.util.function.BooleanSupplier;
import java.util.stream.Stream;

public class MinecraftDedicatedServer extends MinecraftServer implements DedicatedServer {
	static Logger LOGGER;
	private static int SHUTDOWN_TIMEOUT_MS;
	private static int SHUTDOWN_THREAD_PRIORITY;
	private List<PendingServerCommand> commandQueue;
	private QueryResponseHandler queryResponseHandler;
	private RconCommandOutput rconCommandOutput;
	private RconListener rconServer;
	private ServerPropertiesLoader propertiesLoader;
	private DedicatedServerGui gui;
	private AbstractTextFilterer filterer;
	private SubscribableDebugSampleLog debugSampleLog;
	private boolean shouldPushTickTimeLog;
	private ServerLinks serverLinks;
	private Map<String, String> codeOfConductLanguages;
	private ManagementServer managementServer;
	private long lastManagementHeartbeatTime;
	public MinecraftDedicatedServer(Thread serverThread, LevelStorage.Session session, ResourcePackManager dataPackManager, SaveLoader saveLoader, ServerPropertiesLoader propertiesLoader, DataFixer dataFixer, ApiServices apiServices) { throw new UnsupportedOperationException(); }
	private static Map<String, String> loadCodeOfConductLanguages() { throw new UnsupportedOperationException(); }
	private SslContext createManagementSslContext() { throw new UnsupportedOperationException(); }
	public boolean setupServer() throws IOException { throw new UnsupportedOperationException(); }
	public boolean isEnforceWhitelist() { throw new UnsupportedOperationException(); }
	public void setEnforceWhitelist(boolean enforceWhitelist) { throw new UnsupportedOperationException(); }
	public boolean getUseAllowlist() { throw new UnsupportedOperationException(); }
	public void setUseAllowlist(boolean useAllowlist) { throw new UnsupportedOperationException(); }
	public void tick(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	public boolean save(boolean suppressLogs, boolean flush, boolean force) { throw new UnsupportedOperationException(); }
	public boolean isFlightEnabled() { throw new UnsupportedOperationException(); }
	public void setAllowFlight(boolean allowFlight) { throw new UnsupportedOperationException(); }
	public ServerPropertiesHandler getProperties() { throw new UnsupportedOperationException(); }
	public void setDifficulty(Difficulty difficulty) { throw new UnsupportedOperationException(); }
	public void updateDifficulty() { throw new UnsupportedOperationException(); }
	public int getViewDistance() { throw new UnsupportedOperationException(); }
	public void setViewDistance(int viewDistance) { throw new UnsupportedOperationException(); }
	public int getSimulationDistance() { throw new UnsupportedOperationException(); }
	public void setSimulationDistance(int simulationDistance) { throw new UnsupportedOperationException(); }
	public SystemDetails addExtraSystemDetails(SystemDetails details) { throw new UnsupportedOperationException(); }
	public void dumpProperties(Path file) throws IOException { throw new UnsupportedOperationException(); }
	public void exit() { throw new UnsupportedOperationException(); }
	public void tickNetworkIo() { throw new UnsupportedOperationException(); }
	public void enqueueCommand(String command, ServerCommandSource commandSource) { throw new UnsupportedOperationException(); }
	public void executeQueuedCommands() { throw new UnsupportedOperationException(); }
	public boolean isDedicated() { throw new UnsupportedOperationException(); }
	public int getRateLimit() { throw new UnsupportedOperationException(); }
	public boolean isUsingNativeTransport() { throw new UnsupportedOperationException(); }
	public DedicatedPlayerManager getPlayerManager() { throw new UnsupportedOperationException(); }
	public int getMaxPlayerCount() { throw new UnsupportedOperationException(); }
	public void setMaxPlayers(int maxPlayers) { throw new UnsupportedOperationException(); }
	public boolean isRemote() { throw new UnsupportedOperationException(); }
	public String getHostname() { throw new UnsupportedOperationException(); }
	public int getPort() { throw new UnsupportedOperationException(); }
	public String getMotd() { throw new UnsupportedOperationException(); }
	public void createGui() { throw new UnsupportedOperationException(); }
	public int getSpawnProtectionRadius() { throw new UnsupportedOperationException(); }
	public void setSpawnProtectionRadius(int spawnProtectionRadius) { throw new UnsupportedOperationException(); }
	public boolean isSpawnProtected(ServerWorld world, BlockPos pos, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean acceptsStatusQuery() { throw new UnsupportedOperationException(); }
	public void setStatusReplies(boolean statusReplies) { throw new UnsupportedOperationException(); }
	public boolean hideOnlinePlayers() { throw new UnsupportedOperationException(); }
	public void setHideOnlinePlayers(boolean hideOnlinePlayers) { throw new UnsupportedOperationException(); }
	public LeveledPermissionPredicate getOpPermissionLevel() { throw new UnsupportedOperationException(); }
	public void setOperatorUserPermissionLevel(LeveledPermissionPredicate operatorUserPermissionLevel) { throw new UnsupportedOperationException(); }
	public PermissionPredicate getFunctionPermissions() { throw new UnsupportedOperationException(); }
	public int getPlayerIdleTimeout() { throw new UnsupportedOperationException(); }
	public void setPlayerIdleTimeout(int playerIdleTimeout) { throw new UnsupportedOperationException(); }
	public int getStatusHeartbeatInterval() { throw new UnsupportedOperationException(); }
	public void setStatusHeartbeatInterval(int statusHeartbeatInterval) { throw new UnsupportedOperationException(); }
	public String getServerMotd() { throw new UnsupportedOperationException(); }
	public void setMotd(String motd) { throw new UnsupportedOperationException(); }
	public boolean shouldBroadcastRconToOps() { throw new UnsupportedOperationException(); }
	public boolean shouldBroadcastConsoleToOps() { throw new UnsupportedOperationException(); }
	public int getMaxWorldBorderRadius() { throw new UnsupportedOperationException(); }
	public int getNetworkCompressionThreshold() { throw new UnsupportedOperationException(); }
	public boolean shouldEnforceSecureProfile() { throw new UnsupportedOperationException(); }
	public boolean shouldLogIps() { throw new UnsupportedOperationException(); }
	protected boolean convertData() { throw new UnsupportedOperationException(); }
	private void sleepFiveSeconds() { throw new UnsupportedOperationException(); }
	public long getMaxTickTime() { throw new UnsupportedOperationException(); }
	public int getMaxChainedNeighborUpdates() { throw new UnsupportedOperationException(); }
	public String getPlugins() { throw new UnsupportedOperationException(); }
	public String executeRconCommand(String command) { throw new UnsupportedOperationException(); }
	public void shutdown() { throw new UnsupportedOperationException(); }
	public boolean isHost(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public int adjustTrackingDistance(int initialDistance) { throw new UnsupportedOperationException(); }
	public int getEntityBroadcastRange() { throw new UnsupportedOperationException(); }
	public void setEntityBroadcastRange(int entityBroadcastRange) { throw new UnsupportedOperationException(); }
	public String getLevelName() { throw new UnsupportedOperationException(); }
	public boolean syncChunkWrites() { throw new UnsupportedOperationException(); }
	public TextStream createFilterer(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public GameMode getForcedGameMode() { throw new UnsupportedOperationException(); }
	public boolean getForceGameMode() { throw new UnsupportedOperationException(); }
	public void setForceGameMode(boolean forceGameMode) { throw new UnsupportedOperationException(); }
	public GameMode getGameMode() { throw new UnsupportedOperationException(); }
	public void setGameMode(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public Optional<MinecraftServer.ServerResourcePackProperties> getResourcePackProperties() { throw new UnsupportedOperationException(); }
	public void endTickMetrics() { throw new UnsupportedOperationException(); }
	public DebugSampleLog getDebugSampleLog() { throw new UnsupportedOperationException(); }
	public boolean shouldPushTickTimeLog() { throw new UnsupportedOperationException(); }
	public boolean acceptsTransfers() { throw new UnsupportedOperationException(); }
	public void setAcceptTransfers(boolean acceptTransfers) { throw new UnsupportedOperationException(); }
	public ServerLinks getServerLinks() { throw new UnsupportedOperationException(); }
	public int getPauseWhenEmptySeconds() { throw new UnsupportedOperationException(); }
	public void setPauseWhenEmptySeconds(int pauseWhenEmptySeconds) { throw new UnsupportedOperationException(); }
	private static ServerLinks loadServerLinks(ServerPropertiesLoader propertiesLoader) { throw new UnsupportedOperationException(); }
	private static Optional<URI> parseBugReportLink(ServerPropertiesHandler propertiesHandler) { throw new UnsupportedOperationException(); }
	public Map<String, String> getCodeOfConductLanguages() { throw new UnsupportedOperationException(); }
	public MinecraftDedicatedServer() {}
}
