package net.minecraft.predicate.component;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import net.minecraft.component.*;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public final class ComponentMapPredicate implements Predicate<ComponentsAccess> {
	public static Codec<ComponentMapPredicate> CODEC;
	public static PacketCodec<RegistryByteBuf, ComponentMapPredicate> PACKET_CODEC;
	public static ComponentMapPredicate EMPTY;
	private List<Component<?>> components;
	public ComponentMapPredicate(List<Component<?>> components) { throw new UnsupportedOperationException(); }
	public static ComponentMapPredicate.Builder builder() { throw new UnsupportedOperationException(); }
	public static <T>ComponentMapPredicate of(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public static ComponentMapPredicate of(ComponentMap components) { throw new UnsupportedOperationException(); }
	public static ComponentMapPredicate ofFiltered(ComponentMap components, ComponentType<?>... types) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean test(ComponentsAccess componentsAccess) { throw new UnsupportedOperationException(); }
	public ComponentChanges toChanges() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private List<Component<?>> components;
		public Builder() { throw new UnsupportedOperationException(); }
		public <T>ComponentMapPredicate.Builder add(Component<T> component) { throw new UnsupportedOperationException(); }
		public <T>ComponentMapPredicate.Builder add(ComponentType<? super T> type, T value) { throw new UnsupportedOperationException(); }
		public ComponentMapPredicate build() { throw new UnsupportedOperationException(); }
	}
	public ComponentMapPredicate() {}
}
