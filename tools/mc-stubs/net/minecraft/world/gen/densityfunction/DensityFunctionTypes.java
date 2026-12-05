package net.minecraft.world.gen.densityfunction;

import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.doubles.Double2DoubleFunction;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.dynamic.CodecHolder;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.function.ToFloatFunction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.noise.InterpolatedNoiseSampler;
import net.minecraft.util.math.noise.SimplexNoiseSampler;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.dimension.DimensionType;
import org.slf4j.Logger;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;

public final class DensityFunctionTypes {
	private static Codec<DensityFunction> DYNAMIC_RANGE;
	protected static double MAX_CONSTANT_VALUE;
	static Codec<Double> CONSTANT_RANGE;
	public static Codec<DensityFunction> CODEC;
	public static MapCodec<? extends DensityFunction> registerAndGetDefault(Registry<MapCodec<? extends DensityFunction>> registry) { throw new UnsupportedOperationException(); }
	private static MapCodec<? extends DensityFunction> register(Registry<MapCodec<? extends DensityFunction>> registry, String id, CodecHolder<? extends DensityFunction> codecHolder) { throw new UnsupportedOperationException(); }
	static <A, O>CodecHolder<O> holderOf(Codec<A> codec, Function<A, O> creator, Function<O, A> argumentGetter) { throw new UnsupportedOperationException(); }
	static <O>CodecHolder<O> holderOf(Function<DensityFunction, O> creator, Function<O, DensityFunction> argumentGetter) { throw new UnsupportedOperationException(); }
	static <O>CodecHolder<O> holderOf(BiFunction<DensityFunction, DensityFunction, O> creator, Function<O, DensityFunction> argument1Getter, Function<O, DensityFunction> argument2Getter) { throw new UnsupportedOperationException(); }
	static <O>CodecHolder<O> holderOf(MapCodec<O> mapCodec) { throw new UnsupportedOperationException(); }
	public DensityFunctionTypes() { throw new UnsupportedOperationException(); }
	public static DensityFunction interpolated(DensityFunction inputFunction) { throw new UnsupportedOperationException(); }
	public static DensityFunction flatCache(DensityFunction inputFunction) { throw new UnsupportedOperationException(); }
	public static DensityFunction cache2d(DensityFunction inputFunction) { throw new UnsupportedOperationException(); }
	public static DensityFunction cacheOnce(DensityFunction inputFunction) { throw new UnsupportedOperationException(); }
	public static DensityFunction cacheAllInCell(DensityFunction inputFunction) { throw new UnsupportedOperationException(); }
	public static DensityFunction noiseInRange(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters, double scaleXz, double scaleY, double min, double max) { throw new UnsupportedOperationException(); }
	public static DensityFunction noiseInRange(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters, double scaleY, double min, double max) { throw new UnsupportedOperationException(); }
	public static DensityFunction noiseInRange(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters, double min, double max) { throw new UnsupportedOperationException(); }
	public static DensityFunction shiftedNoise(DensityFunction shiftX, DensityFunction shiftZ, double xzScale, RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters) { throw new UnsupportedOperationException(); }
	public static DensityFunction noise(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters) { throw new UnsupportedOperationException(); }
	public static DensityFunction noise(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters, double scaleXz, double scaleY) { throw new UnsupportedOperationException(); }
	public static DensityFunction noise(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters, double scaleY) { throw new UnsupportedOperationException(); }
	public static DensityFunction rangeChoice(DensityFunction input, double minInclusive, double maxExclusive, DensityFunction whenInRange, DensityFunction whenOutOfRange) { throw new UnsupportedOperationException(); }
	public static DensityFunction shiftA(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters) { throw new UnsupportedOperationException(); }
	public static DensityFunction shiftB(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters) { throw new UnsupportedOperationException(); }
	public static DensityFunction shift(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters) { throw new UnsupportedOperationException(); }
	public static DensityFunction blendDensity(DensityFunction input) { throw new UnsupportedOperationException(); }
	public static DensityFunction endIslands(long seed) { throw new UnsupportedOperationException(); }
	public static DensityFunction weirdScaledSampler(DensityFunction input, RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> parameters, DensityFunctionTypes.WeirdScaledSampler.RarityValueMapper mapper) { throw new UnsupportedOperationException(); }
	public static DensityFunction add(DensityFunction a, DensityFunction b) { throw new UnsupportedOperationException(); }
	public static DensityFunction mul(DensityFunction a, DensityFunction b) { throw new UnsupportedOperationException(); }
	public static DensityFunction min(DensityFunction a, DensityFunction b) { throw new UnsupportedOperationException(); }
	public static DensityFunction max(DensityFunction a, DensityFunction b) { throw new UnsupportedOperationException(); }
	public static DensityFunction spline(net.minecraft.util.math.Spline<DensityFunctionTypes.Spline.SplinePos, DensityFunctionTypes.Spline.DensityFunctionWrapper> spline) { throw new UnsupportedOperationException(); }
	public static DensityFunction zero() { throw new UnsupportedOperationException(); }
	public static DensityFunction constant(double density) { throw new UnsupportedOperationException(); }
	public static DensityFunction yClampedGradient(int fromY, int toY, double fromValue, double toValue) { throw new UnsupportedOperationException(); }
	public static DensityFunction unary(DensityFunction input, DensityFunctionTypes.UnaryOperation.Type type) { throw new UnsupportedOperationException(); }
	private static DensityFunction mapRange(DensityFunction function, double min, double max) { throw new UnsupportedOperationException(); }
	public static DensityFunction blendAlpha() { throw new UnsupportedOperationException(); }
	public static DensityFunction blendOffset() { throw new UnsupportedOperationException(); }
	public static DensityFunction lerp(DensityFunction delta, DensityFunction start, DensityFunction end) { throw new UnsupportedOperationException(); }
	public static DensityFunction lerp(DensityFunction delta, double start, DensityFunction end) { throw new UnsupportedOperationException(); }
	public static DensityFunction findTopSurface(DensityFunction density, DensityFunction upperBound, int lowerBound, int cellHeight) { throw new UnsupportedOperationException(); }
	public static enum Beardifier implements DensityFunctionTypes.Beardifying {
		INSTANCE;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
	}
	public interface Beardifying extends DensityFunction.Base {
		public static final CodecHolder<DensityFunction> CODEC_HOLDER = null;
		default CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	record BinaryOperation(DensityFunctionTypes.BinaryOperationLike.Type type, DensityFunction argument1, DensityFunction argument2, double minValue, double maxValue) implements DensityFunctionTypes.BinaryOperationLike {
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
	}
	interface BinaryOperationLike extends DensityFunction {
		public static final Logger LOGGER = null;
		static DensityFunctionTypes.BinaryOperationLike create(DensityFunctionTypes.BinaryOperationLike.Type type, DensityFunction argument1, DensityFunction argument2) { throw new UnsupportedOperationException(); }
		DensityFunctionTypes.BinaryOperationLike.Type type();
		DensityFunction argument1();
		DensityFunction argument2();
		default CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
		public static enum Type implements StringIdentifiable {
			ADD, MUL, MIN, MAX;
			Type() {}
			public CodecHolder<DensityFunctionTypes.BinaryOperationLike> codecHolder;
			private String name;
			Type(String name) { throw new UnsupportedOperationException(); }
			public String asString() { throw new UnsupportedOperationException(); }
		}
	}
	public static enum BlendAlpha implements DensityFunction.Base {
		INSTANCE;
		public static CodecHolder<DensityFunction> CODEC;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	record BlendDensity(DensityFunction input) implements DensityFunctionTypes.Positional {
		static CodecHolder<DensityFunctionTypes.BlendDensity> CODEC_HOLDER;
		public double apply(DensityFunction.NoisePos pos, double density) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	public static enum BlendOffset implements DensityFunction.Base {
		INSTANCE;
		public static CodecHolder<DensityFunction> CODEC;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	protected record Clamp(DensityFunction input, double minValue, double maxValue) implements DensityFunctionTypes.Unary {
		private static MapCodec<DensityFunctionTypes.Clamp> CLAMP_CODEC;
		public static CodecHolder<DensityFunctionTypes.Clamp> CODEC_HOLDER;
		public double apply(double density) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	record Constant(double value) implements DensityFunction.Base {
		static CodecHolder<DensityFunctionTypes.Constant> CODEC_HOLDER;
		static DensityFunctionTypes.Constant ZERO;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	public static final class EndIslands implements DensityFunction.Base {
		public static CodecHolder<DensityFunctionTypes.EndIslands> CODEC_HOLDER;
		private static float CAVES_THRESHOLD;
		private SimplexNoiseSampler sampler;
		public EndIslands(long seed) { throw new UnsupportedOperationException(); }
		private static float sample(SimplexNoiseSampler sampler, int x, int z) { throw new UnsupportedOperationException(); }
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
		public EndIslands() {}
	}
	record FindTopSurface(DensityFunction density, DensityFunction upperBound, int lowerBound, int cellHeight) implements DensityFunction {
		private static MapCodec<DensityFunctionTypes.FindTopSurface> FIND_TOP_SURFACE_CODEC;
		public static CodecHolder<DensityFunctionTypes.FindTopSurface> CODEC_HOLDER;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	record LinearOperation(DensityFunctionTypes.LinearOperation.SpecificType specificType, DensityFunction input, double minValue, double maxValue, double argument) implements DensityFunctionTypes.Unary, DensityFunctionTypes.BinaryOperationLike {
		public DensityFunctionTypes.BinaryOperationLike.Type type() { throw new UnsupportedOperationException(); }
		public DensityFunction argument1() { throw new UnsupportedOperationException(); }
		public DensityFunction argument2() { throw new UnsupportedOperationException(); }
		public double apply(double density) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		static enum SpecificType {
			MUL, ADD;
		}
	}
	protected record Noise(DensityFunction.Noise noise, double xzScale, double yScale) implements DensityFunction {
		public static MapCodec<DensityFunctionTypes.Noise> NOISE_CODEC;
		public static CodecHolder<DensityFunctionTypes.Noise> CODEC_HOLDER;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	interface Offset extends DensityFunction {
		DensityFunction.Noise offsetNoise();
		default double minValue() { throw new UnsupportedOperationException(); }
		default double maxValue() { throw new UnsupportedOperationException(); }
		default double sample(double x, double y, double z) { throw new UnsupportedOperationException(); }
		default void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
	}
	interface Positional extends DensityFunction {
		DensityFunction input();
		default double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		default void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		double apply(DensityFunction.NoisePos pos, double density);
	}
	record RangeChoice(DensityFunction input, double minInclusive, double maxExclusive, DensityFunction whenInRange, DensityFunction whenOutOfRange) implements DensityFunction {
		public static MapCodec<DensityFunctionTypes.RangeChoice> RANGE_CHOICE_CODEC;
		public static CodecHolder<DensityFunctionTypes.RangeChoice> CODEC_HOLDER;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	public record RegistryEntryHolder(RegistryEntry<DensityFunction> function) implements DensityFunction {
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	protected record Shift(DensityFunction.Noise offsetNoise) implements DensityFunctionTypes.Offset {
		static CodecHolder<DensityFunctionTypes.Shift> CODEC_HOLDER;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	protected record ShiftA(DensityFunction.Noise offsetNoise) implements DensityFunctionTypes.Offset {
		static CodecHolder<DensityFunctionTypes.ShiftA> CODEC_HOLDER;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	protected record ShiftB(DensityFunction.Noise offsetNoise) implements DensityFunctionTypes.Offset {
		static CodecHolder<DensityFunctionTypes.ShiftB> CODEC_HOLDER;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	protected record ShiftedNoise(DensityFunction shiftX, DensityFunction shiftY, DensityFunction shiftZ, double xzScale, double yScale, DensityFunction.Noise noise) implements DensityFunction {
		private static MapCodec<DensityFunctionTypes.ShiftedNoise> SHIFTED_NOISE_CODEC;
		public static CodecHolder<DensityFunctionTypes.ShiftedNoise> CODEC_HOLDER;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	public record Spline(net.minecraft.util.math.Spline<DensityFunctionTypes.Spline.SplinePos, DensityFunctionTypes.Spline.DensityFunctionWrapper> spline) implements DensityFunction {
		private static Codec<net.minecraft.util.math.Spline<DensityFunctionTypes.Spline.SplinePos, DensityFunctionTypes.Spline.DensityFunctionWrapper>> SPLINE_CODEC;
		private static MapCodec<DensityFunctionTypes.Spline> SPLINE_FUNCTION_CODEC;
		public static CodecHolder<DensityFunctionTypes.Spline> CODEC_HOLDER;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
		public record DensityFunctionWrapper(RegistryEntry<DensityFunction> function) implements ToFloatFunction<DensityFunctionTypes.Spline.SplinePos> {
			public static Codec<DensityFunctionTypes.Spline.DensityFunctionWrapper> CODEC;
			public String toString() { throw new UnsupportedOperationException(); }
			public float apply(DensityFunctionTypes.Spline.SplinePos splinePos) { throw new UnsupportedOperationException(); }
			public float min() { throw new UnsupportedOperationException(); }
			public float max() { throw new UnsupportedOperationException(); }
			public DensityFunctionTypes.Spline.DensityFunctionWrapper apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		}
		public record SplinePos(DensityFunction.NoisePos context) {
		}
	}
	interface Unary extends DensityFunction {
		DensityFunction input();
		default double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		default void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		double apply(double density);
	}
	protected record UnaryOperation(DensityFunctionTypes.UnaryOperation.Type type, DensityFunction input, double minValue, double maxValue) implements DensityFunctionTypes.Unary {
		public static DensityFunctionTypes.UnaryOperation create(DensityFunctionTypes.UnaryOperation.Type type, DensityFunction input) { throw new UnsupportedOperationException(); }
		private static double apply(DensityFunctionTypes.UnaryOperation.Type type, double density) { throw new UnsupportedOperationException(); }
		public double apply(double density) { throw new UnsupportedOperationException(); }
		public DensityFunctionTypes.UnaryOperation apply(DensityFunction.DensityFunctionVisitor densityFunctionVisitor) { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
		static enum Type implements StringIdentifiable {
			ABS, SQUARE, CUBE, HALF_NEGATIVE, QUARTER_NEGATIVE, INVERT, SQUEEZE;
			Type() {}
			private String name;
			public CodecHolder<DensityFunctionTypes.UnaryOperation> codecHolder;
			Type(String name) { throw new UnsupportedOperationException(); }
			public String asString() { throw new UnsupportedOperationException(); }
		}
	}
	protected record WeirdScaledSampler(DensityFunction input, DensityFunction.Noise noise, DensityFunctionTypes.WeirdScaledSampler.RarityValueMapper rarityValueMapper) implements DensityFunctionTypes.Positional {
		private static MapCodec<DensityFunctionTypes.WeirdScaledSampler> WEIRD_SCALED_SAMPLER_CODEC;
		public static CodecHolder<DensityFunctionTypes.WeirdScaledSampler> CODEC_HOLDER;
		public double apply(DensityFunction.NoisePos pos, double density) { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
		public static enum RarityValueMapper implements StringIdentifiable {
			TYPE1, TYPE2;
			RarityValueMapper() {}
			public static Codec<DensityFunctionTypes.WeirdScaledSampler.RarityValueMapper> CODEC;
			private String name;
			public Double2DoubleFunction scaleFunction;
			public double maxValueMultiplier;
			RarityValueMapper(String name, Double2DoubleFunction scaleFunction, double maxValueMultiplier) { throw new UnsupportedOperationException(); }
			public String asString() { throw new UnsupportedOperationException(); }
		}
	}
	public interface Wrapper extends DensityFunction {
		DensityFunctionTypes.Wrapping.Type type();
		DensityFunction wrapped();
		default CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
		default DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
	}
	public record Wrapping(DensityFunctionTypes.Wrapping.Type type, DensityFunction wrapped) implements DensityFunctionTypes.Wrapper {
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public static enum Type implements StringIdentifiable {
			INTERPOLATED, FLAT_CACHE, CACHE2D, CACHE_ONCE, CACHE_ALL_IN_CELL;
			Type() {}
			private String name;
			public CodecHolder<DensityFunctionTypes.Wrapper> codec;
			Type(String name) { throw new UnsupportedOperationException(); }
			public String asString() { throw new UnsupportedOperationException(); }
		}
	}
	record YClampedGradient(int fromY, int toY, double fromValue, double toValue) implements DensityFunction.Base {
		private static MapCodec<DensityFunctionTypes.YClampedGradient> Y_CLAMPED_GRADIENT_CODEC;
		public static CodecHolder<DensityFunctionTypes.YClampedGradient> CODEC_HOLDER;
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
}
