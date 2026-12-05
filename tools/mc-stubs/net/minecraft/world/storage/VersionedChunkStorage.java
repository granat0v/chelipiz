package net.minecraft.world.storage;

import com.google.common.base.Suppliers;
import com.mojang.datafixers.DataFixer;
import com.mojang.serialization.Dynamic;
import net.minecraft.SharedConstants;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.updater.ChunkUpdater;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class VersionedChunkStorage implements AutoCloseable {
	private static String CONTEXT_KEY;
	private StorageIoWorker worker;
	private DataFixer dataFixer;
	private DataFixTypes dataFixTypes;
	private Supplier<ChunkUpdater> updaterFactory;
	public VersionedChunkStorage(StorageKey storageKey, Path directory, DataFixer dataFixer, boolean dsync, DataFixTypes dataFixTypes) { throw new UnsupportedOperationException(); }
	public VersionedChunkStorage(StorageKey storageKey, Path directory, DataFixer dataFixer, boolean dsync, DataFixTypes dataFixTypes, Supplier<ChunkUpdater> updaterFactory) { throw new UnsupportedOperationException(); }
	public boolean needsBlending(ChunkPos chunkPos, int checkRadius) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Optional<NbtCompound>> getNbt(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> setNbt(ChunkPos chunkPos, NbtCompound chunkTag) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> set(ChunkPos chunkPos, Supplier<NbtCompound> chunkTagFactory) { throw new UnsupportedOperationException(); }
	public NbtCompound updateChunkNbt(NbtCompound chunkNbt, int fallbackVersion, NbtCompound context) { throw new UnsupportedOperationException(); }
	public NbtCompound updateChunkNbt(NbtCompound chunkNbt, int fallbackVersion) { throw new UnsupportedOperationException(); }
	public Dynamic<NbtElement> updateChunkNbt(Dynamic<NbtElement> chunkNbt, int fallbackVersion) { throw new UnsupportedOperationException(); }
	public static void saveContextToNbt(NbtCompound nbt, NbtCompound context) { throw new UnsupportedOperationException(); }
	private static void removeContext(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	protected void markChunkDone(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> completeAll(boolean sync) { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public NbtScannable getWorker() { throw new UnsupportedOperationException(); }
	public StorageKey getStorageKey() { throw new UnsupportedOperationException(); }
	public VersionedChunkStorage() {}
}
