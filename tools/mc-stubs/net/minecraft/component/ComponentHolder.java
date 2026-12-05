package net.minecraft.component;

import org.jspecify.annotations.Nullable;
import java.util.stream.Stream;

public interface ComponentHolder extends ComponentsAccess {
	ComponentMap getComponents();
	default <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	default <T>Stream<T> streamAll(Class<? extends T> valueClass) { throw new UnsupportedOperationException(); }
	default <T>T getOrDefault(ComponentType<? extends T> type, T fallback) { throw new UnsupportedOperationException(); }
	default boolean contains(ComponentType<?> type) { throw new UnsupportedOperationException(); }
}
