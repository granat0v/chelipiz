package net.minecraft.world.chunk;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ChunkLevelType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import org.jspecify.annotations.Nullable;

public class EmptyChunk extends WorldChunk {
	private RegistryEntry<Biome> biomeEntry;
	public EmptyChunk(World world, ChunkPos pos, RegistryEntry<Biome> biomeEntry) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockState setBlockState(BlockPos pos, BlockState state, int flags) { throw new UnsupportedOperationException(); }
	public FluidState getFluidState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getLuminance(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockEntity getBlockEntity(BlockPos pos, WorldChunk.CreationType creationType) { throw new UnsupportedOperationException(); }
	public void addBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public void setBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public void removeBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean areSectionsEmptyBetween(int lowerHeight, int upperHeight) { throw new UnsupportedOperationException(); }
	public ChunkLevelType getLevelType() { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	public EmptyChunk() {}
}
