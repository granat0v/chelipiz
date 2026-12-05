package net.minecraft.util;

import com.google.common.hash.HashCode;
import com.google.common.hash.HashFunction;
import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.logging.LogWriter;
import net.minecraft.util.path.CacheFiles;
import net.minecraft.util.path.PathUtil;
import net.minecraft.util.thread.SimpleConsecutiveExecutor;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class Downloader implements AutoCloseable {
	private static Logger LOGGER;
	private static int MAX_RETAINED_CACHE_FILES;
	private Path directory;
	private LogWriter<Downloader.LogEntry> logWriter;
	private SimpleConsecutiveExecutor executor;
	public Downloader(Path directory) throws IOException { throw new UnsupportedOperationException(); }
	private Downloader.DownloadResult download(Downloader.Config config, Map<UUID, Downloader.DownloadEntry> entries) { throw new UnsupportedOperationException(); }
	private Either<String, Downloader.FileInfo> getFileInfo(Path path) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Downloader.DownloadResult> downloadAsync(Downloader.Config config, Map<UUID, Downloader.DownloadEntry> entries) { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public record Config(HashFunction hashFunction, int maxSize, Map<String, String> headers, Proxy proxy, NetworkUtils.DownloadListener listener) {
	}
	public record DownloadEntry(URL url, HashCode hash) {
	}
	public record DownloadResult(Map<UUID, Path> downloaded, Set<UUID> failed) {
	}
	record FileInfo(String name, long size) {
		public static Codec<Downloader.FileInfo> CODEC;
	}
	record LogEntry(UUID id, String url, Instant time, Optional<String> hash, Either<String, Downloader.FileInfo> errorOrFileInfo) {
		public static Codec<Downloader.LogEntry> CODEC;
	}
	public Downloader() {}
}
