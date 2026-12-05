package net.minecraft.util.function;

import it.unimi.dsi.fastutil.floats.Float2FloatFunction;
import java.util.function.Function;

public interface ToFloatFunction<C> {
	public static final ToFloatFunction<Float> IDENTITY = null;
	float apply(C x);
	float min();
	float max();
	static ToFloatFunction<Float> fromFloat(Float2FloatFunction delegate) { throw new UnsupportedOperationException(); }
	default <C2>ToFloatFunction<C2> compose(Function<C2, C> before) { throw new UnsupportedOperationException(); }
}
