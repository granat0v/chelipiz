package net.minecraft.component;

import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import org.jspecify.annotations.Nullable;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public final class ComponentChanges {
	private static int MAX_PACKET_MAP_SIZE;
	private static String REMOVE_PREFIX;
	public static ComponentChanges EMPTY;
	public static Codec<ComponentChanges> CODEC;
	public static PacketCodec<RegistryByteBuf, ComponentChanges> PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, ComponentChanges> LENGTH_PREPENDED_PACKET_CODEC;
	public Reference2ObjectMap<ComponentType<?>, Optional<?>> changedComponents;
	private static PacketCodec<RegistryByteBuf, ComponentChanges> createPacketCodec(ComponentChanges.PacketCodecFunction packetCodecFunction) { throw new UnsupportedOperationException(); }
	public ComponentChanges(Reference2ObjectMap<ComponentType<?>, Optional<?>> changedComponents) { throw new UnsupportedOperationException(); }
	public static ComponentChanges.Builder builder() { throw new UnsupportedOperationException(); }
	public <T>Optional<? extends T> get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	public Set<Entry<ComponentType<?>, Optional<?>>> entrySet() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public ComponentChanges withRemovedIf(Predicate<ComponentType<?>> removedTypePredicate) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public ComponentChanges.AddedRemovedPair toAddedRemovedPair() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	static String toString(Reference2ObjectMap<ComponentType<?>, Optional<?>> changes) { throw new UnsupportedOperationException(); }
	public record AddedRemovedPair(ComponentMap added, Set<ComponentType<?>> removed) {
		public static ComponentChanges.AddedRemovedPair EMPTY;
	}
	public static class Builder {
		private Reference2ObjectMap<ComponentType<?>, Optional<?>> changes;
		public Builder() { throw new UnsupportedOperationException(); }
		public <T>ComponentChanges.Builder add(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
		public <T>ComponentChanges.Builder remove(ComponentType<T> type) { throw new UnsupportedOperationException(); }
		public <T>ComponentChanges.Builder add(Component<T> component) { throw new UnsupportedOperationException(); }
		public ComponentChanges build() { throw new UnsupportedOperationException(); }
	}
	interface PacketCodecFunction {
		<T>PacketCodec<? super RegistryByteBuf, T> apply(ComponentType<T> type);
	}
	record Type(ComponentType<?> type, boolean removed) {
		public static Codec<ComponentChanges.Type> CODEC;
		public Codec<?> getValueCodec() { throw new UnsupportedOperationException(); }
	}
	public ComponentChanges() {}
}
