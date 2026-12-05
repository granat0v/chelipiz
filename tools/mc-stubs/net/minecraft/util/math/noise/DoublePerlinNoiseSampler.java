package net.minecraft.util.math.noise;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleListIterator;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class DoublePerlinNoiseSampler {
	private static double DOMAIN_SCALE;
	private static double AMPLITUDE_FACTOR;
	private double amplitude;
	private OctavePerlinNoiseSampler firstSampler;
	private OctavePerlinNoiseSampler secondSampler;
	private double maxValue;
	private NoiseParameters parameters;
	public static DoublePerlinNoiseSampler createLegacy(Random random, NoiseParameters parameters) { throw new UnsupportedOperationException(); }
	public static DoublePerlinNoiseSampler create(Random random, int offset, double... octaves) { throw new UnsupportedOperationException(); }
	public static DoublePerlinNoiseSampler create(Random random, NoiseParameters parameters) { throw new UnsupportedOperationException(); }
	public DoublePerlinNoiseSampler(Random random, NoiseParameters parameters, boolean modern) { throw new UnsupportedOperationException(); }
	public double getMaxValue() { throw new UnsupportedOperationException(); }
	private static double createAmplitude(int octaves) { throw new UnsupportedOperationException(); }
	public double sample(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public NoiseParameters copy() { throw new UnsupportedOperationException(); }
	public void addDebugInfo(StringBuilder info) { throw new UnsupportedOperationException(); }
	public record NoiseParameters(int firstOctave, DoubleList amplitudes) {
		public static Codec<NoiseParameters> CODEC;
		public static Codec<RegistryEntry<NoiseParameters>> REGISTRY_ENTRY_CODEC;
	}
	public DoublePerlinNoiseSampler() {}
}
