package net.minecraft.util;

import org.jspecify.annotations.Nullable;

public interface TypeFilter<B, T> {
	static <B, T extends B>TypeFilter<B, T> instanceOf(Class<T> cls) { throw new UnsupportedOperationException(); }
	static <B, T extends B>TypeFilter<B, T> equals(Class<T> cls) { throw new UnsupportedOperationException(); }
	T downcast(B obj);
	Class<? extends B> getBaseClass();
}
