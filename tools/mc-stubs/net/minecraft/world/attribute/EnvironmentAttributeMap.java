package net.minecraft.world.attribute;

import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class EnvironmentAttributeMap {
	public static EnvironmentAttributeMap EMPTY;
	public static Codec<EnvironmentAttributeMap> CODEC;
	public static Codec<EnvironmentAttributeMap> NETWORK_CODEC;
	public static Codec<EnvironmentAttributeMap> POSITIONAL_CODEC;
	public Map<EnvironmentAttribute<?>, Entry<?, ?>> entries;
	private static EnvironmentAttributeMap fromRawMap(Map<?, ?> raw) { throw new UnsupportedOperationException(); }
	private static EnvironmentAttributeMap retainSyncedAttributes(EnvironmentAttributeMap map) { throw new UnsupportedOperationException(); }
	public EnvironmentAttributeMap(Map<EnvironmentAttribute<?>, Entry<?, ?>> entries) { throw new UnsupportedOperationException(); }
	public static Builder builder() { throw new UnsupportedOperationException(); }
	public <Value>Entry<Value, ?> getEntry(EnvironmentAttribute<Value> key) { throw new UnsupportedOperationException(); }
	public <Value>Value apply(EnvironmentAttribute<Value> key, Value value) { throw new UnsupportedOperationException(); }
	public boolean containsKey(EnvironmentAttribute<?> key) { throw new UnsupportedOperationException(); }
	public Set<EnvironmentAttribute<?>> keySet() { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Map<EnvironmentAttribute<?>, Entry<?, ?>> entries;
		public Builder() { throw new UnsupportedOperationException(); }
		public Builder addAll(EnvironmentAttributeMap map) { throw new UnsupportedOperationException(); }
		public <Value, Parameter>Builder with(EnvironmentAttribute<Value> key, EnvironmentAttributeModifier<Value, Parameter> modifier, Parameter param) { throw new UnsupportedOperationException(); }
		public <Value>Builder with(EnvironmentAttribute<Value> key, Value value) { throw new UnsupportedOperationException(); }
		public EnvironmentAttributeMap build() { throw new UnsupportedOperationException(); }
	}
	public record Entry<Value, Argument>(Argument argument, EnvironmentAttributeModifier<Value, Argument> modifier) {
		private static <Value>Codec<Entry<Value, ?>> createCodec(EnvironmentAttribute<Value> attribute) { throw new UnsupportedOperationException(); }
		private static <Value, Argument>MapCodec<Entry<Value, Argument>> createModifierDependentCodec(EnvironmentAttribute<Value> attribute, EnvironmentAttributeModifier<Value, Argument> modifier) { throw new UnsupportedOperationException(); }
		public Value apply(Value value) { throw new UnsupportedOperationException(); }
	}
	public EnvironmentAttributeMap() {}
}
