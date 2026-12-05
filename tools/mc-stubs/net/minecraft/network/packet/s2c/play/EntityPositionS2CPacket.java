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

public record EntityPositionS2CPacket(int entityId, EntityPosition change, Set<PositionFlag> relatives, boolean onGround) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, EntityPositionS2CPacket> CODEC;
	public static EntityPositionS2CPacket create(int entityId, EntityPosition change, Set<PositionFlag> relatives, boolean onGround) { throw new UnsupportedOperationException(); }
	public PacketType<EntityPositionS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
