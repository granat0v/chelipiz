package net.minecraft.client.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.registry.CombinedDynamicRegistries;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registries;
import java.util.List;

public enum ClientDynamicRegistryType {
	STATIC, REMOTE;
	private static List<ClientDynamicRegistryType> VALUES;
	private static DynamicRegistryManager.Immutable STATIC_REGISTRY_MANAGER;
	public static CombinedDynamicRegistries<ClientDynamicRegistryType> createCombinedDynamicRegistries() { throw new UnsupportedOperationException(); }
}
