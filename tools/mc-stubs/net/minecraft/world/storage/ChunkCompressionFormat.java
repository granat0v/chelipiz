package net.minecraft.world.storage;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.jpountz.lz4.LZ4BlockInputStream;
import net.jpountz.lz4.LZ4BlockOutputStream;
import net.minecraft.util.FixedBufferInputStream;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.InflaterInputStream;

public class ChunkCompressionFormat {
	private static Logger LOGGER;
	private static Int2ObjectMap<ChunkCompressionFormat> FORMATS;
	private static Object2ObjectMap<String, ChunkCompressionFormat> FORMAT_BY_NAME;
	public static ChunkCompressionFormat GZIP;
	public static ChunkCompressionFormat DEFLATE;
	public static ChunkCompressionFormat UNCOMPRESSED;
	public static ChunkCompressionFormat LZ4;
	public static ChunkCompressionFormat CUSTOM;
	public static ChunkCompressionFormat DEFAULT_FORMAT;
	private static ChunkCompressionFormat currentFormat;
	private int id;
	private String name;
	private Wrapper<InputStream> inputStreamWrapper;
	private Wrapper<OutputStream> outputStreamWrapper;
	public ChunkCompressionFormat(int id, String name, Wrapper<InputStream> inputStreamWrapper, Wrapper<OutputStream> outputStreamWrapper) { throw new UnsupportedOperationException(); }
	private static ChunkCompressionFormat add(ChunkCompressionFormat format) { throw new UnsupportedOperationException(); }
	public static ChunkCompressionFormat get(int id) { throw new UnsupportedOperationException(); }
	public static void setCurrentFormat(String name) { throw new UnsupportedOperationException(); }
	public static ChunkCompressionFormat getCurrentFormat() { throw new UnsupportedOperationException(); }
	public static boolean exists(int id) { throw new UnsupportedOperationException(); }
	public int getId() { throw new UnsupportedOperationException(); }
	public OutputStream wrap(OutputStream outputStream) throws IOException { throw new UnsupportedOperationException(); }
	public InputStream wrap(InputStream inputStream) throws IOException { throw new UnsupportedOperationException(); }
	interface Wrapper<O> {
		O wrap(O object) throws IOException;
	}
	public ChunkCompressionFormat() {}
}
