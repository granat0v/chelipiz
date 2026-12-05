package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class ScreenHandlerPropertyUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, ScreenHandlerPropertyUpdateS2CPacket> CODEC;
	private int syncId;
	private int propertyId;
	private int value;
	public ScreenHandlerPropertyUpdateS2CPacket(int syncId, int propertyId, int value) { throw new UnsupportedOperationException(); }
	public ScreenHandlerPropertyUpdateS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ScreenHandlerPropertyUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getSyncId() { throw new UnsupportedOperationException(); }
	public int getPropertyId() { throw new UnsupportedOperationException(); }
	public int getValue() { throw new UnsupportedOperationException(); }
	public ScreenHandlerPropertyUpdateS2CPacket() {}
}
