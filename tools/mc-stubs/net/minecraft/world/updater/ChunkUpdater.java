package net.minecraft.world.updater;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.ChunkPos;
import java.util.function.Supplier;

public interface ChunkUpdater {
	public static final Supplier<ChunkUpdater> PASSTHROUGH_FACTORY = null;
	NbtCompound applyFix(NbtCompound chunkNbt);
	default void markChunkDone(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	default int targetDataVersion() { throw new UnsupportedOperationException(); }
}
