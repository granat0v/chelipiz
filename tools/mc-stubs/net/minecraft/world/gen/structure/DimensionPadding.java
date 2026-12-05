package net.minecraft.world.gen.structure;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;
import java.util.function.Function;

public record DimensionPadding(int bottom, int top) {
	private static Codec<DimensionPadding> OBJECT_CODEC;
	public static Codec<DimensionPadding> CODEC;
	public static DimensionPadding NONE;
	public boolean paddedBySameDistance() { throw new UnsupportedOperationException(); }
}
