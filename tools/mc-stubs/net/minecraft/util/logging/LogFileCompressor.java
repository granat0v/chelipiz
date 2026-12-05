package net.minecraft.util.logging;

import com.mojang.logging.LogUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class LogFileCompressor {
	static Logger LOGGER;
	private static int COMPRESSION_BUFFER_SIZE;
	private static String GZ_EXTENSION;
	private Path directory;
	private String extension;
	public LogFileCompressor(Path directory, String extension) { throw new UnsupportedOperationException(); }
	public static LogFileCompressor create(Path directory, String extension) throws IOException { throw new UnsupportedOperationException(); }
	public LogFileIterable getAll() throws IOException { throw new UnsupportedOperationException(); }
	private LogFile get(Path path) { throw new UnsupportedOperationException(); }
	static void compress(Path from, Path to) throws IOException { throw new UnsupportedOperationException(); }
	private static void compress(ReadableByteChannel source, Path outputPath) throws IOException { throw new UnsupportedOperationException(); }
	public Uncompressed createLogFile(LocalDate date) throws IOException { throw new UnsupportedOperationException(); }
	public record Compressed(Path path, LogId id) implements LogFile {
		public Reader getReader() throws IOException { throw new UnsupportedOperationException(); }
		public Compressed compress() { throw new UnsupportedOperationException(); }
	}
	public interface LogFile {
		Path path();
		LogId id();
		Reader getReader() throws IOException;
		Compressed compress() throws IOException;
	}
	public static class LogFileIterable implements Iterable<LogFile> {
		private List<LogFile> logs;
		public LogFileIterable(List<LogFile> logs) { throw new UnsupportedOperationException(); }
		public LogFileIterable removeExpired(LocalDate currentDate, int retentionDays) { throw new UnsupportedOperationException(); }
		public LogFileIterable compressAll() { throw new UnsupportedOperationException(); }
		public Iterator<LogFile> iterator() { throw new UnsupportedOperationException(); }
		public Stream<LogFile> stream() { throw new UnsupportedOperationException(); }
		public Set<LogId> toIdSet() { throw new UnsupportedOperationException(); }
		public LogFileIterable() {}
	}
	public record LogId(LocalDate date, int index) {
		private static DateTimeFormatter DATE_FORMATTER;
		public static LogId fromFileName(String fileName) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public String getFileName(String ext) { throw new UnsupportedOperationException(); }
	}
	public record Uncompressed(Path path, LogId id) implements LogFile {
		public FileChannel open() throws IOException { throw new UnsupportedOperationException(); }
		public Reader getReader() throws IOException { throw new UnsupportedOperationException(); }
		public Compressed compress() throws IOException { throw new UnsupportedOperationException(); }
	}
	public LogFileCompressor() {}
}
