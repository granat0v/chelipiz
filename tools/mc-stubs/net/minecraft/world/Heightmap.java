package net.minecraft.world;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.collection.PackedIntegerArray;
import net.minecraft.util.collection.PaletteStorage;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.chunk.Chunk;
import org.slf4j.Logger;
import java.util.EnumSet;
import java.util.Set;
import java.util.function.IntFunction;
import java.util.function.Predicate;

public class Heightmap {
	private static Logger LOGGER;
	private static int SECTION_SIZE;
	static Predicate<BlockState> NOT_AIR;
	static Predicate<BlockState> SUFFOCATES;
	private PaletteStorage storage;
	private Predicate<BlockState> blockPredicate;
	private Chunk chunk;
	public Heightmap(Chunk chunk, Heightmap.Type type) { throw new UnsupportedOperationException(); }
	public static void populateHeightmaps(Chunk chunk, Set<Heightmap.Type> types) { throw new UnsupportedOperationException(); }
	public boolean trackUpdate(int x, int y, int z, BlockState state) { throw new UnsupportedOperationException(); }
	public int get(int x, int z) { throw new UnsupportedOperationException(); }
	public int getOneLower(int x, int z) { throw new UnsupportedOperationException(); }
	private int get(int index) { throw new UnsupportedOperationException(); }
	private void set(int x, int z, int height) { throw new UnsupportedOperationException(); }
	public void setTo(Chunk chunk, Heightmap.Type type, long[] values) { throw new UnsupportedOperationException(); }
	public long[] asLongArray() { throw new UnsupportedOperationException(); }
	private static int toIndex(int x, int z) { throw new UnsupportedOperationException(); }
	public enum Purpose {
		WORLDGEN, LIVE_WORLD, CLIENT;
	}
	public enum Type implements StringIdentifiable {
		WORLD_SURFACE_WG, WORLD_SURFACE, OCEAN_FLOOR_WG, OCEAN_FLOOR, MOTION_BLOCKING, MOTION_BLOCKING_NO_LEAVES;
		Type() {}
		public static Codec<Heightmap.Type> CODEC;
		private static IntFunction<Heightmap.Type> INDEX_MAPPER;
		public static PacketCodec<ByteBuf, Heightmap.Type> PACKET_CODEC;
		private int index;
		private String id;
		private Heightmap.Purpose purpose;
		private Predicate<BlockState> blockPredicate;
		Type(int index, String id, Heightmap.Purpose purpose, Predicate<BlockState> blockPredicate) { throw new UnsupportedOperationException(); }
		public String getId() { throw new UnsupportedOperationException(); }
		public boolean shouldSendToClient() { throw new UnsupportedOperationException(); }
		public boolean isStoredServerSide() { throw new UnsupportedOperationException(); }
		public Predicate<BlockState> getBlockPredicate() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public Heightmap() {}
}
