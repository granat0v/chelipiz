package net.minecraft.util.math;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import it.unimi.dsi.fastutil.floats.FloatList;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.function.ToFloatFunction;
import org.apache.commons.lang3.mutable.MutableObject;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public interface Spline<C, I> extends ToFloatFunction<C> {
	String getDebugString();
	Spline<C, I> apply(Spline.Visitor<I> visitor);
	static <C, I extends ToFloatFunction<C>>Codec<Spline<C, I>> createCodec(Codec<I> locationFunctionCodec) { throw new UnsupportedOperationException(); }
	static <C, I extends ToFloatFunction<C>>Spline<C, I> fixedFloatFunction(float value) { throw new UnsupportedOperationException(); }
	static <C, I extends ToFloatFunction<C>>Spline.Builder<C, I> builder(I locationFunction) { throw new UnsupportedOperationException(); }
	static <C, I extends ToFloatFunction<C>>Spline.Builder<C, I> builder(I locationFunction, ToFloatFunction<Float> amplifier) { throw new UnsupportedOperationException(); }
	final class Builder<C, I> {
		private I locationFunction;
		private ToFloatFunction<Float> amplifier;
		private FloatList locations;
		private List<Spline<C, I>> values;
		private FloatList derivatives;
		public Builder(I locationFunction) { throw new UnsupportedOperationException(); }
		public Builder(I locationFunction, ToFloatFunction<Float> amplifier) { throw new UnsupportedOperationException(); }
		public Spline.Builder<C, I> add(float location, float value) { throw new UnsupportedOperationException(); }
		public Spline.Builder<C, I> add(float location, float value, float derivative) { throw new UnsupportedOperationException(); }
		public Spline.Builder<C, I> add(float location, Spline<C, I> value) { throw new UnsupportedOperationException(); }
		private Spline.Builder<C, I> addPoint(float location, Spline<C, I> value, float derivative) { throw new UnsupportedOperationException(); }
		public Spline<C, I> build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	record FixedFloatFunction<C, I>(float value) implements Spline<C, I> {
		public float apply(C x) { throw new UnsupportedOperationException(); }
		public String getDebugString() { throw new UnsupportedOperationException(); }
		public float min() { throw new UnsupportedOperationException(); }
		public float max() { throw new UnsupportedOperationException(); }
		public Spline<C, I> apply(Spline.Visitor<I> visitor) { throw new UnsupportedOperationException(); }
	}
	record Implementation<C, I>(I locationFunction, float locations, List<Spline<C, I>> values, float derivatives, float min, float max) implements Spline<C, I> {
		static <C, I extends ToFloatFunction<C>>Spline.Implementation<C, I> build(I locationFunction, float[] locations, List<Spline<C, I>> values, float[] derivatives) { throw new UnsupportedOperationException(); }
		private static float sampleOutsideRange(float point, float[] locations, float value, float[] derivatives, int index) { throw new UnsupportedOperationException(); }
		private static <C, I extends ToFloatFunction<C>>void assertParametersValid(float[] locations, List<Spline<C, I>> values, float[] derivatives) { throw new UnsupportedOperationException(); }
		public float apply(C x) { throw new UnsupportedOperationException(); }
		private static int findRangeForLocation(float[] locations, float x) { throw new UnsupportedOperationException(); }
		public String getDebugString() { throw new UnsupportedOperationException(); }
		private String format(float[] floats) { throw new UnsupportedOperationException(); }
		public Spline<C, I> apply(Spline.Visitor<I> visitor) { throw new UnsupportedOperationException(); }
	}
	interface Visitor<I> {
		I visit(I value);
	}
}
