package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPosition;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public record EntityPositionSyncS2CPacket(int id, EntityPosition values, boolean onGround) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, EntityPositionSyncS2CPacket> CODEC;
	public static EntityPositionSyncS2CPacket create(Entity entity) { throw new UnsupportedOperationException(); }
	public PacketType<EntityPositionSyncS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
