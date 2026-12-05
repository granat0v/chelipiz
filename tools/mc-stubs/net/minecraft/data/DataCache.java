package net.minecraft.data;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.common.hash.HashCode;
import com.google.common.hash.Hashing;
import com.mojang.logging.LogUtils;
import net.minecraft.GameVersion;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

public class DataCache {
	static Logger LOGGER;
	private static String CACHE_FILE_HEADER;
	private static char TAB_CHAR;
	private static char SPACE_CHAR;
	private Path root;
	private Path cachePath;
	private String versionName;
	private Map<String, CachedData> cachedDatas;
	private Set<String> dataWriters;
	public Set<Path> paths;
	private int totalSize;
	private int totalCacheMissCount;
	public DataCache(Path root, Collection<String> providerNames, GameVersion gameVersion) throws IOException { throw new UnsupportedOperationException(); }
	private Path getPath(String providerName) { throw new UnsupportedOperationException(); }
	private static CachedData parseOrCreateCache(Path root, Path dataProviderPath) { throw new UnsupportedOperationException(); }
	public boolean isVersionDifferent(String providerName) { throw new UnsupportedOperationException(); }
	public CompletableFuture<RunResult> run(String providerName, Runner runner) { throw new UnsupportedOperationException(); }
	public void store(RunResult runResult) { throw new UnsupportedOperationException(); }
	public void write() throws IOException { throw new UnsupportedOperationException(); }
	record CachedData(String version, ImmutableMap<Path, HashCode> data) {
		public HashCode get(Path path) { throw new UnsupportedOperationException(); }
		public int size() { throw new UnsupportedOperationException(); }
		public static CachedData parseCache(Path root, Path dataProviderPath) throws IOException { throw new UnsupportedOperationException(); }
		public void write(Path root, Path dataProviderPath, String description) { throw new UnsupportedOperationException(); }
	}
	static class CachedDataWriter implements DataWriter {
		private String providerName;
		private CachedData oldCache;
		private IntermediaryCache newCache;
		private AtomicInteger cacheMissCount;
		private boolean closed;
		public CachedDataWriter(String providerName, String version, CachedData oldCache) { throw new UnsupportedOperationException(); }
		private boolean isCacheInvalid(Path path, HashCode hashCode) { throw new UnsupportedOperationException(); }
		public void write(Path path, byte[] data, HashCode hashCode) throws IOException { throw new UnsupportedOperationException(); }
		public RunResult finish() { throw new UnsupportedOperationException(); }
		public CachedDataWriter() {}
	}
	record IntermediaryCache(String version, ConcurrentMap<Path, HashCode> data) {
		public void put(Path path, HashCode hashCode) { throw new UnsupportedOperationException(); }
		public CachedData toCachedData() { throw new UnsupportedOperationException(); }
	}
	public record RunResult(String providerName, CachedData cache, int cacheMissCount) {
	}
	public interface Runner {
		CompletableFuture<?> update(DataWriter writer);
	}
	public DataCache() {}
}
