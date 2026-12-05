package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class UpdateSelectedSlotC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, UpdateSelectedSlotC2SPacket> CODEC;
	private int selectedSlot;
	public UpdateSelectedSlotC2SPacket(int selectedSlot) { throw new UnsupportedOperationException(); }
	public UpdateSelectedSlotC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<UpdateSelectedSlotC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getSelectedSlot() { throw new UnsupportedOperationException(); }
	public UpdateSelectedSlotC2SPacket() {}
}
