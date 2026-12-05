package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.light.LightingProvider;
import org.jspecify.annotations.Nullable;
import java.util.BitSet;

public class ChunkDataS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, ChunkDataS2CPacket> CODEC;
	private int chunkX;
	private int chunkZ;
	private ChunkData chunkData;
	private LightData lightData;
	public ChunkDataS2CPacket(WorldChunk chunk, LightingProvider lightProvider, BitSet skyBits, BitSet blockBits) { throw new UnsupportedOperationException(); }
	public ChunkDataS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ChunkDataS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getChunkX() { throw new UnsupportedOperationException(); }
	public int getChunkZ() { throw new UnsupportedOperationException(); }
	public ChunkData getChunkData() { throw new UnsupportedOperationException(); }
	public LightData getLightData() { throw new UnsupportedOperationException(); }
	public ChunkDataS2CPacket() {}
}
