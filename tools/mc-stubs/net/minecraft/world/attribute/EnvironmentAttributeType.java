package net.minecraft.world.attribute;

import com.google.common.collect.ImmutableBiMap;
import com.mojang.serialization.Codec;
import net.minecraft.registry.Registries;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.Interpolator;
import java.util.Map;

public record EnvironmentAttributeType<Value>(Codec<Value> valueCodec, Map<EnvironmentAttributeModifier.Type, EnvironmentAttributeModifier<Value, ?>> modifierLibrary, Codec<EnvironmentAttributeModifier<Value, ?>> modifierCodec, Interpolator<Value> keyframeLerp, Interpolator<Value> stateChangeLerp, Interpolator<Value> spatialLerp, Interpolator<Value> partialTickLerp) {
	public static <Value>EnvironmentAttributeType<Value> interpolated(Codec<Value> valueCodec, Map<EnvironmentAttributeModifier.Type, EnvironmentAttributeModifier<Value, ?>> modifierLibrary, Interpolator<Value> lerp) { throw new UnsupportedOperationException(); }
	public static <Value>EnvironmentAttributeType<Value> interpolated(Codec<Value> valueCodec, Map<EnvironmentAttributeModifier.Type, EnvironmentAttributeModifier<Value, ?>> modifierLibrary, Interpolator<Value> spatialLerp, Interpolator<Value> partialTickLerp) { throw new UnsupportedOperationException(); }
	public static <Value>EnvironmentAttributeType<Value> discrete(Codec<Value> valueCodec, Map<EnvironmentAttributeModifier.Type, EnvironmentAttributeModifier<Value, ?>> modifierLibrary) { throw new UnsupportedOperationException(); }
	public static <Value>EnvironmentAttributeType<Value> discrete(Codec<Value> valueCodec) { throw new UnsupportedOperationException(); }
	private static <Value>Codec<EnvironmentAttributeModifier<Value, ?>> createModifierCodec(Map<EnvironmentAttributeModifier.Type, EnvironmentAttributeModifier<Value, ?>> modifierLibrary) { throw new UnsupportedOperationException(); }
	public void validate(EnvironmentAttributeModifier<Value, ?> modifier) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
