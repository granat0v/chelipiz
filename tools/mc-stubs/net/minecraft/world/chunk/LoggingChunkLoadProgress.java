package net.minecraft.world.chunk;

import com.mojang.logging.LogUtils;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.slf4j.Logger;

public class LoggingChunkLoadProgress implements ChunkLoadProgress {
	private static long LOG_INTERVAL_MS;
	private static Logger LOGGER;
	private boolean player;
	private DeltaChunkLoadProgress delegate;
	private boolean done;
	private long startTimeMs;
	private long nextLogTimeMs;
	public LoggingChunkLoadProgress(boolean player) { throw new UnsupportedOperationException(); }
	public static LoggingChunkLoadProgress withoutPlayer() { throw new UnsupportedOperationException(); }
	public static LoggingChunkLoadProgress withPlayer() { throw new UnsupportedOperationException(); }
	public void init(ChunkLoadProgress.Stage stage, int chunks) { throw new UnsupportedOperationException(); }
	public void progress(ChunkLoadProgress.Stage stage, int fullChunks, int totalChunks) { throw new UnsupportedOperationException(); }
	public void finish(ChunkLoadProgress.Stage stage) { throw new UnsupportedOperationException(); }
	public void initSpawnPos(RegistryKey<World> worldKey, ChunkPos spawnChunk) { throw new UnsupportedOperationException(); }
	public LoggingChunkLoadProgress() {}
}
