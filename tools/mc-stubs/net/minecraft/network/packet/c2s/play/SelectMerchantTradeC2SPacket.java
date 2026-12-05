package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class SelectMerchantTradeC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, SelectMerchantTradeC2SPacket> CODEC;
	private int tradeId;
	public SelectMerchantTradeC2SPacket(int tradeId) { throw new UnsupportedOperationException(); }
	public SelectMerchantTradeC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<SelectMerchantTradeC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getTradeId() { throw new UnsupportedOperationException(); }
	public SelectMerchantTradeC2SPacket() {}
}
