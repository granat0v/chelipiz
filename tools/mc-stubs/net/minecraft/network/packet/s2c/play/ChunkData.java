package net.minecraft.network.packet.s2c.play;

import com.google.common.collect.Lists;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class ChunkData {
	private static PacketCodec<ByteBuf, Map<Heightmap.Type, long[]>> HEIGHTMAPS_PACKET_CODEC;
	private static int MAX_SECTIONS_DATA_SIZE;
	private Map<Heightmap.Type, long[]> heightmap;
	private byte[] sectionsData;
	private List<ChunkData.BlockEntityData> blockEntities;
	public ChunkData(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public ChunkData(RegistryByteBuf buf, int x, int z) { throw new UnsupportedOperationException(); }
	public void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private static int getSectionsPacketSize(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	private ByteBuf getWritableSectionsDataBuf() { throw new UnsupportedOperationException(); }
	public static void writeSections(PacketByteBuf buf, WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public Consumer<ChunkData.BlockEntityVisitor> getBlockEntities(int x, int z) { throw new UnsupportedOperationException(); }
	private void iterateBlockEntities(ChunkData.BlockEntityVisitor consumer, int x, int z) { throw new UnsupportedOperationException(); }
	public PacketByteBuf getSectionsDataBuf() { throw new UnsupportedOperationException(); }
	public Map<Heightmap.Type, long[]> getHeightmap() { throw new UnsupportedOperationException(); }
	static class BlockEntityData {
		public static PacketCodec<RegistryByteBuf, ChunkData.BlockEntityData> PACKET_CODEC;
		public static PacketCodec<RegistryByteBuf, List<ChunkData.BlockEntityData>> LIST_PACKET_CODEC;
		public int localXz;
		public int y;
		public BlockEntityType<?> type;
		public NbtCompound nbt;
		public BlockEntityData(int localXz, int y, BlockEntityType<?> type, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public BlockEntityData(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		static ChunkData.BlockEntityData of(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
		public BlockEntityData() {}
	}
	public interface BlockEntityVisitor {
		void accept(BlockPos pos, BlockEntityType<?> type, NbtCompound nbt);
	}
	public ChunkData() {}
}
