package net.minecraft.resource;

import com.google.common.collect.Lists;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class OverlayResourcePack implements ResourcePack {
	private ResourcePack base;
	private List<ResourcePack> overlaysAndBase;
	public OverlayResourcePack(ResourcePack base, List<ResourcePack> overlays) { throw new UnsupportedOperationException(); }
	public InputSupplier<InputStream> openRoot(String... segments) { throw new UnsupportedOperationException(); }
	public InputSupplier<InputStream> open(ResourceType type, Identifier id) { throw new UnsupportedOperationException(); }
	public void findResources(ResourceType type, String namespace, String prefix, ResourcePack.ResultConsumer consumer) { throw new UnsupportedOperationException(); }
	public Set<String> getNamespaces(ResourceType type) { throw new UnsupportedOperationException(); }
	public <T>T parseMetadata(ResourceMetadataSerializer<T> metadataSerializer) throws IOException { throw new UnsupportedOperationException(); }
	public ResourcePackInfo getInfo() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public OverlayResourcePack() {}
}
