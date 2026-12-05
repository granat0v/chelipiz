package net.minecraft.world.storage;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtInt;
import net.minecraft.nbt.scanner.NbtScanQuery;
import net.minecraft.nbt.scanner.NbtScanner;
import net.minecraft.nbt.scanner.SelectiveNbtCollector;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.thread.PrioritizedConsecutiveExecutor;
import net.minecraft.util.thread.TaskQueue;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Path;
import java.util.BitSet;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.SequencedMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Supplier;

public class StorageIoWorker implements NbtScannable, AutoCloseable {
	public static Supplier<NbtCompound> NULL_NBT_SUPPLIER;
	private static Logger LOGGER;
	private static int MAX_BLENDING_CACHE_SIZE;
	private static int BLENDING_REQUIRED_BEFORE_VERSION;
	private AtomicBoolean closed;
	private PrioritizedConsecutiveExecutor executor;
	private RegionBasedStorage storage;
	private SequencedMap<ChunkPos, Result> results;
	private Long2ObjectLinkedOpenHashMap<CompletableFuture<BitSet>> blendingStatusCaches;
	public StorageIoWorker(StorageKey storageKey, Path directory, boolean dsync) { throw new UnsupportedOperationException(); }
	public boolean needsBlending(ChunkPos chunkPos, int checkRadius) { throw new UnsupportedOperationException(); }
	private CompletableFuture<BitSet> getOrComputeBlendingStatus(int regionX, int regionZ) { throw new UnsupportedOperationException(); }
	private CompletableFuture<BitSet> computeBlendingStatus(int regionX, int regionZ) { throw new UnsupportedOperationException(); }
	private boolean requiresBlending(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> setResult(ChunkPos pos, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> setResult(ChunkPos pos, Supplier<NbtCompound> nbtSupplier) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Optional<NbtCompound>> readChunkData(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> completeAll(boolean sync) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> scanChunk(ChunkPos pos, NbtScanner scanner) { throw new UnsupportedOperationException(); }
	private <T>CompletableFuture<T> runChecked(Callable<T> task) { throw new UnsupportedOperationException(); }
	private <T>CompletableFuture<T> run(Supplier<T> task) { throw new UnsupportedOperationException(); }
	private void writeResult() { throw new UnsupportedOperationException(); }
	private void writeRemainingResults() { throw new UnsupportedOperationException(); }
	private void write(ChunkPos pos, Result result) { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	private void runRemainingTasks() { throw new UnsupportedOperationException(); }
	public StorageKey getStorageKey() { throw new UnsupportedOperationException(); }
	interface Callable<T> {
		T get() throws Exception;
	}
	enum Priority {
		FOREGROUND, BACKGROUND, SHUTDOWN;
	}
	static class Result {
		public NbtCompound nbt;
		public CompletableFuture<Void> future;
		public Result(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		NbtCompound copyNbt() { throw new UnsupportedOperationException(); }
		public Result() {}
	}
	public StorageIoWorker() {}
}
