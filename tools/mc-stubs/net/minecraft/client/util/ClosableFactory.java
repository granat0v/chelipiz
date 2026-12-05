package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface ClosableFactory<T> {
	T create();
	default void prepare(T value) { throw new UnsupportedOperationException(); }
	void close(T value);
}
