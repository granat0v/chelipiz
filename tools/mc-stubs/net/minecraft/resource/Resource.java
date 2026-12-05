package net.minecraft.resource;

import net.minecraft.registry.VersionedIdentifier;
import net.minecraft.resource.metadata.ResourceMetadata;
import org.jspecify.annotations.Nullable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

public class Resource {
	private ResourcePack pack;
	private InputSupplier<InputStream> inputSupplier;
	private InputSupplier<ResourceMetadata> metadataSupplier;
	private ResourceMetadata metadata;
	public Resource(ResourcePack pack, InputSupplier<InputStream> inputSupplier, InputSupplier<ResourceMetadata> metadataSupplier) { throw new UnsupportedOperationException(); }
	public Resource(ResourcePack pack, InputSupplier<InputStream> inputSupplier) { throw new UnsupportedOperationException(); }
	public ResourcePack getPack() { throw new UnsupportedOperationException(); }
	public String getPackId() { throw new UnsupportedOperationException(); }
	public Optional<VersionedIdentifier> getKnownPackInfo() { throw new UnsupportedOperationException(); }
	public InputStream getInputStream() throws IOException { throw new UnsupportedOperationException(); }
	public BufferedReader getReader() throws IOException { throw new UnsupportedOperationException(); }
	public ResourceMetadata getMetadata() throws IOException { throw new UnsupportedOperationException(); }
	public Resource() {}
}
