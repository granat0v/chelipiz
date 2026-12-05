package net.minecraft.client.resource.metadata;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.resource.language.LanguageDefinition;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import java.util.Map;

public record LanguageResourceMetadata(Map<String, LanguageDefinition> definitions) {
	public static Codec<String> LANGUAGE_CODE_CODEC;
	public static Codec<LanguageResourceMetadata> CODEC;
	public static ResourceMetadataSerializer<LanguageResourceMetadata> SERIALIZER;
}
