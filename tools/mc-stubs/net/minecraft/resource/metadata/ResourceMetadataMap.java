package net.minecraft.resource.metadata;

import java.util.Map;

public class ResourceMetadataMap {
	private static ResourceMetadataMap EMPTY;
	private Map<ResourceMetadataSerializer<?>, ?> values;
	public ResourceMetadataMap(Map<ResourceMetadataSerializer<?>, ?> values) { throw new UnsupportedOperationException(); }
	public <T>T get(ResourceMetadataSerializer<T> serializer) { throw new UnsupportedOperationException(); }
	public static ResourceMetadataMap of() { throw new UnsupportedOperationException(); }
	public static <T>ResourceMetadataMap of(ResourceMetadataSerializer<T> serializer, T value) { throw new UnsupportedOperationException(); }
	public static <T1, T2>ResourceMetadataMap of(ResourceMetadataSerializer<T1> serializer1, T1 value1, ResourceMetadataSerializer<T2> serializer2, T2 value2) { throw new UnsupportedOperationException(); }
	public ResourceMetadataMap() {}
}
