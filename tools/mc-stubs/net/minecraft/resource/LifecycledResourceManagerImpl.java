package net.minecraft.resource;

import com.mojang.logging.LogUtils;
import net.minecraft.resource.metadata.ResourceFilter;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class LifecycledResourceManagerImpl implements LifecycledResourceManager {
	private static Logger LOGGER;
	private Map<String, NamespaceResourceManager> subManagers;
	private List<ResourcePack> packs;
	public LifecycledResourceManagerImpl(ResourceType type, List<ResourcePack> packs) { throw new UnsupportedOperationException(); }
	private ResourceFilter parseResourceFilter(ResourcePack pack) { throw new UnsupportedOperationException(); }
	public Set<String> getAllNamespaces() { throw new UnsupportedOperationException(); }
	public Optional<Resource> getResource(Identifier identifier) { throw new UnsupportedOperationException(); }
	public List<Resource> getAllResources(Identifier id) { throw new UnsupportedOperationException(); }
	public Map<Identifier, Resource> findResources(String startingPath, Predicate<Identifier> allowedPathPredicate) { throw new UnsupportedOperationException(); }
	public Map<Identifier, List<Resource>> findAllResources(String startingPath, Predicate<Identifier> allowedPathPredicate) { throw new UnsupportedOperationException(); }
	private static void validateStartingPath(String startingPath) { throw new UnsupportedOperationException(); }
	public Stream<ResourcePack> streamResourcePacks() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public LifecycledResourceManagerImpl() {}
}
