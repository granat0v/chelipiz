package net.minecraft.client.session.telemetry;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;
import net.minecraft.util.logging.LogFileCompressor;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class TelemetryLogManager implements AutoCloseable {
	private static Logger LOGGER;
	private static String FILE_EXTENSION;
	private static int RETENTION_DAYS;
	private LogFileCompressor compressor;
	private CompletableFuture<Optional<ThreadedLogWriter>> writer;
	public TelemetryLogManager(LogFileCompressor compressor) { throw new UnsupportedOperationException(); }
	public static CompletableFuture<Optional<TelemetryLogManager>> create(Path directory) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Optional<TelemetryLogger>> getLogger() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public TelemetryLogManager() {}
}
