package net.minecraft.world.gen.chunk;

import com.google.common.primitives.Doubles;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.doubles.DoubleArrays;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Util;
import net.minecraft.util.math.*;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class BlendingData {
	private static double COLLIDABLE_BLOCK_DENSITY_THRESHOLD;
	protected static int BIOME_BLOCK_STEP;
	protected static int BLEND_SECTION_COUNT;
	protected static int BLEND_RADIUS;
	private static double MAX_DENSITY;
	private static double MIN_DENSITY;
	private static int EXTRA_SECTION_COUNT;
	private static int BIOMES_PER_CHUNK;
	private static int LAST_CHUNK_BIOME_INDEX;
	private static int CHUNK_BIOME_END_INDEX;
	private static int NORTH_WEST_END_INDEX;
	private static int SOUTH_EAST_END_INDEX_PART;
	static int HORIZONTAL_BIOME_COUNT;
	private HeightLimitView oldHeightLimit;
	private static List<Block> SURFACE_BLOCKS;
	protected static double UNSET_SURFACE_HEIGHT;
	private boolean initializedBlendingData;
	private double[] surfaceHeights;
	private List< List< RegistryEntry<Biome>>> biomes;
	private double[][] collidableBlockDensities;
	public BlendingData(int oldBottomSectionY, int oldTopSectionY, Optional<double[]> heights) { throw new UnsupportedOperationException(); }
	public static BlendingData fromSerialized(BlendingData.Serialized serialized) { throw new UnsupportedOperationException(); }
	public BlendingData.Serialized toSerialized() { throw new UnsupportedOperationException(); }
	public static BlendingData getBlendingData(ChunkRegion chunkRegion, int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public static Set<EightWayDirection> getAdjacentChunksWithNoise(StructureWorldAccess access, int chunkX, int chunkZ, boolean oldNoise) { throw new UnsupportedOperationException(); }
	private void initChunkBlendingData(Chunk chunk, Set<EightWayDirection> newNoiseChunkDirections) { throw new UnsupportedOperationException(); }
	private void initBlockColumn(int index, Chunk chunk, int chunkBlockX, int chunkBlockZ) { throw new UnsupportedOperationException(); }
	private int getSurfaceBlockY(Chunk chunk, int blockX, int blockZ) { throw new UnsupportedOperationException(); }
	private static double getAboveCollidableBlockValue(Chunk chunk, BlockPos.Mutable mutablePos) { throw new UnsupportedOperationException(); }
	private static double getCollidableBlockDensityBelow(Chunk chunk, BlockPos.Mutable mutablePos) { throw new UnsupportedOperationException(); }
	private double[] calculateCollidableBlockDensityColumn(Chunk chunk, int chunkBlockX, int chunkBlockZ, int surfaceHeight) { throw new UnsupportedOperationException(); }
	private List<RegistryEntry<Biome>> getVerticalBiomeSections(Chunk chunk, int chunkBlockX, int chunkBlockZ) { throw new UnsupportedOperationException(); }
	private static boolean isCollidableAndNotTreeAt(Chunk chunk, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected double getHeight(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	private double getCollidableBlockDensity(double [] collidableBlockDensityColumn, int halfSectionY) { throw new UnsupportedOperationException(); }
	protected double getCollidableBlockDensity(int chunkBiomeX, int halfSectionY, int chunkBiomeZ) { throw new UnsupportedOperationException(); }
	protected void acceptBiomes(int biomeX, int biomeY, int biomeZ, BlendingData.BiomeConsumer consumer) { throw new UnsupportedOperationException(); }
	protected void acceptHeights(int biomeX, int biomeZ, BlendingData.HeightConsumer consumer) { throw new UnsupportedOperationException(); }
	protected void acceptCollidableBlockDensities(int biomeX, int biomeZ, int minHalfSectionY, int maxHalfSectionY, BlendingData.CollidableBlockDensityConsumer consumer) { throw new UnsupportedOperationException(); }
	private int getVerticalHalfSectionCount() { throw new UnsupportedOperationException(); }
	private int getVerticalBiomeCount() { throw new UnsupportedOperationException(); }
	private int getOneAboveBottomHalfSectionY() { throw new UnsupportedOperationException(); }
	private int getBottomHalfSectionY() { throw new UnsupportedOperationException(); }
	private int getHalfSectionHeight(int halfSectionY) { throw new UnsupportedOperationException(); }
	private static int getNorthWestIndex(int chunkBiomeX, int chunkBiomeZ) { throw new UnsupportedOperationException(); }
	private static int getSouthEastIndex(int chunkBiomeX, int chunkBiomeZ) { throw new UnsupportedOperationException(); }
	private static int getX(int index) { throw new UnsupportedOperationException(); }
	private static int getZ(int index) { throw new UnsupportedOperationException(); }
	private static int clampPositive(int value) { throw new UnsupportedOperationException(); }
	public HeightLimitView getOldHeightLimit() { throw new UnsupportedOperationException(); }
	protected interface BiomeConsumer {
		void consume(int biomeX, int biomeZ, RegistryEntry<Biome> biome);
	}
	protected interface CollidableBlockDensityConsumer {
		void consume(int biomeX, int halfSectionY, int biomeZ, double collidableBlockDensity);
	}
	protected interface HeightConsumer {
		void consume(int biomeX, int biomeZ, double height);
	}
	public record Serialized(int minSection, int maxSection, Optional<double[]> heights) {
		private static Codec<double[]> DOUBLE_ARRAY_CODEC;
		public static Codec<BlendingData.Serialized> CODEC;
		private static DataResult<BlendingData.Serialized> validate(BlendingData.Serialized serialized) { throw new UnsupportedOperationException(); }
	}
	public BlendingData() {}
}
