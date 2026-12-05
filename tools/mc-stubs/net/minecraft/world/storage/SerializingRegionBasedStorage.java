package net.minecraft.world.storage;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.*;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.*;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import net.minecraft.SharedConstants;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryOps;
import net.minecraft.server.world.ChunkErrorHandler;
import net.minecraft.util.Util;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.HeightLimitView;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.function.BiFunction;
import java.util.function.BooleanSupplier;
import java.util.function.Function;

public class SerializingRegionBasedStorage<R, P> implements AutoCloseable {
	static Logger LOGGER;
	private static String SECTIONS_KEY;
	private VersionedChunkStorage storageAccess;
	private Long2ObjectMap<Optional<R>> loadedElements;
	private LongLinkedOpenHashSet unsavedElements;
	private Codec<P> codec;
	private Function<R, P> serializer;
	private BiFunction<P, Runnable, R> deserializer;
	private Function<Runnable, R> factory;
	private DynamicRegistryManager registryManager;
	private ChunkErrorHandler errorHandler;
	protected HeightLimitView world;
	private LongSet loadedChunks;
	private Long2ObjectMap<CompletableFuture<Optional<LoadResult<P>>>> pendingLoads;
	private Object lock;
	public SerializingRegionBasedStorage(VersionedChunkStorage storageAccess, Codec<P> codec, Function<R, P> serializer, BiFunction<P, Runnable, R> deserializer, Function<Runnable, R> factory, DynamicRegistryManager registryManager, ChunkErrorHandler errorHandler, HeightLimitView world) { throw new UnsupportedOperationException(); }
	protected void tick(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	private void tickPendingLoads() { throw new UnsupportedOperationException(); }
	public void save() { throw new UnsupportedOperationException(); }
	public boolean hasUnsavedElements() { throw new UnsupportedOperationException(); }
	protected Optional<R> getIfLoaded(long pos) { throw new UnsupportedOperationException(); }
	protected Optional<R> get(long pos) { throw new UnsupportedOperationException(); }
	protected boolean isPosInvalid(long pos) { throw new UnsupportedOperationException(); }
	protected R getOrCreate(long pos) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> load(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	private void loadAndWait(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Optional<LoadResult<P>>> loadNbt(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	private void onLoad(ChunkPos chunkPos, LoadResult<P> result) { throw new UnsupportedOperationException(); }
	private void save(ChunkPos pos) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> serialize(ChunkPos chunkPos, DynamicOps<T> ops) { throw new UnsupportedOperationException(); }
	private static long chunkSectionPosAsLong(ChunkPos chunkPos, int y) { throw new UnsupportedOperationException(); }
	protected void onLoad(long pos) { throw new UnsupportedOperationException(); }
	protected void onUpdate(long pos) { throw new UnsupportedOperationException(); }
	public void saveChunk(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	record LoadResult<T>(Int2ObjectMap<T> sectionsByY, boolean versionChanged) {
		public static <T>LoadResult<T> fromNbt(Codec<T> sectionCodec, DynamicOps<NbtElement> ops, NbtElement nbt, VersionedChunkStorage storage, HeightLimitView world) { throw new UnsupportedOperationException(); }
	}
	public SerializingRegionBasedStorage() {}
}
