package net.minecraft.client.realms;

import com.google.common.hash.Hashing;
import com.google.common.io.Files;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.realms.dto.WorldDownload;
import net.minecraft.client.realms.exception.RealmsDefaultUncaughtExceptionHandler;
import net.minecraft.client.realms.gui.screen.RealmsDownloadLatestWorldScreen;
import net.minecraft.nbt.NbtCrashException;
import net.minecraft.nbt.NbtException;
import net.minecraft.util.Util;
import net.minecraft.util.path.SymlinkValidationException;
import net.minecraft.world.level.storage.LevelStorage;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream;
import org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.output.CountingOutputStream;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import javax.annotation.CheckReturnValue;
import java.io.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.Locale;
import java.util.OptionalLong;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FileDownload {
	private static Logger LOGGER;
	private boolean cancelled;
	private boolean finished;
	private boolean error;
	private boolean extracting;
	private File backupFile;
	private File resourcePackPath;
	private CompletableFuture<?> future;
	private Thread currentThread;
	private static String[] INVALID_FILE_NAMES;
	private <T>T submit(CompletableFuture<T> future) throws Throwable { throw new UnsupportedOperationException(); }
	private static HttpClient createClient() { throw new UnsupportedOperationException(); }
	private static Builder createRequestBuilder(String uri) { throw new UnsupportedOperationException(); }
	public static OptionalLong contentLength(String uri) { throw new UnsupportedOperationException(); }
	public void downloadWorld(WorldDownload download, String message, RealmsDownloadLatestWorldScreen.DownloadStatus status, LevelStorage storage) { throw new UnsupportedOperationException(); }
	private void download(RealmsDownloadLatestWorldScreen.DownloadStatus status, HttpClient client, String uri, File output) throws IOException { throw new UnsupportedOperationException(); }
	public void cancel() { throw new UnsupportedOperationException(); }
	public boolean isFinished() { throw new UnsupportedOperationException(); }
	public boolean isError() { throw new UnsupportedOperationException(); }
	public boolean isExtracting() { throw new UnsupportedOperationException(); }
	public static String findAvailableFolderName(String folder) { throw new UnsupportedOperationException(); }
	private void untarGzipArchive(String name, File archive, LevelStorage storage) throws IOException { throw new UnsupportedOperationException(); }
	private void extract(String name, File archive, LevelStorage storage, RealmsDownloadLatestWorldScreen.DownloadStatus status) { throw new UnsupportedOperationException(); }
	private void validateAndCopy(RealmsDownloadLatestWorldScreen.DownloadStatus status, File file, WorldDownload download) { throw new UnsupportedOperationException(); }
	static class DownloadCountingOutputStream extends CountingOutputStream {
		private RealmsDownloadLatestWorldScreen.DownloadStatus status;
		public DownloadCountingOutputStream(OutputStream stream, RealmsDownloadLatestWorldScreen.DownloadStatus status) { throw new UnsupportedOperationException(); }
		protected void afterWrite(int n) throws IOException { throw new UnsupportedOperationException(); }
		public DownloadCountingOutputStream() {}
	}
}
