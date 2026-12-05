package net.minecraft.resource;

import net.minecraft.registry.VersionedIdentifier;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;

public interface ResourcePack extends AutoCloseable {
	public static final String METADATA_PATH_SUFFIX = null;
	public static final String PACK_METADATA_NAME = null;
	InputSupplier<InputStream> openRoot(String... segments);
	InputSupplier<InputStream> open(ResourceType type, Identifier id);
	void findResources(ResourceType type, String namespace, String prefix, ResourcePack.ResultConsumer consumer);
	Set<String> getNamespaces(ResourceType type);
	<T>T parseMetadata(ResourceMetadataSerializer<T> metadataSerializer) throws IOException;
	ResourcePackInfo getInfo();
	default String getId() { throw new UnsupportedOperationException(); }
	default Optional<VersionedIdentifier> getKnownPackInfo() { throw new UnsupportedOperationException(); }
	void close();
	interface ResultConsumer extends BiConsumer<Identifier, InputSupplier<InputStream>> {
	}
}
