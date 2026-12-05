package net.minecraft.world.chunk;

import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.StructureStart;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeSupplier;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import net.minecraft.world.chunk.light.ChunkSkyLight;
import net.minecraft.world.gen.carver.CarvingMask;
import net.minecraft.world.gen.chunk.BlendingData;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.tick.BasicTickScheduler;
import net.minecraft.world.tick.EmptyTickSchedulers;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

public class WrapperProtoChunk extends ProtoChunk {
	private WorldChunk wrapped;
	private boolean propagateToWrapped;
	public WrapperProtoChunk(WorldChunk wrapped, boolean propagateToWrapped) { throw new UnsupportedOperationException(); }
	public BlockEntity getBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public FluidState getFluidState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public ChunkSection getSection(int yIndex) { throw new UnsupportedOperationException(); }
	public BlockState setBlockState(BlockPos pos, BlockState state, int flags) { throw new UnsupportedOperationException(); }
	public void setBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public void addEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public void setStatus(ChunkStatus status) { throw new UnsupportedOperationException(); }
	public ChunkSection[] getSectionArray() { throw new UnsupportedOperationException(); }
	public void setHeightmap(Heightmap.Type type, long[] heightmap) { throw new UnsupportedOperationException(); }
	private Heightmap.Type transformHeightmapType(Heightmap.Type type) { throw new UnsupportedOperationException(); }
	public Heightmap getHeightmap(Heightmap.Type type) { throw new UnsupportedOperationException(); }
	public int sampleHeightmap(Heightmap.Type type, int x, int z) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	public ChunkPos getPos() { throw new UnsupportedOperationException(); }
	public StructureStart getStructureStart(Structure structure) { throw new UnsupportedOperationException(); }
	public void setStructureStart(Structure structure, StructureStart start) { throw new UnsupportedOperationException(); }
	public Map<Structure, StructureStart> getStructureStarts() { throw new UnsupportedOperationException(); }
	public void setStructureStarts(Map<Structure, StructureStart> structureStarts) { throw new UnsupportedOperationException(); }
	public LongSet getStructureReferences(Structure structure) { throw new UnsupportedOperationException(); }
	public void addStructureReference(Structure structure, long reference) { throw new UnsupportedOperationException(); }
	public Map<Structure, LongSet> getStructureReferences() { throw new UnsupportedOperationException(); }
	public void setStructureReferences(Map<Structure, LongSet> structureReferences) { throw new UnsupportedOperationException(); }
	public void markNeedsSaving() { throw new UnsupportedOperationException(); }
	public boolean isSerializable() { throw new UnsupportedOperationException(); }
	public boolean tryMarkSaved() { throw new UnsupportedOperationException(); }
	public boolean needsSaving() { throw new UnsupportedOperationException(); }
	public ChunkStatus getStatus() { throw new UnsupportedOperationException(); }
	public void removeBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void markBlockForPostProcessing(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void addPendingBlockEntityNbt(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public NbtCompound getBlockEntityNbt(BlockPos pos) { throw new UnsupportedOperationException(); }
	public NbtCompound getPackedBlockEntityNbt(BlockPos pos, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void forEachBlockMatchingPredicate(Predicate<BlockState> predicate, BiConsumer<BlockPos, BlockState> consumer) { throw new UnsupportedOperationException(); }
	public BasicTickScheduler<Block> getBlockTickScheduler() { throw new UnsupportedOperationException(); }
	public BasicTickScheduler<Fluid> getFluidTickScheduler() { throw new UnsupportedOperationException(); }
	public Chunk.TickSchedulers getTickSchedulers(long time) { throw new UnsupportedOperationException(); }
	public BlendingData getBlendingData() { throw new UnsupportedOperationException(); }
	public CarvingMask getCarvingMask() { throw new UnsupportedOperationException(); }
	public CarvingMask getOrCreateCarvingMask() { throw new UnsupportedOperationException(); }
	public WorldChunk getWrappedChunk() { throw new UnsupportedOperationException(); }
	public boolean isLightOn() { throw new UnsupportedOperationException(); }
	public void setLightOn(boolean lightOn) { throw new UnsupportedOperationException(); }
	public void populateBiomes(BiomeSupplier biomeSupplier, MultiNoiseUtil.MultiNoiseSampler sampler) { throw new UnsupportedOperationException(); }
	public void refreshSurfaceY() { throw new UnsupportedOperationException(); }
	public ChunkSkyLight getChunkSkyLight() { throw new UnsupportedOperationException(); }
	public WrapperProtoChunk() {}
}
