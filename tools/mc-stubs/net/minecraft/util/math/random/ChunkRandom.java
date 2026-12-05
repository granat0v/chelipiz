package net.minecraft.util.math.random;

import java.util.function.LongFunction;

public class ChunkRandom extends CheckedRandom {
	private Random baseRandom;
	private int sampleCount;
	public ChunkRandom(Random baseRandom) { throw new UnsupportedOperationException(); }
	public int getSampleCount() { throw new UnsupportedOperationException(); }
	public Random split() { throw new UnsupportedOperationException(); }
	public RandomSplitter nextSplitter() { throw new UnsupportedOperationException(); }
	public int next(int bits) { throw new UnsupportedOperationException(); }
	public synchronized void setSeed(long seed) { throw new UnsupportedOperationException(); }
	public long setPopulationSeed(long worldSeed, int blockX, int blockZ) { throw new UnsupportedOperationException(); }
	public void setDecoratorSeed(long populationSeed, int index, int step) { throw new UnsupportedOperationException(); }
	public void setCarverSeed(long worldSeed, int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public void setRegionSeed(long worldSeed, int regionX, int regionZ, int salt) { throw new UnsupportedOperationException(); }
	public static Random getSlimeRandom(int chunkX, int chunkZ, long worldSeed, long scrambler) { throw new UnsupportedOperationException(); }
	public enum RandomProvider {
		LEGACY, XOROSHIRO;
		RandomProvider() {}
		private LongFunction<Random> provider;
		RandomProvider(LongFunction<Random> provider) { throw new UnsupportedOperationException(); }
		public Random create(long seed) { throw new UnsupportedOperationException(); }
	}
	public ChunkRandom() {}
}
