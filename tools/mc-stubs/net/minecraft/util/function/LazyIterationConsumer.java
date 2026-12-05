package net.minecraft.util.function;

import java.util.function.Consumer;

public interface LazyIterationConsumer<T> {
	NextIteration accept(T value);
	static <T>LazyIterationConsumer<T> forConsumer(Consumer<T> consumer) { throw new UnsupportedOperationException(); }
	enum NextIteration {
		CONTINUE, ABORT;
		public boolean shouldAbort() { throw new UnsupportedOperationException(); }
	}
}
