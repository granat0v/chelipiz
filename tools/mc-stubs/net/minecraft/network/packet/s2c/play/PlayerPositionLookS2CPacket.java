package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.EntityPosition;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import java.util.Set;

public record PlayerPositionLookS2CPacket(int teleportId, EntityPosition change, Set<PositionFlag> relatives) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, PlayerPositionLookS2CPacket> CODEC;
	public static PlayerPositionLookS2CPacket of(int teleportId, EntityPosition pos, Set<PositionFlag> flags) { throw new UnsupportedOperationException(); }
	public PacketType<PlayerPositionLookS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
