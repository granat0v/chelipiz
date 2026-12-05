package net.minecraft.client.resource.metadata;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;

public record AnimationFrameResourceMetadata(int index, Optional<Integer> time) {
	public static Codec<AnimationFrameResourceMetadata> BASE_CODEC;
	public static Codec<AnimationFrameResourceMetadata> CODEC;
	public int getTime(int defaultTime) { throw new UnsupportedOperationException(); }
}
