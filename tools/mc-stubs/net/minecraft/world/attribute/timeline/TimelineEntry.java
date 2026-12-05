package net.minecraft.world.attribute.timeline;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import net.minecraft.util.Util;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeModifier;
import java.util.Optional;
import java.util.function.LongSupplier;

public record TimelineEntry<Value, Argument>(EnvironmentAttributeModifier<Value, Argument> modifier, Track<Argument> argumentTrack) {
	public static <Value>Codec<TimelineEntry<Value, ?>> createCodec(EnvironmentAttribute<Value> attribute) { throw new UnsupportedOperationException(); }
	private static <Value, Argument>MapCodec<TimelineEntry<Value, Argument>> createMapCodec(EnvironmentAttribute<Value> attribute, EnvironmentAttributeModifier<Value, Argument> modifier) { throw new UnsupportedOperationException(); }
	public TrackAttributeModification<Value, Argument> toModification(EnvironmentAttribute<Value> attribute, Optional<Integer> period, LongSupplier timeSupplier) { throw new UnsupportedOperationException(); }
	public static DataResult<TimelineEntry<?, ?>> validateKeyframesInPeriod(TimelineEntry<?, ?> entry, int period) { throw new UnsupportedOperationException(); }
}
