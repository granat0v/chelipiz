package net.minecraft.client.resource.metadata;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.SpriteDimensions;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;
import java.util.Optional;

public record AnimationResourceMetadata(Optional<List<AnimationFrameResourceMetadata>> frames, Optional<Integer> width, Optional<Integer> height, int defaultFrameTime, boolean interpolate) {
	public static Codec<AnimationResourceMetadata> CODEC;
	public static ResourceMetadataSerializer<AnimationResourceMetadata> SERIALIZER;
	public SpriteDimensions getSize(int defaultWidth, int defaultHeight) { throw new UnsupportedOperationException(); }
}
