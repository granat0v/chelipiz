package net.minecraft.util;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

public interface TimeSupplier {
	long get(TimeUnit timeUnit);
	interface Nanoseconds extends TimeSupplier, LongSupplier {
		default long get(TimeUnit timeUnit) { throw new UnsupportedOperationException(); }
	}
}
