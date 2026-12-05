package net.minecraft.network.packet.s2c.config;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientConfigurationPacketListener;
import net.minecraft.network.packet.ConfigPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.SerializableRegistries;
import net.minecraft.util.Identifier;
import java.util.List;

public record DynamicRegistriesS2CPacket(RegistryKey<? extends Registry<?>> registry, List<SerializableRegistries.SerializedRegistryEntry> entries) implements Packet<ClientConfigurationPacketListener> {
	private static PacketCodec<ByteBuf, RegistryKey<? extends Registry<?>>> REGISTRY_KEY_CODEC;
	public static PacketCodec<PacketByteBuf, DynamicRegistriesS2CPacket> CODEC;
	public PacketType<DynamicRegistriesS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientConfigurationPacketListener clientConfigurationPacketListener) { throw new UnsupportedOperationException(); }
}
