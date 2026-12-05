package net.minecraft.network.packet.s2c.common;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class ClearDialogS2CPacket implements Packet<ClientCommonPacketListener> {
	public static ClearDialogS2CPacket INSTANCE;
	public static PacketCodec<ByteBuf, ClearDialogS2CPacket> CODEC;
	public ClearDialogS2CPacket() { throw new UnsupportedOperationException(); }
	public PacketType<ClearDialogS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCommonPacketListener clientCommonPacketListener) { throw new UnsupportedOperationException(); }
}
