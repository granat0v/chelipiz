package net.minecraft.resource.metadata;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;

public record PackFeatureSetMetadata(FeatureSet flags) {
	private static Codec<PackFeatureSetMetadata> CODEC;
	public static ResourceMetadataSerializer<PackFeatureSetMetadata> SERIALIZER;
}
