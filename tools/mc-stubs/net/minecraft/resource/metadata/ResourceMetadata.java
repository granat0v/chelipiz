package net.minecraft.resource.metadata;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.JsonOps;
import net.minecraft.resource.InputSupplier;
import net.minecraft.util.JsonHelper;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public interface ResourceMetadata {
	public static final ResourceMetadata NONE = null;
	public static final InputSupplier<ResourceMetadata> NONE_SUPPLIER = null;
	static ResourceMetadata create(InputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	<T>Optional<T> decode(ResourceMetadataSerializer<T> serializer);
	default <T>Optional<ResourceMetadataSerializer.Value<T>> decodeAsValue(ResourceMetadataSerializer<T> serializer) { throw new UnsupportedOperationException(); }
	default List<ResourceMetadataSerializer.Value<?>> decode(Collection<ResourceMetadataSerializer<?>> serializers) { throw new UnsupportedOperationException(); }
}
