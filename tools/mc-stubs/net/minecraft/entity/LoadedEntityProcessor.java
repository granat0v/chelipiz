package net.minecraft.entity;

import org.jspecify.annotations.Nullable;

public interface LoadedEntityProcessor {
	public static final LoadedEntityProcessor NOOP = null;
	Entity process(Entity entity);
}
