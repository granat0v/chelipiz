package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.light.LightingProvider;
import org.jspecify.annotations.Nullable;
import java.util.BitSet;

public class LightUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, LightUpdateS2CPacket> CODEC;
	private int chunkX;
	private int chunkZ;
	private LightData data;
	public LightUpdateS2CPacket(ChunkPos chunkPos, LightingProvider lightProvider, BitSet skyBits, BitSet blockBits) { throw new UnsupportedOperationException(); }
	public LightUpdateS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<LightUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getChunkX() { throw new UnsupportedOperationException(); }
	public int getChunkZ() { throw new UnsupportedOperationException(); }
	public LightData getData() { throw new UnsupportedOperationException(); }
	public LightUpdateS2CPacket() {}
}
