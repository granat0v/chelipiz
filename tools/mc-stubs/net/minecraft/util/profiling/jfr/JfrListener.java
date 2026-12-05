package net.minecraft.util.profiling.jfr;

import com.mojang.logging.LogUtils;
import net.minecraft.Bootstrap;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.function.Supplier;

public class JfrListener {
	private static Logger LOGGER;
	private Runnable stopCallback;
	public JfrListener(Runnable stopCallback) { throw new UnsupportedOperationException(); }
	public void stop(Path dumpPath) { throw new UnsupportedOperationException(); }
	private static void log(Supplier<String> logSupplier) { throw new UnsupportedOperationException(); }
	private static void warn(Supplier<String> logSupplier, Throwable throwable) { throw new UnsupportedOperationException(); }
	public JfrListener() {}
}
