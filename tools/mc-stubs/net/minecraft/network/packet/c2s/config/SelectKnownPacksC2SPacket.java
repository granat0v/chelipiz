package net.minecraft.network.packet.c2s.config;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ServerConfigurationPacketListener;
import net.minecraft.network.packet.ConfigPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.registry.VersionedIdentifier;
import java.util.List;

public record SelectKnownPacksC2SPacket(List<VersionedIdentifier> knownPacks) implements Packet<ServerConfigurationPacketListener> {
	public static PacketCodec<ByteBuf, SelectKnownPacksC2SPacket> CODEC;
	public PacketType<SelectKnownPacksC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerConfigurationPacketListener serverConfigurationPacketListener) { throw new UnsupportedOperationException(); }
}
