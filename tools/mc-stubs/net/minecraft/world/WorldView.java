package net.minecraft.world;

import net.minecraft.block.BlockState;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.attribute.EnvironmentAttributeAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.ColorResolver;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.dimension.DimensionType;
import org.jspecify.annotations.Nullable;
import java.util.stream.Stream;

public interface WorldView extends BlockRenderView, CollisionView, RedstoneView, BiomeAccess.Storage {
	Chunk getChunk(int chunkX, int chunkZ, ChunkStatus leastStatus, boolean create);
	boolean isChunkLoaded(int chunkX, int chunkZ);
	int getTopY(Heightmap.Type heightmap, int x, int z);
	default int getTopY(Heightmap.Type heightmap, BlockPos pos) { throw new UnsupportedOperationException(); }
	int getAmbientDarkness();
	BiomeAccess getBiomeAccess();
	default RegistryEntry<Biome> getBiome(BlockPos pos) { throw new UnsupportedOperationException(); }
	default Stream<BlockState> getStatesInBoxIfLoaded(Box box) { throw new UnsupportedOperationException(); }
	default int getColor(BlockPos pos, ColorResolver colorResolver) { throw new UnsupportedOperationException(); }
	default RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	RegistryEntry<Biome> getGeneratorStoredBiome(int biomeX, int biomeY, int biomeZ);
	boolean isClient();
	int getSeaLevel();
	DimensionType getDimension();
	default int getBottomY() { throw new UnsupportedOperationException(); }
	default int getHeight() { throw new UnsupportedOperationException(); }
	default BlockPos getTopPosition(Heightmap.Type heightmap, BlockPos pos) { throw new UnsupportedOperationException(); }
	default boolean isAir(BlockPos pos) { throw new UnsupportedOperationException(); }
	default boolean isSkyVisibleAllowingSea(BlockPos pos) { throw new UnsupportedOperationException(); }
	default float getPhototaxisFavor(BlockPos pos) { throw new UnsupportedOperationException(); }
	default float getBrightness(BlockPos pos) { throw new UnsupportedOperationException(); }
	default Chunk getChunk(BlockPos pos) { throw new UnsupportedOperationException(); }
	default Chunk getChunk(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	default Chunk getChunk(int chunkX, int chunkZ, ChunkStatus status) { throw new UnsupportedOperationException(); }
	default BlockView getChunkAsView(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	default boolean isWater(BlockPos pos) { throw new UnsupportedOperationException(); }
	default boolean containsFluid(Box box) { throw new UnsupportedOperationException(); }
	default int getLightLevel(BlockPos pos) { throw new UnsupportedOperationException(); }
	default int getLightLevel(BlockPos pos, int ambientDarkness) { throw new UnsupportedOperationException(); }
	default boolean isPosLoaded(int x, int z) { throw new UnsupportedOperationException(); }
	default boolean isChunkLoaded(BlockPos pos) { throw new UnsupportedOperationException(); }
	default boolean isRegionLoaded(BlockPos min, BlockPos max) { throw new UnsupportedOperationException(); }
	default boolean isRegionLoaded(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	default boolean isRegionLoaded(int minX, int minZ, int maxX, int maxZ) { throw new UnsupportedOperationException(); }
	DynamicRegistryManager getRegistryManager();
	FeatureSet getEnabledFeatures();
	default <T>RegistryWrapper<T> createCommandRegistryWrapper(RegistryKey<? extends Registry<? extends T>> registryRef) { throw new UnsupportedOperationException(); }
	EnvironmentAttributeAccess getEnvironmentAttributes();
}
