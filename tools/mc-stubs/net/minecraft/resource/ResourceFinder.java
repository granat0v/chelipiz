package net.minecraft.resource;

import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.Map;

public class ResourceFinder {
	private String directoryName;
	private String fileExtension;
	public ResourceFinder(String directoryName, String fileExtension) { throw new UnsupportedOperationException(); }
	public static ResourceFinder json(String directoryName) { throw new UnsupportedOperationException(); }
	public static ResourceFinder json(RegistryKey<? extends Registry<?>> registryRef) { throw new UnsupportedOperationException(); }
	public Identifier toResourcePath(Identifier id) { throw new UnsupportedOperationException(); }
	public Identifier toResourceId(Identifier path) { throw new UnsupportedOperationException(); }
	public Map<Identifier, Resource> findResources(ResourceManager resourceManager) { throw new UnsupportedOperationException(); }
	public Map<Identifier, List<Resource>> findAllResources(ResourceManager resourceManager) { throw new UnsupportedOperationException(); }
	public ResourceFinder() {}
}
