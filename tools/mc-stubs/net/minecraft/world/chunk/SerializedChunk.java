package net.minecraft.world.chunk;

import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.shorts.ShortArrayList;
import it.unimi.dsi.fastutil.shorts.ShortList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.fluid.Fluid;
import net.minecraft.nbt.*;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.NbtReadView;
import net.minecraft.structure.StructureContext;
import net.minecraft.structure.StructureStart;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Identifier;
import net.minecraft.util.Nullables;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.LightType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.light.LightingProvider;
import net.minecraft.world.gen.carver.CarvingMask;
import net.minecraft.world.gen.chunk.BlendingData;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.storage.StorageKey;
import net.minecraft.world.tick.ChunkTickScheduler;
import net.minecraft.world.tick.SimpleTickScheduler;
import net.minecraft.world.tick.Tick;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.Map.Entry;

public record SerializedChunk(PalettesFactory containerFactory, ChunkPos chunkPos, int minSectionY, long lastUpdateTime, long inhabitedTime, ChunkStatus chunkStatus, BlendingData.Serialized blendingData, BelowZeroRetrogen belowZeroRetrogen, UpgradeData upgradeData, long carvingMask, Map<Heightmap.Type, long[]> heightmaps, Chunk.TickSchedulers packedTicks, ShortList postProcessingSections, boolean lightCorrect, List<SerializedChunk.SectionData> sectionData, List<NbtCompound> entities, List<NbtCompound> blockEntities, NbtCompound structureData) {
	private static Codec<List<Tick<Block>>> BLOCK_TICKS_CODEC;
	private static Codec<List<Tick<Fluid>>> FLUID_TICKS_CODEC;
	private static Logger LOGGER;
	private static String UPGRADE_DATA_KEY;
	private static String BLOCK_TICKS;
	private static String FLUID_TICKS;
	public static String X_POS_KEY;
	public static String Z_POS_KEY;
	public static String HEIGHTMAPS_KEY;
	public static String IS_LIGHT_ON_KEY;
	public static String SECTIONS_KEY;
	public static String BLOCK_LIGHT_KEY;
	public static String SKY_LIGHT_KEY;
	public static SerializedChunk fromNbt(HeightLimitView world, PalettesFactory palettesFactory, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public ProtoChunk convert(ServerWorld world, PointOfInterestStorage poiStorage, StorageKey key, ChunkPos expectedPos) { throw new UnsupportedOperationException(); }
	private static void logRecoverableError(ChunkPos chunkPos, int sectionY, String message) { throw new UnsupportedOperationException(); }
	public static SerializedChunk fromChunk(ServerWorld world, Chunk chunk) { throw new UnsupportedOperationException(); }
	public NbtCompound serialize() { throw new UnsupportedOperationException(); }
	private static void serializeTicks(NbtCompound nbt, Chunk.TickSchedulers schedulers) { throw new UnsupportedOperationException(); }
	public static ChunkStatus getChunkStatus(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private static WorldChunk.EntityLoader getEntityLoadingCallback(ServerWorld world, List<NbtCompound> entities, List<NbtCompound> blockEntities) { throw new UnsupportedOperationException(); }
	private static NbtCompound writeStructures(StructureContext context, ChunkPos pos, Map<Structure, StructureStart> starts, Map<Structure, LongSet> references) { throw new UnsupportedOperationException(); }
	private static Map<Structure, StructureStart> readStructureStarts(StructureContext context, NbtCompound nbt, long worldSeed) { throw new UnsupportedOperationException(); }
	private static Map<Structure, LongSet> readStructureReferences(DynamicRegistryManager registryManager, ChunkPos pos, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private static NbtList toNbt(ShortList[] lists) { throw new UnsupportedOperationException(); }
	public static class ChunkLoadingException extends NbtException {
		public ChunkLoadingException(String string) { throw new UnsupportedOperationException(); }
		public ChunkLoadingException() {}
	}
	public record SectionData(int y, ChunkSection chunkSection, ChunkNibbleArray blockLight, ChunkNibbleArray skyLight) {
	}
}
