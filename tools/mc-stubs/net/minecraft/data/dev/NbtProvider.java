package net.minecraft.data.dev;

import com.google.common.hash.Hashing;
import com.google.common.hash.HashingOutputStream;
import com.mojang.logging.LogUtils;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.util.FixedBufferInputStream;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class NbtProvider implements DataProvider {
	private static Logger LOGGER;
	private static byte NEWLINE_BYTE;
	private Iterable<Path> paths;
	private DataOutput output;
	public NbtProvider(DataOutput output, Collection<Path> paths) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	private static String getLocation(Path inputPath, Path filePath) { throw new UnsupportedOperationException(); }
	public static Path convertNbtToSnbt(DataWriter writer, Path inputPath, String filename, Path outputPath) { throw new UnsupportedOperationException(); }
	public static void writeTo(DataWriter writer, Path path, String content) throws IOException { throw new UnsupportedOperationException(); }
	public NbtProvider() {}
}
