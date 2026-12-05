package net.minecraft.world.gen.feature;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.chunk.ProtoChunk;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.carver.CarvingMask;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.Optional;

public class FeaturePlacementContext extends HeightContext {
	private StructureWorldAccess world;
	private ChunkGenerator generator;
	private Optional<PlacedFeature> placedFeature;
	public FeaturePlacementContext(StructureWorldAccess world, ChunkGenerator generator, Optional<PlacedFeature> placedFeature) { throw new UnsupportedOperationException(); }
	public int getTopY(Heightmap.Type heightmap, int x, int z) { throw new UnsupportedOperationException(); }
	public CarvingMask getOrCreateCarvingMask(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getBottomY() { throw new UnsupportedOperationException(); }
	public StructureWorldAccess getWorld() { throw new UnsupportedOperationException(); }
	public Optional<PlacedFeature> getPlacedFeature() { throw new UnsupportedOperationException(); }
	public ChunkGenerator getChunkGenerator() { throw new UnsupportedOperationException(); }
	public FeaturePlacementContext() {}
}
