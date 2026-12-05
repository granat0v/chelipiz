package net.minecraft.component;

import org.jspecify.annotations.Nullable;

public interface ComponentsAccess {
	<T>T get(ComponentType<? extends T> type);
	default <T>T getOrDefault(ComponentType<? extends T> type, T fallback) { throw new UnsupportedOperationException(); }
	default <T>Component<T> getTyped(ComponentType<T> type) { throw new UnsupportedOperationException(); }
}
