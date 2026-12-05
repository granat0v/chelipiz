package net.minecraft.world.chunk.light;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkProvider;
import net.minecraft.world.chunk.ChunkToNibbleArrayMap;

public class SkyLightStorage extends LightStorage<SkyLightStorage.Data> {
	public SkyLightStorage(ChunkProvider chunkProvider) { throw new UnsupportedOperationException(); }
	protected int getLight(long blockPos) { throw new UnsupportedOperationException(); }
	protected int getLight(long blockPos, boolean cached) { throw new UnsupportedOperationException(); }
	protected void onLoadSection(long sectionPos) { throw new UnsupportedOperationException(); }
	protected void onUnloadSection(long sectionPos) { throw new UnsupportedOperationException(); }
	protected ChunkNibbleArray createSection(long sectionPos) { throw new UnsupportedOperationException(); }
	private static ChunkNibbleArray copy(ChunkNibbleArray source) { throw new UnsupportedOperationException(); }
	protected boolean isAboveMinHeight(int sectionY) { throw new UnsupportedOperationException(); }
	protected boolean isAtOrAboveTopmostSection(long sectionPos) { throw new UnsupportedOperationException(); }
	protected int getTopSectionForColumn(long columnPos) { throw new UnsupportedOperationException(); }
	protected int getMinSectionY() { throw new UnsupportedOperationException(); }
	protected static final class Data extends ChunkToNibbleArrayMap<SkyLightStorage.Data> {
		public int minSectionY;
		public Long2IntOpenHashMap columnToTopSection;
		public Data(Long2ObjectOpenHashMap<ChunkNibbleArray> arrays, Long2IntOpenHashMap columnToTopSection, int minSectionY) { throw new UnsupportedOperationException(); }
		public SkyLightStorage.Data copy() { throw new UnsupportedOperationException(); }
		public Data() {}
	}
	public SkyLightStorage() {}
}
