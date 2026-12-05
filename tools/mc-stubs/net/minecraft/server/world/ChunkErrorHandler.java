package net.minecraft.server.world;

import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.storage.StorageKey;

public interface ChunkErrorHandler {
	void onChunkLoadFailure(Throwable exception, StorageKey key, ChunkPos chunkPos);
	void onChunkSaveFailure(Throwable exception, StorageKey key, ChunkPos chunkPos);
	static CrashException createMisplacementException(ChunkPos actualPos, ChunkPos expectedPos) { throw new UnsupportedOperationException(); }
	default void onChunkMisplacement(ChunkPos actualPos, ChunkPos expectedPos, StorageKey key) { throw new UnsupportedOperationException(); }
}
