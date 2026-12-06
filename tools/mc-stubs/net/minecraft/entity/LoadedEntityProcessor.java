package net.minecraft.entity;
public interface LoadedEntityProcessor {
	public static final LoadedEntityProcessor NOOP = null;
	Entity process(Entity entity);
}
