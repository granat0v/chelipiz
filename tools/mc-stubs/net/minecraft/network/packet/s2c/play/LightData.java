package net.minecraft.network.packet.s2c.play;

import com.google.common.collect.Lists;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.light.LightingProvider;
import org.jspecify.annotations.Nullable;
import java.util.BitSet;
import java.util.List;

public class LightData {
	private static PacketCodec<ByteBuf, byte[]> CODEC;
	private BitSet initedSky;
	private BitSet initedBlock;
	private BitSet uninitedSky;
	private BitSet uninitedBlock;
	private List<byte[]> skyNibbles;
	private List<byte[]> blockNibbles;
	public LightData(ChunkPos pos, LightingProvider lightProvider, BitSet skyBits, BitSet blockBits) { throw new UnsupportedOperationException(); }
	public LightData(PacketByteBuf buf, int x, int y) { throw new UnsupportedOperationException(); }
	public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void putChunk(ChunkPos pos, LightingProvider lightProvider, LightType type, int y, BitSet initialized, BitSet uninitialized, List<byte[]> nibbles) { throw new UnsupportedOperationException(); }
	public BitSet getInitedSky() { throw new UnsupportedOperationException(); }
	public BitSet getUninitedSky() { throw new UnsupportedOperationException(); }
	public List<byte[]> getSkyNibbles() { throw new UnsupportedOperationException(); }
	public BitSet getInitedBlock() { throw new UnsupportedOperationException(); }
	public BitSet getUninitedBlock() { throw new UnsupportedOperationException(); }
	public List<byte[]> getBlockNibbles() { throw new UnsupportedOperationException(); }
	public LightData() {}
}
