package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface Handle<T> {
	public static final Handle<?> EMPTY = null;
	static <T>Handle<T> empty() { throw new UnsupportedOperationException(); }
	T get();
}
