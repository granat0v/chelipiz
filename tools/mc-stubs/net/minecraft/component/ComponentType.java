package net.minecraft.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Objects;

public interface ComponentType<T> {
	public static final Codec<ComponentType<?>> CODEC = null;
	public static final PacketCodec<RegistryByteBuf, ComponentType<?>> PACKET_CODEC = null;
	public static final Codec<ComponentType<?>> PERSISTENT_CODEC = null;
	public static final Codec<Map<ComponentType<?>, Object>> TYPE_TO_VALUE_MAP_CODEC = null;
	static <T>ComponentType.Builder<T> builder() { throw new UnsupportedOperationException(); }
	Codec<T> getCodec();
	default Codec<T> getCodecOrThrow() { throw new UnsupportedOperationException(); }
	default boolean shouldSkipSerialization() { throw new UnsupportedOperationException(); }
	boolean skipsHandAnimation();
	PacketCodec<? super RegistryByteBuf, T> getPacketCodec();
	static class Builder<T> {
		private Codec<T> codec;
		private PacketCodec<? super RegistryByteBuf, T> packetCodec;
		private boolean cache;
		private boolean skipsHandAnimation;
		public ComponentType.Builder<T> codec(Codec<T> codec) { throw new UnsupportedOperationException(); }
		public ComponentType.Builder<T> packetCodec(PacketCodec<? super RegistryByteBuf, T> packetCodec) { throw new UnsupportedOperationException(); }
		public ComponentType.Builder<T> cache() { throw new UnsupportedOperationException(); }
		public ComponentType<T> build() { throw new UnsupportedOperationException(); }
		public ComponentType.Builder<T> skipsHandAnimation() { throw new UnsupportedOperationException(); }
		static class SimpleDataComponentType<T> implements ComponentType<T> {
			private Codec<T> codec;
			private PacketCodec<? super RegistryByteBuf, T> packetCodec;
			private boolean skipsHandAnimation;
			public SimpleDataComponentType(Codec<T> codec, PacketCodec<? super RegistryByteBuf, T> packetCodec, boolean skipsHandAnimation) { throw new UnsupportedOperationException(); }
			public boolean skipsHandAnimation() { throw new UnsupportedOperationException(); }
			public Codec<T> getCodec() { throw new UnsupportedOperationException(); }
			public PacketCodec<? super RegistryByteBuf, T> getPacketCodec() { throw new UnsupportedOperationException(); }
			public String toString() { throw new UnsupportedOperationException(); }
			public SimpleDataComponentType() {}
		}
	}
}
