package net.minecraft.client.world;

import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.ToIntFunction;

public class BiomeColorCache {
	private static int MAX_ENTRY_SIZE;
	private ThreadLocal<BiomeColorCache.Last> last;
	private Long2ObjectLinkedOpenHashMap<BiomeColorCache.Colors> colors;
	private ReentrantReadWriteLock lock;
	private ToIntFunction<BlockPos> colorFactory;
	public BiomeColorCache(ToIntFunction<BlockPos> colorFactory) { throw new UnsupportedOperationException(); }
	public int getBiomeColor(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void reset(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	private BiomeColorCache.Colors getColorArray(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	static class Colors {
		private Int2ObjectArrayMap<int[]> colors;
		private ReentrantReadWriteLock lock;
		private static int XZ_COLORS_SIZE;
		private boolean needsCacheRefresh;
		public int[] get(int y) { throw new UnsupportedOperationException(); }
		private int[] createDefault() { throw new UnsupportedOperationException(); }
		public boolean needsCacheRefresh() { throw new UnsupportedOperationException(); }
		public void setNeedsCacheRefresh() { throw new UnsupportedOperationException(); }
	}
	static class Last {
		public int x;
		public int z;
		public BiomeColorCache.Colors colors;
		public Last() { throw new UnsupportedOperationException(); }
	}
	public BiomeColorCache() {}
}
