package net.minecraft.test;

import com.google.common.base.Stopwatch;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.yggdrasil.ServicesKeySet;
import com.mojang.brigadier.StringReader;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Lifecycle;
import net.minecraft.command.argument.RegistrySelectorArgumentType;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.datafixer.Schemas;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.SimpleRegistry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.resource.DataPackSettings;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.*;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.dedicated.management.listener.BlankManagementListener;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.*;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.ReportType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.profiler.MultiValueDebugSampleLogImpl;
import net.minecraft.util.profiler.log.DebugSampleLog;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.WorldProperties;
import net.minecraft.world.chunk.LoggingChunkLoadProgress;
import net.minecraft.world.debug.gizmo.GizmoCollector;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.WorldPresets;
import net.minecraft.world.level.LevelInfo;
import net.minecraft.world.level.LevelProperties;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.Proxy;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;
import java.util.stream.Stream;
import java.util.stream.Stream.Builder;

public class TestServer extends MinecraftServer {
	private static Logger LOGGER;
	private static int RESULT_STRING_LOG_INTERVAL;
	private static int TEST_POS_XZ_RANGE;
	private static int TEST_SPAWN_Y;
	private static int VERIFICATION_RUNS_PER_ROTATION;
	private static ApiServices NONE_API_SERVICES;
	private static FeatureSet ENABLED_FEATURES;
	private static GeneratorOptions TEST_LEVEL;
	private MultiValueDebugSampleLogImpl debugSampleLog;
	private Optional<String> tests;
	private boolean verify;
	private List<GameTestBatch> batches;
	private Stopwatch stopwatch;
	private TestSet testSet;
	public static TestServer create(Thread thread, LevelStorage.Session session, ResourcePackManager resourcePackManager, Optional<String> tests, boolean verify) { throw new UnsupportedOperationException(); }
	public TestServer(Thread serverThread, LevelStorage.Session session, ResourcePackManager dataPackManager, SaveLoader saveLoader, Optional<String> tests, boolean verify) { throw new UnsupportedOperationException(); }
	public boolean setupServer() { throw new UnsupportedOperationException(); }
	private List<GameTestBatch> batch(ServerWorld world) { throw new UnsupportedOperationException(); }
	private static Stream<GameTestState> makeVerificationBatches(RegistryEntry.Reference<TestInstance> instance, ServerWorld world) { throw new UnsupportedOperationException(); }
	public static Stream<RegistryEntry.Reference<TestInstance>> selectInstances(DynamicRegistryManager registryManager, String selector) { throw new UnsupportedOperationException(); }
	public void tick(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	private static void logFailure(GameTestState state) { throw new UnsupportedOperationException(); }
	public DebugSampleLog getDebugSampleLog() { throw new UnsupportedOperationException(); }
	public boolean shouldPushTickTimeLog() { throw new UnsupportedOperationException(); }
	public void runTasksTillTickEnd() { throw new UnsupportedOperationException(); }
	public SystemDetails addExtraSystemDetails(SystemDetails details) { throw new UnsupportedOperationException(); }
	public void exit() { throw new UnsupportedOperationException(); }
	public void setCrashReport(CrashReport report) { throw new UnsupportedOperationException(); }
	private void runTestBatches(ServerWorld world) { throw new UnsupportedOperationException(); }
	private boolean isTesting() { throw new UnsupportedOperationException(); }
	public boolean isHardcore() { throw new UnsupportedOperationException(); }
	public LeveledPermissionPredicate getOpPermissionLevel() { throw new UnsupportedOperationException(); }
	public PermissionPredicate getFunctionPermissions() { throw new UnsupportedOperationException(); }
	public boolean shouldBroadcastRconToOps() { throw new UnsupportedOperationException(); }
	public boolean isDedicated() { throw new UnsupportedOperationException(); }
	public int getRateLimit() { throw new UnsupportedOperationException(); }
	public boolean isUsingNativeTransport() { throw new UnsupportedOperationException(); }
	public boolean isRemote() { throw new UnsupportedOperationException(); }
	public boolean shouldBroadcastConsoleToOps() { throw new UnsupportedOperationException(); }
	public boolean isHost(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public int getMaxPlayerCount() { throw new UnsupportedOperationException(); }
	static class DummyGameProfileResolver implements GameProfileResolver {
		public Optional<GameProfile> getProfileByName(String name) { throw new UnsupportedOperationException(); }
		public Optional<GameProfile> getProfileById(UUID id) { throw new UnsupportedOperationException(); }
	}
	static class DummyNameToIdCache implements NameToIdCache {
		private Set<PlayerConfigEntry> players;
		public void add(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
		public Optional<PlayerConfigEntry> findByName(String name) { throw new UnsupportedOperationException(); }
		public Optional<PlayerConfigEntry> getByUuid(UUID uuid) { throw new UnsupportedOperationException(); }
		public void setOfflineMode(boolean offlineMode) { throw new UnsupportedOperationException(); }
		public void save() { throw new UnsupportedOperationException(); }
	}
	public TestServer() {}
}
