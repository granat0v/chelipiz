package net.minecraft.world.gen.densityfunction;

import com.mojang.serialization.Codec;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.dynamic.CodecHolder;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.world.gen.chunk.Blender;
import org.jspecify.annotations.Nullable;

public interface DensityFunction {
	public static final Codec<DensityFunction> CODEC = null;
	public static final Codec<RegistryEntry<DensityFunction>> REGISTRY_ENTRY_CODEC = null;
	public static final Codec<DensityFunction> FUNCTION_CODEC = null;
	double sample(DensityFunction.NoisePos pos);
	void fill(double[] densities, DensityFunction.EachApplier applier);
	DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor);
	double minValue();
	double maxValue();
	CodecHolder<? extends DensityFunction> getCodecHolder();
	default DensityFunction clamp(double min, double max) { throw new UnsupportedOperationException(); }
	default DensityFunction abs() { throw new UnsupportedOperationException(); }
	default DensityFunction square() { throw new UnsupportedOperationException(); }
	default DensityFunction cube() { throw new UnsupportedOperationException(); }
	default DensityFunction halfNegative() { throw new UnsupportedOperationException(); }
	default DensityFunction quarterNegative() { throw new UnsupportedOperationException(); }
	default DensityFunction invert() { throw new UnsupportedOperationException(); }
	default DensityFunction squeeze() { throw new UnsupportedOperationException(); }
	public interface Base extends DensityFunction {
		default void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		default DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
	}
	public interface DensityFunctionVisitor {
		DensityFunction apply(DensityFunction densityFunction);
		default DensityFunction.Noise apply(DensityFunction.Noise noiseDensityFunction) { throw new UnsupportedOperationException(); }
	}
	public interface EachApplier {
		DensityFunction.NoisePos at(int index);
		void fill(double[] densities, DensityFunction densityFunction);
	}
	public record Noise(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseData, DoublePerlinNoiseSampler noise) {
		public static Codec<DensityFunction.Noise> CODEC;
		public double sample(double x, double y, double z) { throw new UnsupportedOperationException(); }
		public double getMaxValue() { throw new UnsupportedOperationException(); }
	}
	public interface NoisePos {
		int blockX();
		int blockY();
		int blockZ();
		default Blender getBlender() { throw new UnsupportedOperationException(); }
	}
	public record UnblendedNoisePos(int blockX, int blockY, int blockZ) implements DensityFunction.NoisePos {
	}
}
