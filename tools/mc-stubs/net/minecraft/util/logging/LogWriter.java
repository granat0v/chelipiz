package net.minecraft.util.logging;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import org.jspecify.annotations.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.io.Writer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.concurrent.atomic.AtomicInteger;

public class LogWriter<T> implements Closeable {
	private static Gson GSON;
	private static int NEWLINE;
	private Codec<T> codec;
	public FileChannel channel;
	private AtomicInteger refCount;
	public LogWriter(Codec<T> codec, FileChannel channel) { throw new UnsupportedOperationException(); }
	public static <T>LogWriter<T> create(Codec<T> codec, Path path) throws IOException { throw new UnsupportedOperationException(); }
	public void write(T object) throws IOException { throw new UnsupportedOperationException(); }
	public LogReader<T> getReader() throws IOException { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	void closeIfNotReferenced() throws IOException { throw new UnsupportedOperationException(); }
	public LogWriter() {}
}
