package net.minecraft.world.storage;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.NbtList;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.storage.ReadView;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.thread.SimpleConsecutiveExecutor;
import net.minecraft.world.chunk.Chunk;
import org.slf4j.Logger;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class EntityChunkDataAccess implements ChunkDataAccess<Entity> {
	private static Logger LOGGER;
	private static String ENTITIES_KEY;
	private static String POSITION_KEY;
	private ServerWorld world;
	private VersionedChunkStorage storage;
	private LongSet emptyChunks;
	private SimpleConsecutiveExecutor taskExecutor;
	public EntityChunkDataAccess(VersionedChunkStorage storage, ServerWorld world, Executor executor) { throw new UnsupportedOperationException(); }
	public CompletableFuture<ChunkDataList<Entity>> readChunkData(ChunkPos pos) { throw new UnsupportedOperationException(); }
	private void validateChunkPosition(NbtCompound nbt, ChunkPos expectedPos) { throw new UnsupportedOperationException(); }
	private static ChunkDataList<Entity> emptyDataList(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public void writeChunkData(ChunkDataList<Entity> dataList) { throw new UnsupportedOperationException(); }
	private void handleSaveFailure(CompletableFuture<?> future, ChunkPos pos) { throw new UnsupportedOperationException(); }
	private void handleLoadFailure(CompletableFuture<?> future, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public void awaitAll(boolean sync) { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public EntityChunkDataAccess() {}
}
