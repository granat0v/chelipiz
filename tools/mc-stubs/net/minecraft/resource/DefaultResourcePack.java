package net.minecraft.resource;

import com.mojang.logging.LogUtils;
import net.minecraft.resource.metadata.ResourceMetadataMap;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.util.Identifier;
import net.minecraft.util.path.PathUtil;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;

public class DefaultResourcePack implements ResourcePack {
	private static Logger LOGGER;
	private ResourcePackInfo info;
	private ResourceMetadataMap metadata;
	private Set<String> namespaces;
	private List<Path> rootPaths;
	private Map<ResourceType, List<Path>> namespacePaths;
	public DefaultResourcePack(ResourcePackInfo info, ResourceMetadataMap metadata, Set<String> namespaces, List<Path> rootPaths, Map<ResourceType, List<Path>> namespacePaths) { throw new UnsupportedOperationException(); }
	public InputSupplier<InputStream> openRoot(String... segments) { throw new UnsupportedOperationException(); }
	public void forEachNamespacedPath(ResourceType type, Identifier path, Consumer<Path> consumer) { throw new UnsupportedOperationException(); }
	public void findResources(ResourceType type, String namespace, String prefix, ResourcePack.ResultConsumer consumer) { throw new UnsupportedOperationException(); }
	private static void collectIdentifiers(ResourcePack.ResultConsumer consumer, String namespace, Path root, List<String> prefixSegments) { throw new UnsupportedOperationException(); }
	public InputSupplier<InputStream> open(ResourceType type, Identifier id) { throw new UnsupportedOperationException(); }
	public Set<String> getNamespaces(ResourceType type) { throw new UnsupportedOperationException(); }
	public <T>T parseMetadata(ResourceMetadataSerializer<T> metadataSerializer) { throw new UnsupportedOperationException(); }
	public ResourcePackInfo getInfo() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public ResourceFactory getFactory() { throw new UnsupportedOperationException(); }
	public DefaultResourcePack() {}
}
