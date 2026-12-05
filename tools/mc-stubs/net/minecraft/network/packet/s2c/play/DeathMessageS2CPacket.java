package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;

public record DeathMessageS2CPacket(int playerId, Text message) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, DeathMessageS2CPacket> CODEC;
	public PacketType<DeathMessageS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public boolean isWritingErrorSkippable() { throw new UnsupportedOperationException(); }
}
