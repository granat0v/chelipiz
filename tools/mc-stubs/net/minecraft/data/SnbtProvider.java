package net.minecraft.data;

import com.google.common.collect.Lists;
import com.google.common.hash.HashCode;
import com.google.common.hash.Hashing;
import com.google.common.hash.HashingOutputStream;
import com.mojang.logging.LogUtils;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.NbtIo;
import net.minecraft.util.Util;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class SnbtProvider implements DataProvider {
	private static Logger LOGGER;
	private DataOutput output;
	private Iterable<Path> paths;
	private List<Tweaker> tweakers;
	public SnbtProvider(DataOutput output, Iterable<Path> paths) { throw new UnsupportedOperationException(); }
	public SnbtProvider addWriter(Tweaker tweaker) { throw new UnsupportedOperationException(); }
	private NbtCompound applyTweakers(String key, NbtCompound compound) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	private String getFileName(Path root, Path file) { throw new UnsupportedOperationException(); }
	private CompressedData toCompressedNbt(Path path, String name) { throw new UnsupportedOperationException(); }
	private void writeNbt(DataWriter writer, CompressedData data, Path root) { throw new UnsupportedOperationException(); }
	record CompressedData(String name, byte bytes, HashCode sha1) {
	}
	static class CompressionException extends RuntimeException {
		public CompressionException(Path path, Throwable cause) { throw new UnsupportedOperationException(); }
		public CompressionException() {}
	}
	public interface Tweaker {
		NbtCompound write(String name, NbtCompound nbt);
	}
	public SnbtProvider() {}
}
