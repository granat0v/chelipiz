package net.minecraft.util;

import com.google.common.collect.ImmutableMap;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class ZipCompressor implements Closeable {
	private static Logger LOGGER;
	private Path file;
	private Path temp;
	private FileSystem zip;
	public ZipCompressor(Path file) { throw new UnsupportedOperationException(); }
	public void write(Path target, String content) { throw new UnsupportedOperationException(); }
	public void copy(Path target, File source) { throw new UnsupportedOperationException(); }
	public void copyAll(Path source) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public ZipCompressor() {}
}
