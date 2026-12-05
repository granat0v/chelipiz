package net.minecraft.world.attribute.timeline;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;

public record Keyframe<T>(int ticks, T value) {
	public static <T>Codec<Keyframe<T>> createCodec(Codec<T> valueCodec) { throw new UnsupportedOperationException(); }
}
