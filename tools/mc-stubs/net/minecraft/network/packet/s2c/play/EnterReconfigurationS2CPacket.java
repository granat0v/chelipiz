package net.minecraft.network.packet.s2c.play;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class EnterReconfigurationS2CPacket implements Packet<ClientPlayPacketListener> {
	public static EnterReconfigurationS2CPacket INSTANCE;
	public static PacketCodec<ByteBuf, EnterReconfigurationS2CPacket> CODEC;
	public EnterReconfigurationS2CPacket() { throw new UnsupportedOperationException(); }
	public PacketType<EnterReconfigurationS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public boolean transitionsNetworkState() { throw new UnsupportedOperationException(); }
}
