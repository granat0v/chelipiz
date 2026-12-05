package net.minecraft.util.logging;

import com.mojang.logging.LogUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.OutputStream;

public class DebugLoggerPrintStream extends LoggerPrintStream {
	private static Logger LOGGER;
	private static int CALLER_STACK_DEPTH;
	public DebugLoggerPrintStream(String name, OutputStream outputStream) { throw new UnsupportedOperationException(); }
	protected void log(String message) { throw new UnsupportedOperationException(); }
	public DebugLoggerPrintStream() {}
}
