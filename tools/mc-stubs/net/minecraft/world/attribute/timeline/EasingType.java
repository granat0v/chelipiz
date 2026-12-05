package net.minecraft.world.attribute.timeline;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.Easing;
import java.util.List;

public interface EasingType {
	public static final Codecs.IdMapper<String, EasingType> EASING_TYPES_BY_NAME = null;
	public static final Codec<EasingType> CODEC = null;
	public static final EasingType CONSTANT = null;
	public static final EasingType LINEAR = null;
	public static final EasingType IN_BACK = null;
	public static final EasingType IN_BOUNCE = null;
	public static final EasingType IN_CIRC = null;
	public static final EasingType IN_CUBIC = null;
	public static final EasingType IN_ELASTIC = null;
	public static final EasingType IN_EXPO = null;
	public static final EasingType IN_QUAD = null;
	public static final EasingType IN_QUART = null;
	public static final EasingType IN_QUINT = null;
	public static final EasingType IN_SINE = null;
	public static final EasingType IN_OUT_BACK = null;
	public static final EasingType IN_OUT_BOUNCE = null;
	public static final EasingType IN_OUT_CIRC = null;
	public static final EasingType IN_OUT_CUBIC = null;
	public static final EasingType IN_OUT_ELASTIC = null;
	public static final EasingType IN_OUT_EXPO = null;
	public static final EasingType IN_OUT_QUAD = null;
	public static final EasingType IN_OUT_QUART = null;
	public static final EasingType IN_OUT_QUINT = null;
	public static final EasingType IN_OUT_SINE = null;
	public static final EasingType OUT_BACK = null;
	public static final EasingType OUT_BOUNCE = null;
	public static final EasingType OUT_CIRC = null;
	public static final EasingType OUT_CUBIC = null;
	public static final EasingType OUT_ELASTIC = null;
	public static final EasingType OUT_EXPO = null;
	public static final EasingType OUT_QUAD = null;
	public static final EasingType OUT_QUART = null;
	public static final EasingType OUT_QUINT = null;
	public static final EasingType OUT_SINE = null;
	static EasingType register(String name, EasingType easingType) { throw new UnsupportedOperationException(); }
	static EasingType cubicBezier(float x1, float y1, float x2, float y2) { throw new UnsupportedOperationException(); }
	static EasingType cubicBezierSymmetric(float x1, float y1) { throw new UnsupportedOperationException(); }
	float apply(float x);
	final class CubicBezier implements EasingType {
		public static Codec<CubicBezier> CODEC;
		private static int MAX_NEWTON_ITERATIONS;
		private CubicBezierControlPoints controlPoints;
		private Parameters xParams;
		private Parameters yParams;
		public CubicBezier(CubicBezierControlPoints controlPoints) { throw new UnsupportedOperationException(); }
		private static Parameters computeParameters(float z1, float z2) { throw new UnsupportedOperationException(); }
		public float apply(float x) { throw new UnsupportedOperationException(); }
		public boolean equals(Object other) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		record Parameters(float a, float b, float c) {
			public float apply(float t) { throw new UnsupportedOperationException(); }
			public float derivative(float t) { throw new UnsupportedOperationException(); }
		}
		public CubicBezier() {}
	}
	record CubicBezierControlPoints(float x1, float y1, float x2, float y2) {
		public static Codec<CubicBezierControlPoints> CODEC;
		private DataResult<CubicBezierControlPoints> validate() { throw new UnsupportedOperationException(); }
	}
}
