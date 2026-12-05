package net.minecraft.client.session.telemetry;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.logging.LogWriter;
import net.minecraft.util.thread.SimpleConsecutiveExecutor;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.concurrent.Executor;

public class ThreadedLogWriter implements AutoCloseable {
	private static Logger LOGGER;
	private LogWriter<SentTelemetryEvent> writer;
	private SimpleConsecutiveExecutor executor;
	public ThreadedLogWriter(FileChannel channel, Executor executor) { throw new UnsupportedOperationException(); }
	public TelemetryLogger getLogger() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public ThreadedLogWriter() {}
}
