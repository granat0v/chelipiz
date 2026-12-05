package net.minecraft.server.integrated;

import com.google.common.base.MoreObjects;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.LanServerPinger;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.SaveLoader;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.stat.Stats;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.ReadView;
import net.minecraft.util.ApiServices;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.ModStatus;
import net.minecraft.util.SystemDetails;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.util.profiler.MultiValueDebugSampleLogImpl;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.GameMode;
import net.minecraft.world.chunk.ChunkLoadProgress;
import net.minecraft.world.debug.gizmo.GizmoCollectorImpl;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.storage.StorageKey;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.function.BooleanSupplier;

public class IntegratedServer extends MinecraftServer {
	private static Logger LOGGER;
	private static int AUTOSAVE_INTERVAL_MINUTES;
	public static int LAN_PORT_RANGE;
	private MinecraftClient client;
	private boolean paused;
	private int lanPort;
	private GameMode forcedGameMode;
	private LanServerPinger lanPinger;
	private UUID localPlayerUuid;
	private int simulationDistance;
	private List<GizmoCollectorImpl.Entry> gizmoEntries;
	private GizmoCollectorImpl gizmoCollector;
	public IntegratedServer(Thread serverThread, MinecraftClient client, LevelStorage.Session session, ResourcePackManager dataPackManager, SaveLoader saveLoader, ApiServices apiServices, ChunkLoadProgress chunkLoadProgress) { throw new UnsupportedOperationException(); }
	public boolean setupServer() { throw new UnsupportedOperationException(); }
	public boolean isPaused() { throw new UnsupportedOperationException(); }
	public void processPacketsAndTick(boolean sprint) { throw new UnsupportedOperationException(); }
	public void tick(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	protected MultiValueDebugSampleLogImpl getDebugSampleLog() { throw new UnsupportedOperationException(); }
	public boolean shouldPushTickTimeLog() { throw new UnsupportedOperationException(); }
	private void incrementTotalWorldTimeStat() { throw new UnsupportedOperationException(); }
	public boolean shouldBroadcastRconToOps() { throw new UnsupportedOperationException(); }
	public boolean shouldBroadcastConsoleToOps() { throw new UnsupportedOperationException(); }
	public Path getRunDirectory() { throw new UnsupportedOperationException(); }
	public boolean isDedicated() { throw new UnsupportedOperationException(); }
	public int getRateLimit() { throw new UnsupportedOperationException(); }
	public boolean isUsingNativeTransport() { throw new UnsupportedOperationException(); }
	public void setCrashReport(CrashReport report) { throw new UnsupportedOperationException(); }
	public SystemDetails addExtraSystemDetails(SystemDetails details) { throw new UnsupportedOperationException(); }
	public ModStatus getModStatus() { throw new UnsupportedOperationException(); }
	public boolean openToLan(GameMode gameMode, boolean cheatsAllowed, int port) { throw new UnsupportedOperationException(); }
	public void shutdown() { throw new UnsupportedOperationException(); }
	public void stop(boolean waitForShutdown) { throw new UnsupportedOperationException(); }
	public boolean isRemote() { throw new UnsupportedOperationException(); }
	public int getServerPort() { throw new UnsupportedOperationException(); }
	public void setDefaultGameMode(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public LeveledPermissionPredicate getOpPermissionLevel() { throw new UnsupportedOperationException(); }
	public LeveledPermissionPredicate getFunctionPermissions() { throw new UnsupportedOperationException(); }
	public void setLocalPlayerUuid(UUID localPlayerUuid) { throw new UnsupportedOperationException(); }
	public boolean isHost(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public int adjustTrackingDistance(int initialDistance) { throw new UnsupportedOperationException(); }
	public boolean syncChunkWrites() { throw new UnsupportedOperationException(); }
	public GameMode getForcedGameMode() { throw new UnsupportedOperationException(); }
	public GlobalPos getSpawnPos() { throw new UnsupportedOperationException(); }
	public boolean saveAll(boolean suppressLogs, boolean flush, boolean force) { throw new UnsupportedOperationException(); }
	private void checkLowDiskSpaceWarning() { throw new UnsupportedOperationException(); }
	public void onChunkLoadFailure(Throwable exception, StorageKey key, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void onChunkSaveFailure(Throwable exception, StorageKey key, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public int getMaxPlayerCount() { throw new UnsupportedOperationException(); }
	public Collection<GizmoCollectorImpl.Entry> getGizmoEntries() { throw new UnsupportedOperationException(); }
	public IntegratedServer() {}
}
