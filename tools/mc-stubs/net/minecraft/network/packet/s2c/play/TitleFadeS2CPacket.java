package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class TitleFadeS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, TitleFadeS2CPacket> CODEC;
	private int fadeInTicks;
	private int stayTicks;
	private int fadeOutTicks;
	public TitleFadeS2CPacket(int fadeInTicks, int stayTicks, int fadeOutTicks) { throw new UnsupportedOperationException(); }
	public TitleFadeS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<TitleFadeS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getFadeInTicks() { throw new UnsupportedOperationException(); }
	public int getStayTicks() { throw new UnsupportedOperationException(); }
	public int getFadeOutTicks() { throw new UnsupportedOperationException(); }
	public TitleFadeS2CPacket() {}
}
