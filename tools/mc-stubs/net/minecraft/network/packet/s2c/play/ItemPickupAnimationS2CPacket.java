package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class ItemPickupAnimationS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, ItemPickupAnimationS2CPacket> CODEC;
	private int entityId;
	private int collectorEntityId;
	private int stackAmount;
	public ItemPickupAnimationS2CPacket(int entityId, int collectorId, int stackAmount) { throw new UnsupportedOperationException(); }
	public ItemPickupAnimationS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ItemPickupAnimationS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getEntityId() { throw new UnsupportedOperationException(); }
	public int getCollectorEntityId() { throw new UnsupportedOperationException(); }
	public int getStackAmount() { throw new UnsupportedOperationException(); }
	public ItemPickupAnimationS2CPacket() {}
}
