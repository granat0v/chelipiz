package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class OpenMountScreenS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, OpenMountScreenS2CPacket> CODEC;
	private int syncId;
	private int slotColumnCount;
	private int mountId;
	public OpenMountScreenS2CPacket(int syncId, int slotColumnCount, int mountId) { throw new UnsupportedOperationException(); }
	public OpenMountScreenS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<OpenMountScreenS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getSyncId() { throw new UnsupportedOperationException(); }
	public int getSlotColumnCount() { throw new UnsupportedOperationException(); }
	public int getMountId() { throw new UnsupportedOperationException(); }
	public OpenMountScreenS2CPacket() {}
}
