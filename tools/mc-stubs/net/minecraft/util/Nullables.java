package net.minecraft.util;

import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

public class Nullables {
	public static <T, R>R map(T value, Function<T, R> mapper) { throw new UnsupportedOperationException(); }
	public static <T, R>R mapOrElse(T value, Function<T, R> mapper, R other) { throw new UnsupportedOperationException(); }
	public static <T, R>R mapOrElseGet(T value, Function<T, R> mapper, Supplier<R> getter) { throw new UnsupportedOperationException(); }
	public static <T>T getFirst(Collection<T> collection) { throw new UnsupportedOperationException(); }
	public static <T>T getFirstOrElse(Collection<T> collection, T defaultValue) { throw new UnsupportedOperationException(); }
	public static <T>T getFirstOrElseGet(Collection<T> collection, Supplier<T> getter) { throw new UnsupportedOperationException(); }
	public static <T>boolean isEmpty(T [] array) { throw new UnsupportedOperationException(); }
	public static boolean isEmpty(boolean [] array) { throw new UnsupportedOperationException(); }
	public static boolean isEmpty(byte [] array) { throw new UnsupportedOperationException(); }
	public static boolean isEmpty(char [] array) { throw new UnsupportedOperationException(); }
	public static boolean isEmpty(short [] array) { throw new UnsupportedOperationException(); }
	public static boolean isEmpty(int [] array) { throw new UnsupportedOperationException(); }
	public static boolean isEmpty(long [] array) { throw new UnsupportedOperationException(); }
	public static boolean isEmpty(float [] array) { throw new UnsupportedOperationException(); }
	public static boolean isEmpty(double [] array) { throw new UnsupportedOperationException(); }
	public static <T>T requireNonNullElse(T first, T second) { throw new UnsupportedOperationException(); }
}
