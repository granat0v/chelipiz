package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface ObjectAllocator {
	public static final ObjectAllocator TRIVIAL = null;
	<T>T acquire(ClosableFactory<T> factory);
	<T>void release(ClosableFactory<T> factory, T value);
}
