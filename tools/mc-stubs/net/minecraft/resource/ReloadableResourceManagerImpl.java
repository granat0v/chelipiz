package net.minecraft.resource;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import org.slf4j.Logger;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReloadableResourceManagerImpl implements ResourceManager, AutoCloseable {
	private static Logger LOGGER;
	private LifecycledResourceManager activeManager;
	private List<ResourceReloader> reloaders;
	private ResourceType type;
	public ReloadableResourceManagerImpl(ResourceType type) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void registerReloader(ResourceReloader reloader) { throw new UnsupportedOperationException(); }
	public ResourceReload reload(Executor prepareExecutor, Executor applyExecutor, CompletableFuture<Unit> initialStage, List<ResourcePack> packs) { throw new UnsupportedOperationException(); }
	public Optional<Resource> getResource(Identifier identifier) { throw new UnsupportedOperationException(); }
	public Set<String> getAllNamespaces() { throw new UnsupportedOperationException(); }
	public List<Resource> getAllResources(Identifier id) { throw new UnsupportedOperationException(); }
	public Map<Identifier, Resource> findResources(String startingPath, Predicate<Identifier> allowedPathPredicate) { throw new UnsupportedOperationException(); }
	public Map<Identifier, List<Resource>> findAllResources(String startingPath, Predicate<Identifier> allowedPathPredicate) { throw new UnsupportedOperationException(); }
	public Stream<ResourcePack> streamResourcePacks() { throw new UnsupportedOperationException(); }
	public ReloadableResourceManagerImpl() {}
}
