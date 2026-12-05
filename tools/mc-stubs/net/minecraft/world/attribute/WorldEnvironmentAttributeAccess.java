package net.minecraft.world.attribute;

import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.minecraft.SharedConstants;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.attribute.timeline.Timeline;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.dimension.DimensionType;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.LongSupplier;
import java.util.stream.Stream;

public class WorldEnvironmentAttributeAccess implements EnvironmentAttributeAccess {
	private Map<EnvironmentAttribute<?>, Entry<?>> entries;
	public WorldEnvironmentAttributeAccess(Map<EnvironmentAttribute<?>, List<EnvironmentAttributeFunction<?>>> modificationsByAttribute) { throw new UnsupportedOperationException(); }
	private <Value>Entry<Value> computeEntry(EnvironmentAttribute<Value> attribute, List<? extends EnvironmentAttributeFunction<?>> mods) { throw new UnsupportedOperationException(); }
	public static Builder builder() { throw new UnsupportedOperationException(); }
	static void addModifiersFromWorld(Builder builder, World world) { throw new UnsupportedOperationException(); }
	private static void addModifiersFromDimension(Builder builder, DimensionType dimensionType) { throw new UnsupportedOperationException(); }
	private static void addModifiersFromBiomes(Builder builder, RegistryWrapper<Biome> biomeRegistry, BiomeAccess biomeAccess) { throw new UnsupportedOperationException(); }
	private static <Value>void addModifiersFromBiomes(Builder builder, EnvironmentAttribute<Value> attribute, BiomeAccess biomeAccess) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private <Value>Entry<Value> getEntry(EnvironmentAttribute<Value> attribute) { throw new UnsupportedOperationException(); }
	public <Value>Value getAttributeValue(EnvironmentAttribute<Value> attribute) { throw new UnsupportedOperationException(); }
	public <Value>Value getAttributeValue(EnvironmentAttribute<Value> attribute, Vec3d pos, WeightedAttributeList pool) { throw new UnsupportedOperationException(); }
	<Value>Value getDefaultValue(EnvironmentAttribute<Value> attribute) { throw new UnsupportedOperationException(); }
	boolean isPositional(EnvironmentAttribute<?> attribute) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Map<EnvironmentAttribute<?>, List<EnvironmentAttributeFunction<?>>> modifications;
		public Builder() { throw new UnsupportedOperationException(); }
		public Builder world(World world) { throw new UnsupportedOperationException(); }
		public Builder addFromMap(EnvironmentAttributeMap attributes) { throw new UnsupportedOperationException(); }
		private <Value>Builder addFromMap(EnvironmentAttribute<Value> attribute, EnvironmentAttributeMap attributeMap) { throw new UnsupportedOperationException(); }
		public <Value>Builder constant(EnvironmentAttribute<Value> attribute, EnvironmentAttributeFunction.Constant<Value> mod) { throw new UnsupportedOperationException(); }
		public <Value>Builder timeBased(EnvironmentAttribute<Value> attribute, EnvironmentAttributeFunction.TimeBased<Value> mod) { throw new UnsupportedOperationException(); }
		public <Value>Builder positional(EnvironmentAttribute<Value> attribute, EnvironmentAttributeFunction.Positional<Value> mod) { throw new UnsupportedOperationException(); }
		private <Value>Builder addModification(EnvironmentAttribute<Value> attribute, EnvironmentAttributeFunction<Value> mod) { throw new UnsupportedOperationException(); }
		public Builder addFromTimeline(RegistryEntry<Timeline> timeline, LongSupplier timeSupplier) { throw new UnsupportedOperationException(); }
		private <Value>void addModificationFromTimeline(RegistryEntry<Timeline> timeline, EnvironmentAttribute<Value> attribute, LongSupplier timeSupplier) { throw new UnsupportedOperationException(); }
		public WorldEnvironmentAttributeAccess build() { throw new UnsupportedOperationException(); }
	}
	static class Entry<Value> {
		private EnvironmentAttribute<Value> attribute;
		public Value defaultValue;
		private List<EnvironmentAttributeFunction<Value>> modifications;
		public boolean positional;
		private Value cachedValue;
		private int age;
		public Entry(EnvironmentAttribute<Value> attribute, Value defaultValue, List<EnvironmentAttributeFunction<Value>> modifications, boolean positional) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public Value get() { throw new UnsupportedOperationException(); }
		public Value getAt(Vec3d pos, WeightedAttributeList weightedAttributeList) { throw new UnsupportedOperationException(); }
		private Value computeAt(Vec3d pos, WeightedAttributeList weightedAttributeList) { throw new UnsupportedOperationException(); }
		private Value compute() { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
	public WorldEnvironmentAttributeAccess() {}
}
