package net.minecraft.registry;

import java.util.List;

public enum ServerDynamicRegistryType {
	STATIC, WORLDGEN, DIMENSIONS, RELOADABLE;
	private static List<ServerDynamicRegistryType> VALUES;
	private static DynamicRegistryManager.Immutable STATIC_REGISTRY_MANAGER;
	public static CombinedDynamicRegistries<ServerDynamicRegistryType> createCombinedDynamicRegistries() { throw new UnsupportedOperationException(); }
}
