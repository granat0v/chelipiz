package net.minecraft.util.logging;

import com.mojang.logging.LogUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class LoggerPrintStream extends PrintStream {
	private static Logger LOGGER;
	protected String name;
	public LoggerPrintStream(String name, OutputStream out) { super((java.io.OutputStream) null); throw new UnsupportedOperationException(); }
	public void println(String message) { throw new UnsupportedOperationException(); }
	public void println(Object object) { throw new UnsupportedOperationException(); }
	protected void log(String message) { throw new UnsupportedOperationException(); }
	public LoggerPrintStream() { super((java.io.OutputStream) null); }
}
