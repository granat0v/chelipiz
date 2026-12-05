package net.minecraft.predicate.component;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import java.util.Map;
import java.util.function.Predicate;

public record ComponentsPredicate(ComponentMapPredicate exact, Map<ComponentPredicate.Type<?>, ComponentPredicate> partial) implements Predicate<ComponentsAccess> {
	public static ComponentsPredicate EMPTY;
	public static MapCodec<ComponentsPredicate> CODEC;
	public static PacketCodec<RegistryByteBuf, ComponentsPredicate> PACKET_CODEC;
	public boolean test(ComponentsAccess componentsAccess) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ComponentMapPredicate exact;
		private ImmutableMap.Builder<ComponentPredicate.Type<?>, ComponentPredicate> partial;
		public Builder() { throw new UnsupportedOperationException(); }
		public static ComponentsPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public ComponentsPredicate.Builder has(ComponentType<?> type) { throw new UnsupportedOperationException(); }
		public <T extends ComponentPredicate>ComponentsPredicate.Builder partial(ComponentPredicate.Type<T> type, T predicate) { throw new UnsupportedOperationException(); }
		public ComponentsPredicate.Builder exact(ComponentMapPredicate exactPredicate) { throw new UnsupportedOperationException(); }
		public ComponentsPredicate build() { throw new UnsupportedOperationException(); }
	}
}
