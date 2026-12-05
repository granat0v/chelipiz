package net.minecraft.client.resource.metadata;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.MipmapStrategy;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;

public record TextureResourceMetadata(boolean blur, boolean clamp, MipmapStrategy mipmapStrategy, float alphaCutoffBias) {
	public static boolean DEFAULT_BLUR;
	public static boolean DEFAULT_CLAMP;
	public static float DEFAULT_ALPHA_CUTOFF_BIAS;
	public static Codec<TextureResourceMetadata> CODEC;
	public static ResourceMetadataSerializer<TextureResourceMetadata> SERIALIZER;
}
