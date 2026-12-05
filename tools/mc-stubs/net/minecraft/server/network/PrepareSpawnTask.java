package net.minecraft.server.network;

import com.mojang.logging.LogUtils;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.world.ChunkTicketType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.ReadView;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.WorldProperties;
import net.minecraft.world.chunk.ChunkLoadProgress;
import net.minecraft.world.chunk.ChunkLoadingCounter;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class PrepareSpawnTask implements ServerPlayerConfigurationTask {
	static Logger LOGGER;
	public static ServerPlayerConfigurationTask.Key KEY;
	public static int CHUNK_LOAD_RADIUS;
	public MinecraftServer server;
	public PlayerConfigEntry player;
	public ChunkLoadProgress chunkLoadProgress;
	private PrepareSpawnTask.Stage stage;
	public PrepareSpawnTask(MinecraftServer server, PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public void sendPacket(Consumer<Packet<?>> sender) { throw new UnsupportedOperationException(); }
	public boolean hasFinished() { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity onReady(ClientConnection connection, ConnectedClientData clientData) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void onDisconnected() { throw new UnsupportedOperationException(); }
	public ServerPlayerConfigurationTask.Key getKey() { throw new UnsupportedOperationException(); }
	final class LoadPlayerChunks implements PrepareSpawnTask.Stage {
		private ServerWorld world;
		private CompletableFuture<Vec3d> spawnPos;
		private Vec2f rotation;
		private CompletableFuture<?> chunkLoadingFuture;
		private ChunkLoadingCounter chunkCounter;
		public LoadPlayerChunks(ServerWorld world, CompletableFuture<Vec3d> spawnPos, Vec2f rotation) { throw new UnsupportedOperationException(); }
		public void cancel() { throw new UnsupportedOperationException(); }
		public PrepareSpawnTask.PlayerSpawn tryFinish() { throw new UnsupportedOperationException(); }
		public LoadPlayerChunks() {}
	}
	final class PlayerSpawn implements PrepareSpawnTask.Stage {
		private ServerWorld world;
		private Vec3d spawnPos;
		private Vec2f rotation;
		public PlayerSpawn(ServerWorld world, Vec3d spawnPos, Vec2f rotation) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public ServerPlayerEntity onReady(ClientConnection connection, ConnectedClientData clientData) { throw new UnsupportedOperationException(); }
		public PlayerSpawn() {}
	}
	interface Stage {
	}
	public PrepareSpawnTask() {}
}
