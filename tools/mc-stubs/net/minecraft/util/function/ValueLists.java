package net.minecraft.util.function;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.util.math.MathHelper;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.IntFunction;
import java.util.function.ToIntFunction;

public class ValueLists {
	private static <T>IntFunction<T> createIndexToValueFunction(ToIntFunction<T> valueToIndexFunction, T[] values) { throw new UnsupportedOperationException(); }
	public static <T>IntFunction<T> createIndexToValueFunction(ToIntFunction<T> valueToIndexFunction, T[] values, T fallback) { throw new UnsupportedOperationException(); }
	private static <T>T[] validate(ToIntFunction<T> valueToIndexFunction, T[] values) { throw new UnsupportedOperationException(); }
	public static <T>IntFunction<T> createIndexToValueFunction(ToIntFunction<T> valueToIndexFunction, T[] values, OutOfBoundsHandling outOfBoundsHandling) { throw new UnsupportedOperationException(); }
	public enum OutOfBoundsHandling {
		ZERO, WRAP, CLAMP;
	}
}
