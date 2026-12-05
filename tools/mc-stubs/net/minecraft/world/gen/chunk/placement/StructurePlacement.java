package net.minecraft.world.gen.chunk.placement;

import com.mojang.datafixers.Products.P5;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.StructureSet;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import java.util.Optional;

public abstract class StructurePlacement {
	public static Codec<StructurePlacement> TYPE_CODEC;
	private static int ARBITRARY_SALT;
	private Vec3i locateOffset;
	private FrequencyReductionMethod frequencyReductionMethod;
	private float frequency;
	private int salt;
	private Optional<ExclusionZone> exclusionZone;
	protected static <S extends StructurePlacement>P5<Mu<S>, Vec3i, FrequencyReductionMethod, Float, Integer, Optional<ExclusionZone>> buildCodec(Instance<S> instance) { throw new UnsupportedOperationException(); }
	public StructurePlacement(Vec3i locateOffset, FrequencyReductionMethod frequencyReductionMethod, float frequency, int salt, Optional<ExclusionZone> exclusionZone) { throw new UnsupportedOperationException(); }
	protected Vec3i getLocateOffset() { throw new UnsupportedOperationException(); }
	protected FrequencyReductionMethod getFrequencyReductionMethod() { throw new UnsupportedOperationException(); }
	protected float getFrequency() { throw new UnsupportedOperationException(); }
	protected int getSalt() { throw new UnsupportedOperationException(); }
	protected Optional<ExclusionZone> getExclusionZone() { throw new UnsupportedOperationException(); }
	public boolean shouldGenerate(StructurePlacementCalculator calculator, int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public boolean applyFrequencyReduction(int chunkX, int chunkZ, long seed) { throw new UnsupportedOperationException(); }
	public boolean applyExclusionZone(StructurePlacementCalculator calculator, int centerChunkX, int centerChunkZ) { throw new UnsupportedOperationException(); }
	protected abstract boolean isStartChunk(StructurePlacementCalculator calculator, int chunkX, int chunkZ);
	public BlockPos getLocatePos(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public abstract StructurePlacementType<?> getType();
	private static boolean defaultShouldGenerate(long seed, int salt, int chunkX, int chunkZ, float frequency) { throw new UnsupportedOperationException(); }
	private static boolean legacyType3ShouldGenerate(long seed, int salt, int chunkX, int chunkZ, float frequency) { throw new UnsupportedOperationException(); }
	private static boolean legacyType2ShouldGenerate(long seed, int salt, int chunkX, int chunkZ, float frequency) { throw new UnsupportedOperationException(); }
	private static boolean legacyType1ShouldGenerate(long seed, int salt, int chunkX, int chunkZ, float frequency) { throw new UnsupportedOperationException(); }
	public record ExclusionZone(RegistryEntry<StructureSet> otherSet, int chunkCount) {
		public static Codec<ExclusionZone> CODEC;
		boolean shouldExclude(StructurePlacementCalculator calculator, int centerChunkX, int centerChunkZ) { throw new UnsupportedOperationException(); }
	}
	public enum FrequencyReductionMethod implements StringIdentifiable {
		DEFAULT, LEGACY_TYPE_1, LEGACY_TYPE_2, LEGACY_TYPE_3;
		FrequencyReductionMethod() {}
		public static Codec<FrequencyReductionMethod> CODEC;
		private String name;
		private GenerationPredicate generationPredicate;
		FrequencyReductionMethod(String name, GenerationPredicate generationPredicate) { throw new UnsupportedOperationException(); }
		public boolean shouldGenerate(long seed, int salt, int chunkX, int chunkZ, float chance) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public interface GenerationPredicate {
		boolean shouldGenerate(long seed, int salt, int chunkX, int chunkZ, float chance);
	}
	public StructurePlacement() {}
}
