package net.minecraft.util.profiling.jfr.event;

import jdk.jfr.*;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.storage.ChunkCompressionFormat;
import net.minecraft.world.storage.StorageKey;

public abstract class ChunkRegionEvent extends Event {
	public int regionPosX;
	public int regionPosZ;
	public int localChunkPosX;
	public int localChunkPosZ;
	public int chunkPosX;
	public int chunkPosZ;
	public String worldId;
	public String dimension;
	public String type;
	public String compression;
	public int bytes;
	public ChunkRegionEvent(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes) { throw new UnsupportedOperationException(); }
	public static class Names {
		public static String REGION_POS_X;
		public static String REGION_POS_Z;
		public static String LOCAL_POS_X;
		public static String LOCAL_POS_Z;
		public static String CHUNK_POS_X;
		public static String CHUNK_POS_Z;
		public static String LEVEL;
		public static String DIMENSION;
		public static String TYPE;
		public static String COMPRESSION;
		public static String BYTES;
		public Names() { throw new UnsupportedOperationException(); }
	}
	public ChunkRegionEvent() {}
}
