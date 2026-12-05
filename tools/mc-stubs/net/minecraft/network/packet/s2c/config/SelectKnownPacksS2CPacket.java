package net.minecraft.network.packet.s2c.config;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientConfigurationPacketListener;
import net.minecraft.network.packet.ConfigPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.registry.VersionedIdentifier;
import java.util.List;

public record SelectKnownPacksS2CPacket(List<VersionedIdentifier> knownPacks) implements Packet<ClientConfigurationPacketListener> {
	public static PacketCodec<ByteBuf, SelectKnownPacksS2CPacket> CODEC;
	public PacketType<SelectKnownPacksS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientConfigurationPacketListener clientConfigurationPacketListener) { throw new UnsupportedOperationException(); }
}
