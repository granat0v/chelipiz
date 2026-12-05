package net.minecraft.network.packet.s2c.play;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import java.util.List;

public record ChunkBiomeDataS2CPacket(List<ChunkBiomeDataS2CPacket.Serialized> chunkBiomeData) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, ChunkBiomeDataS2CPacket> CODEC;
	private static int MAX_SIZE;
	public static ChunkBiomeDataS2CPacket create(List<WorldChunk> chunks) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ChunkBiomeDataS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public record Serialized(ChunkPos pos, byte buffer) {
		private static int getTotalPacketSize(WorldChunk chunk) { throw new UnsupportedOperationException(); }
		public PacketByteBuf toReadingBuf() { throw new UnsupportedOperationException(); }
		private ByteBuf toWritingBuf() { throw new UnsupportedOperationException(); }
		public static void write(PacketByteBuf buf, WorldChunk chunk) { throw new UnsupportedOperationException(); }
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	}
}
