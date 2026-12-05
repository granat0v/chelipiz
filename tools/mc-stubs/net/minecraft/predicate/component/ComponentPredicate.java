package net.minecraft.predicate.component;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public interface ComponentPredicate {
	public static final Codec<Map<ComponentPredicate.Type<?>, ComponentPredicate>> PREDICATES_MAP_CODEC = null;
	public static final PacketCodec<RegistryByteBuf, ComponentPredicate.Typed<?>> SINGLE_PREDICATE_PACKET_CODEC = null;
	public static final PacketCodec<RegistryByteBuf, Map<ComponentPredicate.Type<?>, ComponentPredicate>> PREDICATES_MAP_PACKET_CODEC = null;
	static MapCodec<ComponentPredicate.Typed<?>> createCodec(String predicateFieldName) { throw new UnsupportedOperationException(); }
	boolean test(ComponentsAccess components);
	final class OfExistence extends ComponentPredicate.TypeImpl<ComponentExistencePredicate> {
		private ComponentExistencePredicate predicate;
		public OfExistence(ComponentExistencePredicate predicate) { throw new UnsupportedOperationException(); }
		public ComponentExistencePredicate getPredicate() { throw new UnsupportedOperationException(); }
		public ComponentType<?> getComponentType() { throw new UnsupportedOperationException(); }
		public static ComponentPredicate.OfExistence toPredicateType(ComponentType<?> type) { throw new UnsupportedOperationException(); }
		public OfExistence() {}
	}
	final class OfValue<T> extends ComponentPredicate.TypeImpl<T> {
		public OfValue(Codec<T> codec) { throw new UnsupportedOperationException(); }
		public OfValue() {}
	}
	interface Type<T> {
		public static final Codec<ComponentPredicate.Type<?>> CODEC = null;
		public static final PacketCodec<RegistryByteBuf, ComponentPredicate.Type<?>> PACKET_CODEC = null;
		private static <T extends ComponentPredicate.Type<?>>Either<T, ComponentType<?>> fromType(T type) { throw new UnsupportedOperationException(); }
		private static ComponentPredicate.Type<?> toType(Either<ComponentPredicate.Type<?>, ComponentType<?>> either) { throw new UnsupportedOperationException(); }
		Codec<T> getPredicateCodec();
		MapCodec<ComponentPredicate.Typed<T>> getTypedCodec();
		PacketCodec<RegistryByteBuf, ComponentPredicate.Typed<T>> getTypedPacketCodec();
	}
	abstract class TypeImpl<T> implements ComponentPredicate.Type<T> {
		private Codec<T> predicateCodec;
		private MapCodec<ComponentPredicate.Typed<T>> typedCodec;
		private PacketCodec<RegistryByteBuf, ComponentPredicate.Typed<T>> packetCodec;
		public TypeImpl(Codec<T> predicateCodec) { throw new UnsupportedOperationException(); }
		public Codec<T> getPredicateCodec() { throw new UnsupportedOperationException(); }
		public MapCodec<ComponentPredicate.Typed<T>> getTypedCodec() { throw new UnsupportedOperationException(); }
		public PacketCodec<RegistryByteBuf, ComponentPredicate.Typed<T>> getTypedPacketCodec() { throw new UnsupportedOperationException(); }
		public TypeImpl() {}
	}
	record Typed<T>(ComponentPredicate.Type<T> type, T predicate) {
		static <T extends ComponentPredicate>MapCodec<ComponentPredicate.Typed<T>> getCodec(ComponentPredicate.Type<T> type, Codec<T> valueCodec) { throw new UnsupportedOperationException(); }
		private static <T extends ComponentPredicate>ComponentPredicate.Typed<T> fromEntry(Entry<ComponentPredicate.Type<?>, T> entry) { throw new UnsupportedOperationException(); }
	}
}
