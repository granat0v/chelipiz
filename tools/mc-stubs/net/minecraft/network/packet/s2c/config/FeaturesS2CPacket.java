package net.minecraft.network.packet.s2c.config;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientConfigurationPacketListener;
import net.minecraft.network.packet.ConfigPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.util.Identifier;
import java.util.HashSet;
import java.util.Set;

public record FeaturesS2CPacket(Set<Identifier> features) implements Packet<ClientConfigurationPacketListener> {
	public static PacketCodec<PacketByteBuf, FeaturesS2CPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<FeaturesS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientConfigurationPacketListener clientConfigurationPacketListener) { throw new UnsupportedOperationException(); }
}
