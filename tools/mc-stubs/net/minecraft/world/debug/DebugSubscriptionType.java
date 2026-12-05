package net.minecraft.world.debug;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.Optional;

public class DebugSubscriptionType<T> {
	public static int DEFAULT_EXPIRY;
	public PacketCodec<? super RegistryByteBuf, T> packetCodec;
	private int expiry;
	public DebugSubscriptionType(PacketCodec<? super RegistryByteBuf, T> packetCodec, int expiry) { throw new UnsupportedOperationException(); }
	public DebugSubscriptionType(PacketCodec<? super RegistryByteBuf, T> packetCodec) { throw new UnsupportedOperationException(); }
	public OptionalValue<T> optionalValueFor(T value) { throw new UnsupportedOperationException(); }
	public OptionalValue<T> optionalValueFor() { throw new UnsupportedOperationException(); }
	public Value<T> valueFor(T value) { throw new UnsupportedOperationException(); }
	public PacketCodec<? super RegistryByteBuf, T> getPacketCodec() { throw new UnsupportedOperationException(); }
	public int getExpiry() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public record OptionalValue<T>(DebugSubscriptionType<T> subscription, Optional<T> value) {
		public static PacketCodec<RegistryByteBuf, OptionalValue<?>> PACKET_CODEC;
		private static <T>PacketCodec<? super RegistryByteBuf, OptionalValue<T>> createPacketCodec(DebugSubscriptionType<T> type) { throw new UnsupportedOperationException(); }
	}
	public record Value<T>(DebugSubscriptionType<T> subscription, T value) {
		public static PacketCodec<RegistryByteBuf, Value<?>> PACKET_CODEC;
		private static <T>PacketCodec<? super RegistryByteBuf, Value<T>> createPacketCodec(DebugSubscriptionType<T> type) { throw new UnsupportedOperationException(); }
	}
	public DebugSubscriptionType() {}
}
