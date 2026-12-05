package net.minecraft.world.biome.source;

import com.google.common.hash.Hashing;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.biome.Biome;

public class BiomeAccess {
	public static int CHUNK_CENTER_OFFSET;
	private static int BIOME_COORD_OFFSET;
	private static int BIOME_COORD_SCALE;
	private static int BIOME_COORD_MASK;
	private static double SEED_NORMALIZE_DIVISOR;
	private static double SEED_NORMALIZE_SCALE;
	private static double SEED_NORMALIZE_OFFSET;
	private BiomeAccess.Storage storage;
	private long seed;
	public BiomeAccess(BiomeAccess.Storage storage, long seed) { throw new UnsupportedOperationException(); }
	public static long hashSeed(long seed) { throw new UnsupportedOperationException(); }
	public BiomeAccess withSource(BiomeAccess.Storage storage) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiome(BlockPos pos) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiomeForNoiseGen(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiomeForNoiseGen(BlockPos pos) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	private static double computeWeightedDistance(long seed, int cornerX, int cornerY, int cornerZ, double offsetX, double offsetY, double offsetZ) { throw new UnsupportedOperationException(); }
	private static double normalizeFromSeed(long seed) { throw new UnsupportedOperationException(); }
	public interface Storage {
		RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ);
	}
	public BiomeAccess() {}
}
