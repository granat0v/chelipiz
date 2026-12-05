package net.minecraft.world.attribute.timeline;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryFixedCodec;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeModifier;
import net.minecraft.world.attribute.EnvironmentAttributes;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.LongSupplier;

public class Timeline {
	public static Codec<RegistryEntry<Timeline>> REGISTRY_CODEC;
	private static Codec<Map<EnvironmentAttribute<?>, TimelineEntry<?, ?>>> TRACKS_BY_ATTRIBUTE_CODEC;
	public static Codec<Timeline> CODEC;
	public static Codec<Timeline> NETWORK_CODEC;
	private Optional<Integer> periodTicks;
	private Map<EnvironmentAttribute<?>, TimelineEntry<?, ?>> tracks;
	public Timeline(Optional<Integer> periodTicks, Map<EnvironmentAttribute<?>, TimelineEntry<?, ?>> entries) { throw new UnsupportedOperationException(); }
	private static Timeline retainSyncedAttributes(Timeline timeline) { throw new UnsupportedOperationException(); }
	private static DataResult<Timeline> validate(Timeline timeline) { throw new UnsupportedOperationException(); }
	public static Timeline.Builder builder() { throw new UnsupportedOperationException(); }
	public long getEffectiveTimeOfDay(World world) { throw new UnsupportedOperationException(); }
	public long getRawTimeOfDay(World world) { throw new UnsupportedOperationException(); }
	public Optional<Integer> getPeriod() { throw new UnsupportedOperationException(); }
	public Set<EnvironmentAttribute<?>> getAttributes() { throw new UnsupportedOperationException(); }
	public <Value>TrackAttributeModification<Value, ?> getModification(EnvironmentAttribute<Value> attribute, LongSupplier timeSupplier) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Optional<Integer> periodTicks;
		private ImmutableMap.Builder<EnvironmentAttribute<?>, TimelineEntry<?, ?>> entries;
		public Builder() { throw new UnsupportedOperationException(); }
		public Timeline.Builder period(int periodTicks) { throw new UnsupportedOperationException(); }
		public <Value, Argument>Timeline.Builder entry(EnvironmentAttribute<Value> attribute, EnvironmentAttributeModifier<Value, Argument> modifier, Consumer<Track.Builder<Argument>> builderCallback) { throw new UnsupportedOperationException(); }
		public <Value>Timeline.Builder entry(EnvironmentAttribute<Value> attribute, Consumer<Track.Builder<Value>> builderCallback) { throw new UnsupportedOperationException(); }
		public Timeline build() { throw new UnsupportedOperationException(); }
	}
	public Timeline() {}
}
