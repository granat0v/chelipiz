package net.minecraft.util.math;

public interface Interpolator<T> {
	static Interpolator<Float> ofFloat() { throw new UnsupportedOperationException(); }
	static Interpolator<Float> angle(float maxDeviation) { throw new UnsupportedOperationException(); }
	static <T>Interpolator<T> first() { throw new UnsupportedOperationException(); }
	static <T>Interpolator<T> threshold(float threshold) { throw new UnsupportedOperationException(); }
	static Interpolator<Integer> ofColor() { throw new UnsupportedOperationException(); }
	T apply(float t, T a, T b);
}
