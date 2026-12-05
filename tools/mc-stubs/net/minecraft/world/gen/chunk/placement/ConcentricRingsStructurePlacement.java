package net.minecraft.world.gen.chunk.placement;

import com.mojang.datafixers.Products.P4;
import com.mojang.datafixers.Products.P5;
import com.mojang.datafixers.Products.P9;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.biome.Biome;
import java.util.List;
import java.util.Optional;

public class ConcentricRingsStructurePlacement extends StructurePlacement {
	public static MapCodec<ConcentricRingsStructurePlacement> CODEC;
	private int distance;
	private int spread;
	private int count;
	private RegistryEntryList<Biome> preferredBiomes;
	private static P9<Mu<ConcentricRingsStructurePlacement>, Vec3i, FrequencyReductionMethod, Float, Integer, Optional<ExclusionZone>, Integer, Integer, Integer, RegistryEntryList<Biome>> buildConcentricRingsCodec(Instance<ConcentricRingsStructurePlacement> instance) { throw new UnsupportedOperationException(); }
	public ConcentricRingsStructurePlacement(Vec3i locateOffset, FrequencyReductionMethod frequencyReductionMethod, float frequency, int salt, Optional<ExclusionZone> exclusionZone, int distance, int spread, int structureCount, RegistryEntryList<Biome> preferredBiomes) { throw new UnsupportedOperationException(); }
	public ConcentricRingsStructurePlacement(int distance, int spread, int structureCount, RegistryEntryList<Biome> preferredBiomes) { throw new UnsupportedOperationException(); }
	public int getDistance() { throw new UnsupportedOperationException(); }
	public int getSpread() { throw new UnsupportedOperationException(); }
	public int getCount() { throw new UnsupportedOperationException(); }
	public RegistryEntryList<Biome> getPreferredBiomes() { throw new UnsupportedOperationException(); }
	protected boolean isStartChunk(StructurePlacementCalculator calculator, int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public StructurePlacementType<?> getType() { throw new UnsupportedOperationException(); }
	public ConcentricRingsStructurePlacement() {}
}
