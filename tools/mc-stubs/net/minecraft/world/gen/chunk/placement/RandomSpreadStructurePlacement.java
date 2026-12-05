package net.minecraft.world.gen.chunk.placement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import java.util.Optional;

public class RandomSpreadStructurePlacement extends StructurePlacement {
	public static MapCodec<RandomSpreadStructurePlacement> CODEC;
	private int spacing;
	private int separation;
	private SpreadType spreadType;
	private static DataResult<RandomSpreadStructurePlacement> validate(RandomSpreadStructurePlacement placement) { throw new UnsupportedOperationException(); }
	public RandomSpreadStructurePlacement(Vec3i locateOffset, FrequencyReductionMethod frequencyReductionMethod, float frequency, int salt, Optional<ExclusionZone> exclusionZone, int spacing, int separation, SpreadType spreadType) { throw new UnsupportedOperationException(); }
	public RandomSpreadStructurePlacement(int spacing, int separation, SpreadType spreadType, int salt) { throw new UnsupportedOperationException(); }
	public int getSpacing() { throw new UnsupportedOperationException(); }
	public int getSeparation() { throw new UnsupportedOperationException(); }
	public SpreadType getSpreadType() { throw new UnsupportedOperationException(); }
	public ChunkPos getStartChunk(long seed, int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	protected boolean isStartChunk(StructurePlacementCalculator calculator, int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public StructurePlacementType<?> getType() { throw new UnsupportedOperationException(); }
	public RandomSpreadStructurePlacement() {}
}
