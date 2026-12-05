package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class ClientStatusC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, ClientStatusC2SPacket> CODEC;
	private ClientStatusC2SPacket.Mode mode;
	public ClientStatusC2SPacket(ClientStatusC2SPacket.Mode mode) { throw new UnsupportedOperationException(); }
	public ClientStatusC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ClientStatusC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public ClientStatusC2SPacket.Mode getMode() { throw new UnsupportedOperationException(); }
	public static enum Mode {
		PERFORM_RESPAWN, REQUEST_STATS;
	}
	public ClientStatusC2SPacket() {}
}
