package net.minecraft.world.attribute;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record BlendArgument(float value, float alpha) {
	private static Codec<BlendArgument> INTERNAL_CODEC;
	public static Codec<BlendArgument> CODEC;
}
