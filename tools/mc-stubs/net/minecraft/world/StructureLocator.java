package net.minecraft.world;

import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.Long2BooleanMap;
import it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.NbtInt;
import net.minecraft.nbt.scanner.NbtScanQuery;
import net.minecraft.nbt.scanner.SelectiveNbtCollector;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerChunkLoadingManager;
import net.minecraft.structure.StructureStart;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.biome.source.BiomeSource;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.chunk.placement.StructurePlacement;
import net.minecraft.world.gen.noise.NoiseConfig;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.storage.NbtScannable;
import net.minecraft.world.storage.VersionedChunkStorage;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class StructureLocator {
	private static Logger LOGGER;
	private static int START_NOT_PRESENT_REFERENCE;
	private static int MIN_SCANNABLE_DATA_VERSION;
	private static String INVALID_STRUCTURE_ID;
	private NbtScannable chunkIoWorker;
	private DynamicRegistryManager registryManager;
	private StructureTemplateManager structureTemplateManager;
	private RegistryKey<World> worldKey;
	private ChunkGenerator chunkGenerator;
	private NoiseConfig noiseConfig;
	private HeightLimitView world;
	private BiomeSource biomeSource;
	private long seed;
	private DataFixer dataFixer;
	private Long2ObjectMap<Object2IntMap<Structure>> cachedStructuresByChunkPos;
	private Map<Structure, Long2BooleanMap> generationPossibilityByStructure;
	public StructureLocator(NbtScannable chunkIoWorker, DynamicRegistryManager registryManager, StructureTemplateManager structureTemplateManager, RegistryKey<World> worldKey, ChunkGenerator chunkGenerator, NoiseConfig noiseConfig, HeightLimitView world, BiomeSource biomeSource, long seed, DataFixer dataFixer) { throw new UnsupportedOperationException(); }
	public StructurePresence getStructurePresence(ChunkPos pos, Structure type, StructurePlacement placement, boolean skipReferencedStructures) { throw new UnsupportedOperationException(); }
	private boolean isGenerationPossible(ChunkPos pos, Structure structure) { throw new UnsupportedOperationException(); }
	private StructurePresence getStructurePresenceFromDisk(ChunkPos pos, Structure structure, boolean skipReferencedStructures, long packedPos) { throw new UnsupportedOperationException(); }
	private Object2IntMap<Structure> collectStructuresAndReferences(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private static Object2IntMap<Structure> normalizeMap(Object2IntMap<Structure> map) { throw new UnsupportedOperationException(); }
	private StructurePresence getStructurePresence(Object2IntMap<Structure> referencesByStructure, Structure structure, boolean skipReferencedStructures) { throw new UnsupportedOperationException(); }
	public void cache(ChunkPos pos, Map<Structure, StructureStart> structureStarts) { throw new UnsupportedOperationException(); }
	private void cache(long pos, Object2IntMap<Structure> referencesByStructure) { throw new UnsupportedOperationException(); }
	public void incrementReferences(ChunkPos pos, Structure structure) { throw new UnsupportedOperationException(); }
	public StructureLocator() {}
}
