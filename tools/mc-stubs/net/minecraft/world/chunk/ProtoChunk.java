package net.minecraft.world.chunk;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.shorts.ShortList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.structure.StructureStart;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.light.ChunkLightProvider;
import net.minecraft.world.chunk.light.LightingProvider;
import net.minecraft.world.gen.carver.CarvingMask;
import net.minecraft.world.gen.chunk.BlendingData;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.tick.BasicTickScheduler;
import net.minecraft.world.tick.ChunkTickScheduler;
import net.minecraft.world.tick.SimpleTickScheduler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

public class ProtoChunk extends Chunk {
	private static Logger LOGGER;
	private LightingProvider lightingProvider;
	private ChunkStatus status;
	private List<NbtCompound> entities;
	private CarvingMask carvingMask;
	private BelowZeroRetrogen belowZeroRetrogen;
	private SimpleTickScheduler<Block> blockTickScheduler;
	private SimpleTickScheduler<Fluid> fluidTickScheduler;
	public ProtoChunk(ChunkPos pos, UpgradeData upgradeData, HeightLimitView world, PalettesFactory palettesFactory, BlendingData blendingData) { throw new UnsupportedOperationException(); }
	public ProtoChunk(ChunkPos pos, UpgradeData upgradeData, ChunkSection [] sections, SimpleTickScheduler<Block> blockTickScheduler, SimpleTickScheduler<Fluid> fluidTickScheduler, HeightLimitView world, PalettesFactory palettesFactory, BlendingData blendingData) { throw new UnsupportedOperationException(); }
	public BasicTickScheduler<Block> getBlockTickScheduler() { throw new UnsupportedOperationException(); }
	public BasicTickScheduler<Fluid> getFluidTickScheduler() { throw new UnsupportedOperationException(); }
	public Chunk.TickSchedulers getTickSchedulers(long time) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public FluidState getFluidState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockState setBlockState(BlockPos pos, BlockState state, int flags) { throw new UnsupportedOperationException(); }
	public void setBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public BlockEntity getBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public Map<BlockPos, BlockEntity> getBlockEntities() { throw new UnsupportedOperationException(); }
	public void addEntity(NbtCompound entityNbt) { throw new UnsupportedOperationException(); }
	public void addEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public void setStructureStart(Structure structure, StructureStart start) { throw new UnsupportedOperationException(); }
	public List<NbtCompound> getEntities() { throw new UnsupportedOperationException(); }
	public ChunkStatus getStatus() { throw new UnsupportedOperationException(); }
	public void setStatus(ChunkStatus status) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	public static short getPackedSectionRelative(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static BlockPos joinBlockPos(short sectionRel, int sectionY, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void markBlockForPostProcessing(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void markBlocksForPostProcessing(ShortList packedPositions, int index) { throw new UnsupportedOperationException(); }
	public Map<BlockPos, NbtCompound> getBlockEntityNbts() { throw new UnsupportedOperationException(); }
	public NbtCompound getPackedBlockEntityNbt(BlockPos pos, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void removeBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public CarvingMask getCarvingMask() { throw new UnsupportedOperationException(); }
	public CarvingMask getOrCreateCarvingMask() { throw new UnsupportedOperationException(); }
	public void setCarvingMask(CarvingMask carvingMask) { throw new UnsupportedOperationException(); }
	public void setLightingProvider(LightingProvider lightingProvider) { throw new UnsupportedOperationException(); }
	public void setBelowZeroRetrogen(BelowZeroRetrogen belowZeroRetrogen) { throw new UnsupportedOperationException(); }
	public BelowZeroRetrogen getBelowZeroRetrogen() { throw new UnsupportedOperationException(); }
	private static <T>ChunkTickScheduler<T> createProtoTickScheduler(SimpleTickScheduler<T> tickScheduler) { throw new UnsupportedOperationException(); }
	public ChunkTickScheduler<Block> getBlockProtoTickScheduler() { throw new UnsupportedOperationException(); }
	public ChunkTickScheduler<Fluid> getFluidProtoTickScheduler() { throw new UnsupportedOperationException(); }
	public HeightLimitView getHeightLimitView() { throw new UnsupportedOperationException(); }
	public ProtoChunk() {}
}
