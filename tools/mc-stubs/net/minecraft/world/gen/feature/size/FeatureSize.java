package net.minecraft.world.gen.feature.size;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.Registries;
import java.util.Optional;
import java.util.OptionalInt;

public abstract class FeatureSize {
	public static Codec<FeatureSize> TYPE_CODEC;
	protected static int MAX_HEIGHT;
	protected OptionalInt minClippedHeight;
	protected static <S extends FeatureSize>RecordCodecBuilder<S, OptionalInt> createCodec() { throw new UnsupportedOperationException(); }
	public FeatureSize(OptionalInt minClippedHeight) { throw new UnsupportedOperationException(); }
	protected abstract FeatureSizeType<?> getType();
	public abstract int getRadius(int height, int y);
	public OptionalInt getMinClippedHeight() { throw new UnsupportedOperationException(); }
	public FeatureSize() {}
}
