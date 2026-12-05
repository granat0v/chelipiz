package net.minecraft.world.updater;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Reference2FloatMap;
import it.unimi.dsi.fastutil.objects.Reference2FloatMaps;
import it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap;
import net.minecraft.SharedConstants;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerChunkLoadingManager;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.PersistentStateManager;
import net.minecraft.world.SaveProperties;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.storage.RecreationStorage;
import net.minecraft.world.storage.RegionFile;
import net.minecraft.world.storage.StorageKey;
import net.minecraft.world.storage.VersionedChunkStorage;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ThreadFactory;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class WorldUpdater implements AutoCloseable {
	static Logger LOGGER;
	static Pattern REGION_FILE_PATTERN;
	private static ThreadFactory UPDATE_THREAD_FACTORY;
	private static String NEW_DIRECTORY_PREFIX;
	private static int POI_STABLE_DATA_VERSION;
	static Text UPGRADING_POI_TEXT;
	static Text FINISHED_POI_TEXT;
	static Text UPGRADING_ENTITIES_TEXT;
	static Text FINISHED_ENTITIES_TEXT;
	static Text UPGRADING_CHUNKS_TEXT;
	static Text FINISHED_CHUNKS_TEXT;
	public Registry<DimensionOptions> dimensionOptionsRegistry;
	public Set<RegistryKey<World>> worldKeys;
	public boolean eraseCache;
	public boolean recreateRegionFiles;
	public LevelStorage.Session session;
	public DataFixer dataFixer;
	public PersistentStateManager persistentStateManager;
	public boolean keepUpgradingChunks;
	public float progress;
	public int totalChunkCount;
	public int totalRegionCount;
	public int upgradedChunkCount;
	public int skippedChunkCount;
	public Text status;
	public Reference2FloatMap<RegistryKey<World>> dimensionProgress;
	private Thread updateThread;
	private boolean done;
	public WorldUpdater(LevelStorage.Session session, DataFixer dataFixer, SaveProperties saveProperties, DynamicRegistryManager registries, boolean eraseCache, boolean recreateRegionFiles) { throw new UnsupportedOperationException(); }
	public void cancel() { throw new UnsupportedOperationException(); }
	private void updateWorld() { throw new UnsupportedOperationException(); }
	public boolean isDone() { throw new UnsupportedOperationException(); }
	public Set<RegistryKey<World>> getWorlds() { throw new UnsupportedOperationException(); }
	public float getProgress(RegistryKey<World> world) { throw new UnsupportedOperationException(); }
	public float getProgress() { throw new UnsupportedOperationException(); }
	public int getTotalChunkCount() { throw new UnsupportedOperationException(); }
	public int getUpgradedChunkCount() { throw new UnsupportedOperationException(); }
	public int getSkippedChunkCount() { throw new UnsupportedOperationException(); }
	public Text getStatus() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	static Path getNewDirectoryPath(Path current) { throw new UnsupportedOperationException(); }
	abstract class ChunkPosKeyedStorageUpdate extends Update {
		public ChunkPosKeyedStorageUpdate(DataFixTypes dataFixTypes, String targetName, Text upgradingText, Text finishedText) { throw new UnsupportedOperationException(); }
		protected VersionedChunkStorage openStorage(StorageKey storageKey, Path directory) { throw new UnsupportedOperationException(); }
		protected boolean update(VersionedChunkStorage storage, ChunkPos chunkPos, RegistryKey<World> worldKey) { throw new UnsupportedOperationException(); }
		protected abstract NbtCompound updateNbt(VersionedChunkStorage storage, NbtCompound nbt);
		public ChunkPosKeyedStorageUpdate() {}
	}
	class EntitiesUpdate extends ChunkPosKeyedStorageUpdate {
		public EntitiesUpdate() { throw new UnsupportedOperationException(); }
		protected NbtCompound updateNbt(VersionedChunkStorage storage, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	}
	class PoiUpdate extends ChunkPosKeyedStorageUpdate {
		public PoiUpdate() { throw new UnsupportedOperationException(); }
		protected NbtCompound updateNbt(VersionedChunkStorage storage, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	}
	record Region(RegionFile file, List<ChunkPos> chunksToUpgrade) {
	}
	class RegionUpdate extends Update {
		public RegionUpdate() { throw new UnsupportedOperationException(); }
		protected boolean update(VersionedChunkStorage storage, ChunkPos chunkPos, RegistryKey<World> worldKey) { throw new UnsupportedOperationException(); }
		protected VersionedChunkStorage openStorage(StorageKey storageKey, Path directory) { throw new UnsupportedOperationException(); }
	}
	abstract class Update {
		private Text upgradingText;
		private Text finishedText;
		private String name;
		private String targetName;
		protected CompletableFuture<Void> pendingUpdateFuture;
		protected DataFixTypes dataFixTypes;
		public Update(DataFixTypes dataFixTypes, String name, String targetName, Text upgradingText, Text finishedText) { throw new UnsupportedOperationException(); }
		public void update() { throw new UnsupportedOperationException(); }
		private List<WorldData> listWorldData() { throw new UnsupportedOperationException(); }
		protected abstract VersionedChunkStorage openStorage(StorageKey storageKey, Path directory);
		private ListIterator<Region> enumerateRegions(StorageKey key, Path regionDirectory) { throw new UnsupportedOperationException(); }
		private static List<Region> listRegions(StorageKey key, Path regionDirectory) { throw new UnsupportedOperationException(); }
		private boolean updateChunk(RegistryKey<World> worldKey, VersionedChunkStorage storage, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
		protected abstract boolean update(VersionedChunkStorage storage, ChunkPos chunkPos, RegistryKey<World> worldKey);
		private void recreate(RegionFile regionFile) { throw new UnsupportedOperationException(); }
		public Update() {}
	}
	record WorldData(RegistryKey<World> dimensionKey, VersionedChunkStorage storage, ListIterator<Region> files) {
	}
	public WorldUpdater() {}
}
