package net.minecraft.nbt;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.nbt.scanner.NbtScanner;
import net.minecraft.util.DelegatingDataOutput;
import net.minecraft.util.FixedBufferInputStream;
import net.minecraft.util.Util;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import org.jspecify.annotations.Nullable;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class NbtIo {
	private static OpenOption[] OPEN_OPTIONS;
	public static NbtCompound readCompressed(Path path, NbtSizeTracker tagSizeTracker) throws IOException { throw new UnsupportedOperationException(); }
	private static DataInputStream decompress(InputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	private static DataOutputStream compress(OutputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	public static NbtCompound readCompressed(InputStream stream, NbtSizeTracker tagSizeTracker) throws IOException { throw new UnsupportedOperationException(); }
	public static void scanCompressed(Path path, NbtScanner scanner, NbtSizeTracker tracker) throws IOException { throw new UnsupportedOperationException(); }
	public static void scanCompressed(InputStream stream, NbtScanner scanner, NbtSizeTracker tracker) throws IOException { throw new UnsupportedOperationException(); }
	public static void writeCompressed(NbtCompound nbt, Path path) throws IOException { throw new UnsupportedOperationException(); }
	public static void writeCompressed(NbtCompound nbt, OutputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	public static void write(NbtCompound nbt, Path path) throws IOException { throw new UnsupportedOperationException(); }
	public static NbtCompound read(Path path) throws IOException { throw new UnsupportedOperationException(); }
	public static NbtCompound readCompound(DataInput input) throws IOException { throw new UnsupportedOperationException(); }
	public static NbtCompound readCompound(DataInput input, NbtSizeTracker tracker) throws IOException { throw new UnsupportedOperationException(); }
	public static void writeCompound(NbtCompound nbt, DataOutput output) throws IOException { throw new UnsupportedOperationException(); }
	public static void scan(DataInput input, NbtScanner scanner, NbtSizeTracker tracker) throws IOException { throw new UnsupportedOperationException(); }
	public static NbtElement read(DataInput input, NbtSizeTracker tracker) throws IOException { throw new UnsupportedOperationException(); }
	public static void writeForPacket(NbtElement nbt, DataOutput output) throws IOException { throw new UnsupportedOperationException(); }
	public static void writeUnsafe(NbtElement nbt, DataOutput output) throws IOException { throw new UnsupportedOperationException(); }
	public static void write(NbtElement nbt, DataOutput output) throws IOException { throw new UnsupportedOperationException(); }
	public static NbtElement readElement(DataInput input, NbtSizeTracker tracker) throws IOException { throw new UnsupportedOperationException(); }
	private static NbtElement readElement(DataInput input, NbtSizeTracker tracker, byte typeId) { throw new UnsupportedOperationException(); }
	public static class InvalidUtfSkippingDataOutput extends DelegatingDataOutput {
		public InvalidUtfSkippingDataOutput(DataOutput dataOutput) { throw new UnsupportedOperationException(); }
		public void writeUTF(String string) throws IOException { throw new UnsupportedOperationException(); }
		public InvalidUtfSkippingDataOutput() {}
	}
}
