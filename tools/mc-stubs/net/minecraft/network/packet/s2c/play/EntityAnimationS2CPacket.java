package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class EntityAnimationS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, EntityAnimationS2CPacket> CODEC;
	public static int SWING_MAIN_HAND;
	public static int WAKE_UP;
	public static int SWING_OFF_HAND;
	public static int CRIT;
	public static int ENCHANTED_HIT;
	private int entityId;
	private int animationId;
	public EntityAnimationS2CPacket(Entity entity, int animationId) { throw new UnsupportedOperationException(); }
	public EntityAnimationS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<EntityAnimationS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getEntityId() { throw new UnsupportedOperationException(); }
	public int getAnimationId() { throw new UnsupportedOperationException(); }
	public EntityAnimationS2CPacket() {}
}
