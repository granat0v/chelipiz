package net.minecraft.world.storage;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.logging.LogUtils;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.profiling.jfr.FlightProfiler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;

public class RegionFile implements AutoCloseable {
	private static Logger LOGGER;
	private static int SECTOR_SIZE;
	private static int HEADER_SECTORS;
	private static int HEADER_BYTE_SIZE;
	private static int CHUNK_HEADER_BYTE_SIZE;
	private static int EXTERNAL_CHUNK_FLAG;
	private static int EXTERNAL_FLAG_MASK;
	private static String EXTERNAL_CHUNK_EXTENSION;
	private static ByteBuffer ZERO;
	protected static int SECTOR_DATA_LIMIT;
	private static int HEADER_SIZE;
	public StorageKey storageKey;
	private Path path;
	private FileChannel channel;
	private Path directory;
	public ChunkCompressionFormat compressionFormat;
	private ByteBuffer header;
	private IntBuffer sectorData;
	private IntBuffer saveTimes;
	protected SectorMap sectors;
	public RegionFile(StorageKey storageKey, Path directory, Path path, boolean dsync) throws IOException { throw new UnsupportedOperationException(); }
	public RegionFile(StorageKey storageKey, Path path, Path directory, ChunkCompressionFormat compressionFormat, boolean dsync) throws IOException { throw new UnsupportedOperationException(); }
	public Path getPath() { throw new UnsupportedOperationException(); }
	private Path getExternalChunkPath(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public synchronized DataInputStream getChunkInputStream(ChunkPos pos) throws IOException { throw new UnsupportedOperationException(); }
	private static int getEpochTimeSeconds() { throw new UnsupportedOperationException(); }
	private static boolean hasChunkStreamVersionId(byte flags) { throw new UnsupportedOperationException(); }
	private static byte getChunkStreamVersionId(byte flags) { throw new UnsupportedOperationException(); }
	private DataInputStream decompress(ChunkPos pos, byte flags, InputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	private DataInputStream getInputStream(ChunkPos pos, byte flags) throws IOException { throw new UnsupportedOperationException(); }
	private static ByteArrayInputStream getInputStream(ByteBuffer buffer, int length) { throw new UnsupportedOperationException(); }
	private int packSectorData(int offset, int size) { throw new UnsupportedOperationException(); }
	private static int getSize(int packed) { throw new UnsupportedOperationException(); }
	private static int getOffset(int packed) { throw new UnsupportedOperationException(); }
	private static int getSectorCount(int byteCount) { throw new UnsupportedOperationException(); }
	public boolean isChunkValid(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public DataOutputStream getChunkOutputStream(ChunkPos pos) throws IOException { throw new UnsupportedOperationException(); }
	public void sync() throws IOException { throw new UnsupportedOperationException(); }
	public void delete(ChunkPos pos) throws IOException { throw new UnsupportedOperationException(); }
	protected synchronized void writeChunk(ChunkPos pos, ByteBuffer buf) throws IOException { throw new UnsupportedOperationException(); }
	private ByteBuffer getHeaderBuf() { throw new UnsupportedOperationException(); }
	private OutputAction writeSafely(Path path, ByteBuffer buf) throws IOException { throw new UnsupportedOperationException(); }
	private void writeHeader() throws IOException { throw new UnsupportedOperationException(); }
	private int getSectorData(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public boolean hasChunk(ChunkPos pos) { throw new UnsupportedOperationException(); }
	private static int getIndex(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	private void fillLastSector() throws IOException { throw new UnsupportedOperationException(); }
	class ChunkBuffer extends ByteArrayOutputStream {
		private ChunkPos pos;
		public ChunkBuffer(ChunkPos pos) { throw new UnsupportedOperationException(); }
		public void close() throws IOException { throw new UnsupportedOperationException(); }
		public ChunkBuffer() {}
	}
	interface OutputAction {
		void run() throws IOException;
	}
	public RegionFile() {}
}
