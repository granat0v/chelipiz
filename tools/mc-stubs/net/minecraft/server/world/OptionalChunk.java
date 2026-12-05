package net.minecraft.server.world;

import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public interface OptionalChunk<T> {
	static <T>OptionalChunk<T> of(T chunk) { throw new UnsupportedOperationException(); }
	static <T>OptionalChunk<T> of(String error) { throw new UnsupportedOperationException(); }
	static <T>OptionalChunk<T> of(Supplier<String> error) { throw new UnsupportedOperationException(); }
	boolean isPresent();
	T orElse(T other);
	static <R>R orElse(OptionalChunk<? extends R> optionalChunk, R other) { throw new UnsupportedOperationException(); }
	String getError();
	OptionalChunk<T> ifPresent(Consumer<T> callback);
	<R>OptionalChunk<R> map(Function<T, R> mapper);
	<E extends Throwable>T orElseThrow(Supplier<E> exceptionSupplier) throws E;
	public record ActualChunk<T>(T value) implements OptionalChunk<T> {
		public boolean isPresent() { throw new UnsupportedOperationException(); }
		public T orElse(T other) { throw new UnsupportedOperationException(); }
		public String getError() { throw new UnsupportedOperationException(); }
		public OptionalChunk<T> ifPresent(Consumer<T> callback) { throw new UnsupportedOperationException(); }
		public <R>OptionalChunk<R> map(Function<T, R> mapper) { throw new UnsupportedOperationException(); }
		public <E extends Throwable>T orElseThrow(Supplier<E> exceptionSupplier) throws E { throw new UnsupportedOperationException(); }
	}
	public record LoadFailure<T>(Supplier<String> error) implements OptionalChunk<T> {
		public boolean isPresent() { throw new UnsupportedOperationException(); }
		public T orElse(T other) { throw new UnsupportedOperationException(); }
		public String getError() { throw new UnsupportedOperationException(); }
		public OptionalChunk<T> ifPresent(Consumer<T> callback) { throw new UnsupportedOperationException(); }
		public <R>OptionalChunk<R> map(Function<T, R> mapper) { throw new UnsupportedOperationException(); }
		public <E extends Throwable>T orElseThrow(Supplier<E> exceptionSupplier) throws E { throw new UnsupportedOperationException(); }
	}
}
