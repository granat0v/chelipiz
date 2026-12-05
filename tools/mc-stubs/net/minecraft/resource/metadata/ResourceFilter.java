package net.minecraft.resource.metadata;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;

public class ResourceFilter {
	private static Codec<ResourceFilter> CODEC;
	public static ResourceMetadataSerializer<ResourceFilter> SERIALIZER;
	private List<BlockEntry> blocks;
	public ResourceFilter(List<BlockEntry> blocks) { throw new UnsupportedOperationException(); }
	public boolean isNamespaceBlocked(String namespace) { throw new UnsupportedOperationException(); }
	public boolean isPathBlocked(String path) { throw new UnsupportedOperationException(); }
	public ResourceFilter() {}
}
