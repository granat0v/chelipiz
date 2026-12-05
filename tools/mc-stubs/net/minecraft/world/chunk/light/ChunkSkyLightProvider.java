package net.minecraft.world.chunk.light;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkProvider;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public final class ChunkSkyLightProvider extends ChunkLightProvider<SkyLightStorage.Data, SkyLightStorage> {
	private static long SKY_LIGHT_PACKED_ALL_DIRS;
	private static long SKY_LIGHT_PACKED_NO_UP;
	private static long SKY_LIGHT_PACKED_PROPAGATION;
	private BlockPos.Mutable mutablePos;
	private ChunkSkyLight defaultSkyLight;
	public ChunkSkyLightProvider(ChunkProvider chunkProvider) { throw new UnsupportedOperationException(); }
	public ChunkSkyLightProvider(ChunkProvider chunkProvider, SkyLightStorage lightStorage) { throw new UnsupportedOperationException(); }
	private static boolean isMaxLightLevel(int lightLevel) { throw new UnsupportedOperationException(); }
	private int getSkyLightOrDefault(int x, int z, int defaultValue) { throw new UnsupportedOperationException(); }
	private ChunkSkyLight getSkyLight(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	protected void checkForLightUpdate(long blockPos) { throw new UnsupportedOperationException(); }
	private void checkColumnForSkyLight(int x, int z, int surfaceY) { throw new UnsupportedOperationException(); }
	private void propagateSkyLightDecrease(int x, int z, int surfaceY, int minBlockY) { throw new UnsupportedOperationException(); }
	private void propagateSkyLightIncrease(int x, int z, int surfaceY, int minBlockY) { throw new UnsupportedOperationException(); }
	protected void propagateLightIncrease(long blockPos, long packed, int lightLevel) { throw new UnsupportedOperationException(); }
	protected void propagateLightDecrease(long blockPos, long packed) { throw new UnsupportedOperationException(); }
	private int getNumberOfSectionsBelowPos(long blockPos) { throw new UnsupportedOperationException(); }
	private void propagateSkyLightToNeighbor(long blockPos, Direction direction, int lightLevel, boolean increase, int sectionsBelow) { throw new UnsupportedOperationException(); }
	private static boolean exitsChunkXZ(Direction direction, int localX, int localZ) { throw new UnsupportedOperationException(); }
	public void setColumnEnabled(ChunkPos pos, boolean retainData) { throw new UnsupportedOperationException(); }
	public void propagateLight(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public ChunkSkyLightProvider() {}
}
