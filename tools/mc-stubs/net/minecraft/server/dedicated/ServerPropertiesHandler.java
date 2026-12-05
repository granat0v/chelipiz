package net.minecraft.server.dedicated;

import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JsonOps;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.command.permission.PermissionLevel;
import net.minecraft.network.encryption.BearerToken;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.resource.DataPackSettings;
import net.minecraft.server.MinecraftServer;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.WorldPreset;
import net.minecraft.world.gen.WorldPresets;
import net.minecraft.world.gen.chunk.FlatChunkGenerator;
import net.minecraft.world.gen.chunk.FlatChunkGeneratorConfig;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public class ServerPropertiesHandler extends AbstractPropertiesHandler<ServerPropertiesHandler> {
	static Logger LOGGER;
	private static Pattern SHA1_PATTERN;
	private static Splitter COMMA_SPLITTER;
	public static String MANAGEMENT_SERVER_TLS_ENABLED;
	public static String MANAGEMENT_SERVER_TLS_KEYSTORE;
	public static String MANAGEMENT_SERVER_TLS_KEYSTORE_PASSWORD;
	public boolean onlineMode;
	public boolean preventProxyConnections;
	public String serverIp;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Boolean> allowFlight;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<String> motd;
	public boolean enableCodeOfConduct;
	public String bugReportLink;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Boolean> forceGameMode;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Boolean> enforceWhitelist;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Difficulty> difficulty;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<GameMode> gameMode;
	public String levelName;
	public int serverPort;
	public boolean managementServerEnabled;
	public String managementServerHost;
	public int managementServerPort;
	public String managementServerSecret;
	public boolean managementServerTlsEnabled;
	public String managementServerTlsKeystore;
	public String managementServerKeystorePassword;
	public String managementServerAllowedOrigin;
	public Boolean announcePlayerAchievements;
	public boolean enableQuery;
	public int queryPort;
	public boolean enableRcon;
	public int rconPort;
	public String rconPassword;
	public boolean hardcore;
	public boolean useNativeTransport;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Integer> spawnProtection;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<LeveledPermissionPredicate> opPermissionLevel;
	public LeveledPermissionPredicate functionPermissionLevel;
	public long maxTickTime;
	public int maxChainedNeighborUpdates;
	public int rateLimit;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Integer> viewDistance;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Integer> simulationDistance;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Integer> maxPlayers;
	public int networkCompressionThreshold;
	public boolean broadcastRconToOps;
	public boolean broadcastConsoleToOps;
	public int maxWorldSize;
	public boolean syncChunkWrites;
	public String regionFileCompression;
	public boolean enableJmxMonitoring;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Boolean> enableStatus;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Boolean> hideOnlinePlayers;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Integer> entityBroadcastRangePercentage;
	public String textFilteringConfig;
	public int textFilteringVersion;
	public Optional<MinecraftServer.ServerResourcePackProperties> serverResourcePackProperties;
	public DataPackSettings dataPackSettings;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Integer> playerIdleTimeout;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Integer> statusHeartbeatInterval;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Boolean> whiteList;
	public boolean enforceSecureProfile;
	public boolean logIps;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Integer> pauseWhenEmptySeconds;
	private ServerPropertiesHandler.WorldGenProperties worldGenProperties;
	public GeneratorOptions generatorOptions;
	public AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Boolean> acceptsTransfers;
	public ServerPropertiesHandler(Properties properties) { throw new UnsupportedOperationException(); }
	public static ServerPropertiesHandler load(Path path) { throw new UnsupportedOperationException(); }
	protected ServerPropertiesHandler create(DynamicRegistryManager dynamicRegistryManager, Properties properties) { throw new UnsupportedOperationException(); }
	private static Text parseResourcePackPrompt(String prompt) { throw new UnsupportedOperationException(); }
	private static Optional<MinecraftServer.ServerResourcePackProperties> getServerResourcePackProperties(String id, String url, String sha1, String hash, boolean required, String prompt) { throw new UnsupportedOperationException(); }
	private static DataPackSettings parseDataPackSettings(String enabled, String disabled) { throw new UnsupportedOperationException(); }
	public static LeveledPermissionPredicate parsePermissionLevel(String value) { throw new UnsupportedOperationException(); }
	public static String permissionLevelToString(LeveledPermissionPredicate level) { throw new UnsupportedOperationException(); }
	public DimensionOptionsRegistryHolder createDimensionsRegistryHolder(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	record WorldGenProperties(JsonObject generatorSettings, String levelType) {
		private static Map<String, RegistryKey<WorldPreset>> LEVEL_TYPE_TO_PRESET_KEY;
		public DimensionOptionsRegistryHolder createDimensionsRegistryHolder(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	}
	public ServerPropertiesHandler() {}
}
