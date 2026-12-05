package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class ChunkRenderDistanceCenterS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, ChunkRenderDistanceCenterS2CPacket> CODEC;
	private int chunkX;
	private int chunkZ;
	public ChunkRenderDistanceCenterS2CPacket(int x, int z) { throw new UnsupportedOperationException(); }
	public ChunkRenderDistanceCenterS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ChunkRenderDistanceCenterS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getChunkX() { throw new UnsupportedOperationException(); }
	public int getChunkZ() { throw new UnsupportedOperationException(); }
	public ChunkRenderDistanceCenterS2CPacket() {}
}
