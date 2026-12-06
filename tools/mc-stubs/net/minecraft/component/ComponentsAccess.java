package net.minecraft.component;
public interface ComponentsAccess {
	<T>T get(ComponentType<? extends T> type);
	default <T>T getOrDefault(ComponentType<? extends T> type, T fallback) { throw new UnsupportedOperationException(); }
	default <T>Component<T> getTyped(ComponentType<T> type) { throw new UnsupportedOperationException(); }
}
