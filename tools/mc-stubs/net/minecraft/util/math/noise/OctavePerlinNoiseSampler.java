package net.minecraft.util.math.noise;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.ints.IntBidirectionalIterator;
import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import it.unimi.dsi.fastutil.ints.IntSortedSet;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.RandomSplitter;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.IntStream;

public class OctavePerlinNoiseSampler {
	private static int MAX_OCTAVE_COUNT;
	private PerlinNoiseSampler[] octaveSamplers;
	private int firstOctave;
	private DoubleList amplitudes;
	private double persistence;
	private double lacunarity;
	private double maxValue;
	public static OctavePerlinNoiseSampler createLegacy(Random random, IntStream octaves) { throw new UnsupportedOperationException(); }
	public static OctavePerlinNoiseSampler createLegacy(Random random, int offset, DoubleList amplitudes) { throw new UnsupportedOperationException(); }
	public static OctavePerlinNoiseSampler create(Random random, IntStream octaves) { throw new UnsupportedOperationException(); }
	public static OctavePerlinNoiseSampler create(Random random, List<Integer> octaves) { throw new UnsupportedOperationException(); }
	public static OctavePerlinNoiseSampler create(Random random, int offset, double firstAmplitude, double... amplitudes) { throw new UnsupportedOperationException(); }
	public static OctavePerlinNoiseSampler create(Random random, int offset, DoubleList amplitudes) { throw new UnsupportedOperationException(); }
	private static Pair<Integer, DoubleList> calculateAmplitudes(IntSortedSet octaves) { throw new UnsupportedOperationException(); }
	public OctavePerlinNoiseSampler(Random random, Pair<Integer, DoubleList> firstOctaveAndAmplitudes, boolean xoroshiro) { throw new UnsupportedOperationException(); }
	protected double getMaxValue() { throw new UnsupportedOperationException(); }
	private static void skipCalls(Random random) { throw new UnsupportedOperationException(); }
	public double sample(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public double sample(double x, double y, double z, double yScale, double yMax, boolean useOrigin) { throw new UnsupportedOperationException(); }
	public double getMaxValueForScale(double scale) { throw new UnsupportedOperationException(); }
	private double getTotalAmplitude(double scale) { throw new UnsupportedOperationException(); }
	public PerlinNoiseSampler getOctave(int octave) { throw new UnsupportedOperationException(); }
	public static double maintainPrecision(double value) { throw new UnsupportedOperationException(); }
	protected int getFirstOctave() { throw new UnsupportedOperationException(); }
	protected DoubleList getAmplitudes() { throw new UnsupportedOperationException(); }
	public void addDebugInfo(StringBuilder info) { throw new UnsupportedOperationException(); }
	public OctavePerlinNoiseSampler() {}
}
