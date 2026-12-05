package net.minecraft.network.packet.s2c.play;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class EnterCombatS2CPacket implements Packet<ClientPlayPacketListener> {
	public static EnterCombatS2CPacket INSTANCE;
	public static PacketCodec<ByteBuf, EnterCombatS2CPacket> CODEC;
	public EnterCombatS2CPacket() { throw new UnsupportedOperationException(); }
	public PacketType<EnterCombatS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
