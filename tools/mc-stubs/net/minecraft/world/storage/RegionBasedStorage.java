package net.minecraft.world.storage;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.minecraft.SharedConstants;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.nbt.scanner.NbtScanner;
import net.minecraft.util.ThrowableDeliverer;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.path.PathUtil;
import org.jspecify.annotations.Nullable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Path;

public final class RegionBasedStorage implements AutoCloseable {
	public static String MCA_EXTENSION;
	private static int MAX_CACHE_SIZE;
	private Long2ObjectLinkedOpenHashMap<RegionFile> cachedRegionFiles;
	private StorageKey storageKey;
	private Path directory;
	private boolean dsync;
	public RegionBasedStorage(StorageKey storageKey, Path directory, boolean dsync) { throw new UnsupportedOperationException(); }
	private RegionFile getRegionFile(ChunkPos pos) throws IOException { throw new UnsupportedOperationException(); }
	public NbtCompound getTagAt(ChunkPos pos) throws IOException { throw new UnsupportedOperationException(); }
	public void scanChunk(ChunkPos chunkPos, NbtScanner scanner) throws IOException { throw new UnsupportedOperationException(); }
	protected void write(ChunkPos pos, NbtCompound nbt) throws IOException { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public void sync() throws IOException { throw new UnsupportedOperationException(); }
	public StorageKey getStorageKey() { throw new UnsupportedOperationException(); }
	public RegionBasedStorage() {}
}
