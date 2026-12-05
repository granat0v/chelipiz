package net.minecraft.world.level.storage;

import com.google.common.collect.Maps;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.Lifecycle;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.datafixer.Schemas;
import net.minecraft.nbt.*;
import net.minecraft.nbt.scanner.ExclusiveNbtCollector;
import net.minecraft.nbt.scanner.NbtScanQuery;
import net.minecraft.registry.*;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.SaveLoading;
import net.minecraft.text.Text;
import net.minecraft.util.DateTimeFormatters;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashMemoryReserve;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.path.*;
import net.minecraft.world.PlayerSaveHandler;
import net.minecraft.world.SaveProperties;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.level.LevelInfo;
import net.minecraft.world.level.LevelProperties;
import net.minecraft.world.level.WorldGenSettings;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class LevelStorage {
	static Logger LOGGER;
	public static String DATA_KEY;
	public static String ALLOWED_SYMLINKS_FILE_NAME;
	private static int FORMAT_ANVIL;
	private static int FORMAT_MC_REGION;
	private static long RECOMMENDED_USABLE_SPACE_BYTES;
	private static int MAX_DELETE_ATTEMPTS;
	private static long DELETE_RETRY_DELAY_MS;
	private static PathMatcher DEFAULT_ALLOWED_SYMLINK_MATCHER;
	private Path savesDirectory;
	private Path backupsDirectory;
	public DataFixer dataFixer;
	private SymlinkFinder symlinkFinder;
	public LevelStorage(Path savesDirectory, Path backupsDirectory, SymlinkFinder symlinkFinder, DataFixer dataFixer) { throw new UnsupportedOperationException(); }
	public static SymlinkFinder createSymlinkFinder(Path allowedSymlinksFile) { throw new UnsupportedOperationException(); }
	public static LevelStorage create(Path path) { throw new UnsupportedOperationException(); }
	public static DataConfiguration parseDataPackSettings(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public static SaveLoading.DataPacks parseDataPacks(Dynamic<?> dynamic, ResourcePackManager dataPackManager, boolean safeMode) { throw new UnsupportedOperationException(); }
	public static ParsedSaveProperties parseSaveProperties(Dynamic<?> dynamic, DataConfiguration dataConfiguration, Registry<DimensionOptions> dimensionsRegistry, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public String getFormatName() { throw new UnsupportedOperationException(); }
	public LevelList getLevelList() throws LevelStorageException { throw new UnsupportedOperationException(); }
	public CompletableFuture<List<LevelSummary>> loadSummaries(LevelList levels) { throw new UnsupportedOperationException(); }
	static NbtCompound readLevelProperties(Path path) throws IOException { throw new UnsupportedOperationException(); }
	static Dynamic<?> readLevelProperties(Path path, DataFixer dataFixer) throws IOException { throw new UnsupportedOperationException(); }
	private LevelSummary readSummary(LevelSave save, boolean locked) { throw new UnsupportedOperationException(); }
	private static long getLastModifiedTime(LevelSave save) { throw new UnsupportedOperationException(); }
	static Instant getLastModifiedTime(Path path) { throw new UnsupportedOperationException(); }
	LevelSummary parseSummary(Dynamic<?> dynamic, LevelSave save, boolean locked) { throw new UnsupportedOperationException(); }
	private static FeatureSet parseEnabledFeatures(Dynamic<?> levelData) { throw new UnsupportedOperationException(); }
	private static NbtElement loadCompactLevelData(Path path) throws IOException { throw new UnsupportedOperationException(); }
	public boolean isLevelNameValid(String name) { throw new UnsupportedOperationException(); }
	public boolean levelExists(String name) { throw new UnsupportedOperationException(); }
	public Path resolve(String name) { throw new UnsupportedOperationException(); }
	public Path getSavesDirectory() { throw new UnsupportedOperationException(); }
	public Path getBackupsDirectory() { throw new UnsupportedOperationException(); }
	public Session createSession(String directoryName) throws IOException, SymlinkValidationException { throw new UnsupportedOperationException(); }
	public Session createSessionWithoutSymlinkCheck(String directoryName) throws IOException { throw new UnsupportedOperationException(); }
	public SymlinkFinder getSymlinkFinder() { throw new UnsupportedOperationException(); }
	public record LevelList(List<LevelSave> levels) implements Iterable<LevelSave> {
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public Iterator<LevelSave> iterator() { throw new UnsupportedOperationException(); }
	}
	public record LevelSave(Path path) {
		public String getRootPath() { throw new UnsupportedOperationException(); }
		public Path getLevelDatPath() { throw new UnsupportedOperationException(); }
		public Path getLevelDatOldPath() { throw new UnsupportedOperationException(); }
		public Path getCorruptedLevelDatPath(ZonedDateTime dateTime) { throw new UnsupportedOperationException(); }
		public Path getRawLevelDatPath(ZonedDateTime dateTime) { throw new UnsupportedOperationException(); }
		public Path getIconPath() { throw new UnsupportedOperationException(); }
		public Path getSessionLockPath() { throw new UnsupportedOperationException(); }
		public Path getPath(WorldSavePath savePath) { throw new UnsupportedOperationException(); }
	}
	public class Session implements AutoCloseable {
		public SessionLock lock;
		public LevelSave directory;
		private String directoryName;
		private Map<WorldSavePath, Path> paths;
		public Session(String directoryName, Path path) throws IOException { throw new UnsupportedOperationException(); }
		public long getUsableSpace() { throw new UnsupportedOperationException(); }
		public boolean shouldShowLowDiskSpaceWarning() { throw new UnsupportedOperationException(); }
		public void tryClose() { throw new UnsupportedOperationException(); }
		public LevelStorage getLevelStorage() { throw new UnsupportedOperationException(); }
		public LevelSave getDirectory() { throw new UnsupportedOperationException(); }
		public String getDirectoryName() { throw new UnsupportedOperationException(); }
		public Path getDirectory(WorldSavePath savePath) { throw new UnsupportedOperationException(); }
		public Path getWorldDirectory(RegistryKey<World> key) { throw new UnsupportedOperationException(); }
		private void checkValid() { throw new UnsupportedOperationException(); }
		public PlayerSaveHandler createSaveHandler() { throw new UnsupportedOperationException(); }
		public LevelSummary getLevelSummary(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
		public Dynamic<?> readLevelProperties() throws IOException { throw new UnsupportedOperationException(); }
		public Dynamic<?> readOldLevelProperties() throws IOException { throw new UnsupportedOperationException(); }
		private Dynamic<?> readLevelProperties(boolean old) throws IOException { throw new UnsupportedOperationException(); }
		public void backupLevelDataFile(DynamicRegistryManager registryManager, SaveProperties saveProperties) { throw new UnsupportedOperationException(); }
		public void backupLevelDataFile(DynamicRegistryManager registryManager, SaveProperties saveProperties, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		private void save(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public Optional<Path> getIconFile() { throw new UnsupportedOperationException(); }
		public void deleteSessionLock() throws IOException { throw new UnsupportedOperationException(); }
		public void save(String name) throws IOException { throw new UnsupportedOperationException(); }
		public void removePlayerAndSave(String name) throws IOException { throw new UnsupportedOperationException(); }
		private void save(Consumer<NbtCompound> nbtProcessor) throws IOException { throw new UnsupportedOperationException(); }
		public long createBackup() throws IOException { throw new UnsupportedOperationException(); }
		public boolean levelDatExists() { throw new UnsupportedOperationException(); }
		public void close() throws IOException { throw new UnsupportedOperationException(); }
		public boolean tryRestoreBackup() { throw new UnsupportedOperationException(); }
		public Instant getLastModifiedTime(boolean old) { throw new UnsupportedOperationException(); }
		public Session() {}
	}
	public LevelStorage() {}
}
