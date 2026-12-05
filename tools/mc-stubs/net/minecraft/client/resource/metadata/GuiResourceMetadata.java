package net.minecraft.client.resource.metadata;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Scaling;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;

public record GuiResourceMetadata(Scaling scaling) {
	public static GuiResourceMetadata DEFAULT;
	public static Codec<GuiResourceMetadata> CODEC;
	public static ResourceMetadataSerializer<GuiResourceMetadata> SERIALIZER;
}
