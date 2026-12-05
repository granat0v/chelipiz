package net.minecraft.util.math.noise;

import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import it.unimi.dsi.fastutil.ints.IntSortedSet;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class OctaveSimplexNoiseSampler {
	private SimplexNoiseSampler[] octaveSamplers;
	private double persistence;
	private double lacunarity;
	public OctaveSimplexNoiseSampler(Random random, List<Integer> octaves) { throw new UnsupportedOperationException(); }
	public OctaveSimplexNoiseSampler(Random random, IntSortedSet octaves) { throw new UnsupportedOperationException(); }
	public double sample(double x, double y, boolean useOrigin) { throw new UnsupportedOperationException(); }
	public OctaveSimplexNoiseSampler() {}
}
