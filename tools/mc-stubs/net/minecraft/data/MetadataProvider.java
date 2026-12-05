package net.minecraft.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.MinecraftVersion;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.metadata.PackFeatureSetMetadata;
import net.minecraft.resource.metadata.PackResourceMetadata;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.text.Text;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class MetadataProvider implements DataProvider {
	private DataOutput output;
	private Map<String, Supplier<JsonElement>> metadata;
	public MetadataProvider(DataOutput output) { throw new UnsupportedOperationException(); }
	public <T>MetadataProvider add(ResourceMetadataSerializer<T> serializer, T value) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public static MetadataProvider create(DataOutput output, Text description) { throw new UnsupportedOperationException(); }
	public static MetadataProvider create(DataOutput output, Text description, FeatureSet requiredFeatures) { throw new UnsupportedOperationException(); }
	public MetadataProvider() {}
}
