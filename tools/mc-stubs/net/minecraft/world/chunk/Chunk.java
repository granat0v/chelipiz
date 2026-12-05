package net.minecraft.world.chunk;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.shorts.ShortArrayList;
import it.unimi.dsi.fastutil.shorts.ShortList;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.Fluid;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.StructureStart;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureHolder;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.GenerationSettings;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.biome.source.BiomeSupplier;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import net.minecraft.world.chunk.light.ChunkSkyLight;
import net.minecraft.world.chunk.light.LightSourceView;
import net.minecraft.world.event.listener.GameEventDispatcher;
import net.minecraft.world.gen.chunk.BlendingData;
import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.tick.BasicTickScheduler;
import net.minecraft.world.tick.Tick;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public abstract class Chunk implements BiomeAccess.Storage, LightSourceView, StructureHolder, AttachmentTarget {
	public static int MISSING_SECTION;
	private static Logger LOGGER;
	private static LongSet EMPTY_STRUCTURE_REFERENCES;
	protected ShortList[] postProcessingLists;
	private boolean needsSaving;
	private boolean lightOn;
	protected ChunkPos pos;
	private long inhabitedTime;
	private GenerationSettings generationSettings;
	protected ChunkNoiseSampler chunkNoiseSampler;
	protected UpgradeData upgradeData;
	protected BlendingData blendingData;
	protected Map<Heightmap.Type, Heightmap> heightmaps;
	protected ChunkSkyLight chunkSkyLight;
	private Map<Structure, StructureStart> structureStarts;
	private Map<Structure, LongSet> structureReferences;
	protected Map<BlockPos, NbtCompound> blockEntityNbts;
	protected Map<BlockPos, BlockEntity> blockEntities;
	protected HeightLimitView heightLimitView;
	protected ChunkSection[] sectionArray;
	public Chunk(ChunkPos pos, UpgradeData upgradeData, HeightLimitView heightLimitView, PalettesFactory palettesFactory, long inhabitedTime, ChunkSection [] sectionArray, BlendingData blendingData) { throw new UnsupportedOperationException(); }
	private static void fillSectionArray(PalettesFactory palettesFactory, ChunkSection[] sections) { throw new UnsupportedOperationException(); }
	public GameEventDispatcher getGameEventDispatcher(int ySectionCoord) { throw new UnsupportedOperationException(); }
	public BlockState setBlockState(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public abstract BlockState setBlockState(BlockPos pos, BlockState state, int flags);
	public abstract void setBlockEntity(BlockEntity blockEntity);
	public abstract void addEntity(Entity entity);
	public int getHighestNonEmptySection() { throw new UnsupportedOperationException(); }
	public int getHighestNonEmptySectionYOffset() { throw new UnsupportedOperationException(); }
	public Set<BlockPos> getBlockEntityPositions() { throw new UnsupportedOperationException(); }
	public ChunkSection[] getSectionArray() { throw new UnsupportedOperationException(); }
	public ChunkSection getSection(int yIndex) { throw new UnsupportedOperationException(); }
	public Collection<Entry<Heightmap.Type, Heightmap>> getHeightmaps() { throw new UnsupportedOperationException(); }
	public void setHeightmap(Heightmap.Type type, long[] heightmap) { throw new UnsupportedOperationException(); }
	public Heightmap getHeightmap(Heightmap.Type type) { throw new UnsupportedOperationException(); }
	public boolean hasHeightmap(Heightmap.Type type) { throw new UnsupportedOperationException(); }
	public int sampleHeightmap(Heightmap.Type type, int x, int z) { throw new UnsupportedOperationException(); }
	public ChunkPos getPos() { throw new UnsupportedOperationException(); }
	public StructureStart getStructureStart(Structure structure) { throw new UnsupportedOperationException(); }
	public void setStructureStart(Structure structure, StructureStart start) { throw new UnsupportedOperationException(); }
	public Map<Structure, StructureStart> getStructureStarts() { throw new UnsupportedOperationException(); }
	public void setStructureStarts(Map<Structure, StructureStart> starts) { throw new UnsupportedOperationException(); }
	public LongSet getStructureReferences(Structure structure) { throw new UnsupportedOperationException(); }
	public void addStructureReference(Structure structure, long reference) { throw new UnsupportedOperationException(); }
	public Map<Structure, LongSet> getStructureReferences() { throw new UnsupportedOperationException(); }
	public void setStructureReferences(Map<Structure, LongSet> references) { throw new UnsupportedOperationException(); }
	public boolean areSectionsEmptyBetween(int lowerHeight, int upperHeight) { throw new UnsupportedOperationException(); }
	public void markNeedsSaving() { throw new UnsupportedOperationException(); }
	public boolean tryMarkSaved() { throw new UnsupportedOperationException(); }
	public boolean needsSaving() { throw new UnsupportedOperationException(); }
	public abstract ChunkStatus getStatus();
	public ChunkStatus getMaxStatus() { throw new UnsupportedOperationException(); }
	public abstract void removeBlockEntity(BlockPos pos);
	public void markBlockForPostProcessing(BlockPos pos) { throw new UnsupportedOperationException(); }
	public ShortList[] getPostProcessingLists() { throw new UnsupportedOperationException(); }
	public void markBlocksForPostProcessing(ShortList packedPositions, int index) { throw new UnsupportedOperationException(); }
	public void addPendingBlockEntityNbt(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public NbtCompound getBlockEntityNbt(BlockPos pos) { throw new UnsupportedOperationException(); }
	public abstract NbtCompound getPackedBlockEntityNbt(BlockPos pos, RegistryWrapper.WrapperLookup registries);
	public final void forEachLightSource(BiConsumer<BlockPos, BlockState> callback) { throw new UnsupportedOperationException(); }
	public void forEachBlockMatchingPredicate(Predicate<BlockState> predicate, BiConsumer<BlockPos, BlockState> consumer) { throw new UnsupportedOperationException(); }
	public abstract BasicTickScheduler<Block> getBlockTickScheduler();
	public abstract BasicTickScheduler<Fluid> getFluidTickScheduler();
	public boolean isSerializable() { throw new UnsupportedOperationException(); }
	public abstract Chunk.TickSchedulers getTickSchedulers(long time);
	public UpgradeData getUpgradeData() { throw new UnsupportedOperationException(); }
	public boolean usesOldNoise() { throw new UnsupportedOperationException(); }
	public BlendingData getBlendingData() { throw new UnsupportedOperationException(); }
	public long getInhabitedTime() { throw new UnsupportedOperationException(); }
	public void increaseInhabitedTime(long timeDelta) { throw new UnsupportedOperationException(); }
	public void setInhabitedTime(long inhabitedTime) { throw new UnsupportedOperationException(); }
	public static ShortList getList(ShortList[] lists, int index) { throw new UnsupportedOperationException(); }
	public boolean isLightOn() { throw new UnsupportedOperationException(); }
	public void setLightOn(boolean lightOn) { throw new UnsupportedOperationException(); }
	public int getBottomY() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public ChunkNoiseSampler getOrCreateChunkNoiseSampler(Function<Chunk, ChunkNoiseSampler> creator) { throw new UnsupportedOperationException(); }
	public GenerationSettings getOrCreateGenerationSettings(Supplier<GenerationSettings> creator) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	public void populateBiomes(BiomeSupplier biomeSupplier, MultiNoiseUtil.MultiNoiseSampler sampler) { throw new UnsupportedOperationException(); }
	public boolean hasStructureReferences() { throw new UnsupportedOperationException(); }
	public BelowZeroRetrogen getBelowZeroRetrogen() { throw new UnsupportedOperationException(); }
	public boolean hasBelowZeroRetrogen() { throw new UnsupportedOperationException(); }
	public HeightLimitView getHeightLimitView() { throw new UnsupportedOperationException(); }
	public void refreshSurfaceY() { throw new UnsupportedOperationException(); }
	public ChunkSkyLight getChunkSkyLight() { throw new UnsupportedOperationException(); }
	public static ErrorReporter.Context createErrorReporterContext(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public ErrorReporter.Context getErrorReporterContext() { throw new UnsupportedOperationException(); }
	record ErrorReporterContext(ChunkPos pos) implements ErrorReporter.Context {
		public String getName() { throw new UnsupportedOperationException(); }
	}
	public record TickSchedulers(List<Tick<Block>> blocks, List<Tick<Fluid>> fluids) {
	}
	public Chunk() {}
}
