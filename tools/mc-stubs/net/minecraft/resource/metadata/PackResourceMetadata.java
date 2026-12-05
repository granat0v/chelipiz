package net.minecraft.resource.metadata;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resource.PackVersion;
import net.minecraft.resource.ResourceType;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.dynamic.Range;

public record PackResourceMetadata(Text description, Range<PackVersion> supportedFormats) {
	private static Codec<PackResourceMetadata> DESCRIPTION_CODEC;
	public static ResourceMetadataSerializer<PackResourceMetadata> CLIENT_RESOURCES_SERIALIZER;
	public static ResourceMetadataSerializer<PackResourceMetadata> SERVER_DATA_SERIALIZER;
	public static ResourceMetadataSerializer<PackResourceMetadata> DESCRIPTION_SERIALIZER;
	private static Codec<PackResourceMetadata> createCodec(ResourceType type) { throw new UnsupportedOperationException(); }
	public static ResourceMetadataSerializer<PackResourceMetadata> getSerializerFor(ResourceType type) { throw new UnsupportedOperationException(); }
}
