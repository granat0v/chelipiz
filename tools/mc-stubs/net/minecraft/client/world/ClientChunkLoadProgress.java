package net.minecraft.client.world;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Util;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkLoadMap;
import net.minecraft.world.chunk.ChunkLoadProgress;
import net.minecraft.world.chunk.DeltaChunkLoadProgress;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.concurrent.TimeUnit;

public class ClientChunkLoadProgress implements ChunkLoadProgress {
	static Logger LOGGER;
	private static long TIMEOUT_MILLIS;
	public static long WAIT_UNTIL_READY_MILLIS;
	private DeltaChunkLoadProgress delegate;
	private ChunkLoadMap chunkLoadMap;
	private ChunkLoadProgress.Stage stage;
	private ClientChunkLoadProgress.State state;
	private long extraWaitMillis;
	public ClientChunkLoadProgress() { throw new UnsupportedOperationException(); }
	public ClientChunkLoadProgress(long extraWaitMillis) { throw new UnsupportedOperationException(); }
	public void setChunkLoadMap(ChunkLoadMap map) { throw new UnsupportedOperationException(); }
	public void startWorldLoading(ClientPlayerEntity player, ClientWorld world, WorldRenderer renderer) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean isDone() { throw new UnsupportedOperationException(); }
	public void initialChunksComing() { throw new UnsupportedOperationException(); }
	public void init(ChunkLoadProgress.Stage stage, int chunks) { throw new UnsupportedOperationException(); }
	public void progress(ChunkLoadProgress.Stage stage, int fullChunks, int totalChunks) { throw new UnsupportedOperationException(); }
	public void finish(ChunkLoadProgress.Stage stage) { throw new UnsupportedOperationException(); }
	public void initSpawnPos(RegistryKey<World> worldKey, ChunkPos spawnChunk) { throw new UnsupportedOperationException(); }
	public ChunkLoadMap getChunkLoadMap() { throw new UnsupportedOperationException(); }
	public float getLoadProgress() { throw new UnsupportedOperationException(); }
	public boolean hasProgress() { throw new UnsupportedOperationException(); }
	interface State {
		default ClientChunkLoadProgress.State next() { throw new UnsupportedOperationException(); }
		default ClientChunkLoadProgress.State initialChunksComing() { throw new UnsupportedOperationException(); }
	}
	record Start(ClientPlayerEntity player, ClientWorld world, WorldRenderer worldRenderer, long timeoutAfter) implements ClientChunkLoadProgress.State {
		public ClientChunkLoadProgress.State initialChunksComing() { throw new UnsupportedOperationException(); }
	}
	record LoadChunks(ClientPlayerEntity player, ClientWorld world, WorldRenderer worldRenderer, long timeoutAfter) implements ClientChunkLoadProgress.State {
		public ClientChunkLoadProgress.State next() { throw new UnsupportedOperationException(); }
	}
	record Wait(long readyAt) implements ClientChunkLoadProgress.State {
	}
}
