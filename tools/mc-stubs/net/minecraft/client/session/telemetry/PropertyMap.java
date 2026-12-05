package net.minecraft.client.session.telemetry;

import com.mojang.serialization.*;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

public class PropertyMap {
	public Map<TelemetryEventProperty<?>, Object> backingMap;
	public PropertyMap(Map<TelemetryEventProperty<?>, Object> backingMap) { throw new UnsupportedOperationException(); }
	public static PropertyMap.Builder builder() { throw new UnsupportedOperationException(); }
	public static MapCodec<PropertyMap> createCodec(List<TelemetryEventProperty<?>> properties) { throw new UnsupportedOperationException(); }
	public <T>T get(TelemetryEventProperty<T> property) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Set<TelemetryEventProperty<?>> keySet() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Map<TelemetryEventProperty<?>, Object> backingMap;
		public Builder() { throw new UnsupportedOperationException(); }
		public <T>PropertyMap.Builder put(TelemetryEventProperty<T> property, T value) { throw new UnsupportedOperationException(); }
		public <T>PropertyMap.Builder putIfNonNull(TelemetryEventProperty<T> property, T value) { throw new UnsupportedOperationException(); }
		public PropertyMap.Builder putAll(PropertyMap map) { throw new UnsupportedOperationException(); }
		public PropertyMap build() { throw new UnsupportedOperationException(); }
	}
	public PropertyMap() {}
}
