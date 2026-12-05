package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import org.jspecify.annotations.Nullable;

public class EntityAttachS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, EntityAttachS2CPacket> CODEC;
	private int attachedEntityId;
	private int holdingEntityId;
	public EntityAttachS2CPacket(Entity attachedEntity, Entity holdingEntity) { throw new UnsupportedOperationException(); }
	public EntityAttachS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<EntityAttachS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getAttachedEntityId() { throw new UnsupportedOperationException(); }
	public int getHoldingEntityId() { throw new UnsupportedOperationException(); }
	public EntityAttachS2CPacket() {}
}
