package net.minecraft.resource;

import net.minecraft.util.Identifier;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

public interface ResourceManager extends ResourceFactory {
	Set<String> getAllNamespaces();
	List<Resource> getAllResources(Identifier id);
	Map<Identifier, Resource> findResources(String startingPath, Predicate<Identifier> allowedPathPredicate);
	Map<Identifier, List<Resource>> findAllResources(String startingPath, Predicate<Identifier> allowedPathPredicate);
	Stream<ResourcePack> streamResourcePacks();
	enum Empty implements ResourceManager {
		INSTANCE;
		public Set<String> getAllNamespaces() { throw new UnsupportedOperationException(); }
		public Optional<Resource> getResource(Identifier identifier) { throw new UnsupportedOperationException(); }
		public List<Resource> getAllResources(Identifier id) { throw new UnsupportedOperationException(); }
		public Map<Identifier, Resource> findResources(String startingPath, Predicate<Identifier> allowedPathPredicate) { throw new UnsupportedOperationException(); }
		public Map<Identifier, List<Resource>> findAllResources(String startingPath, Predicate<Identifier> allowedPathPredicate) { throw new UnsupportedOperationException(); }
		public Stream<ResourcePack> streamResourcePacks() { throw new UnsupportedOperationException(); }
	}
}
