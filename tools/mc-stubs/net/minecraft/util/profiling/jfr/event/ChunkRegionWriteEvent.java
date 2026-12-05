package net.minecraft.util.profiling.jfr.event;

import jdk.jfr.EventType;
import jdk.jfr.Label;
import jdk.jfr.Name;
import net.minecraft.obfuscate.DontObfuscate;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.storage.ChunkCompressionFormat;
import net.minecraft.world.storage.StorageKey;

public class ChunkRegionWriteEvent extends ChunkRegionEvent {
	public static String EVENT_NAME;
	public static EventType TYPE;
	public ChunkRegionWriteEvent(StorageKey storageKey, ChunkPos chunkPos, ChunkCompressionFormat chunkCompressionFormat, int i) { throw new UnsupportedOperationException(); }
	public ChunkRegionWriteEvent() {}
}
