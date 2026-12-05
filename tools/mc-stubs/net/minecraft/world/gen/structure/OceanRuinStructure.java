package net.minecraft.world.gen.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.structure.OceanRuinGenerator;
import net.minecraft.structure.StructurePiecesCollector;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import java.util.Optional;

public class OceanRuinStructure extends Structure {
	public static MapCodec<OceanRuinStructure> CODEC;
	public OceanRuinStructure.BiomeTemperature biomeTemperature;
	public float largeProbability;
	public float clusterProbability;
	public OceanRuinStructure(Structure.Config config, OceanRuinStructure.BiomeTemperature biomeTemperature, float largeProbability, float clusterProbability) { throw new UnsupportedOperationException(); }
	public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) { throw new UnsupportedOperationException(); }
	private void addPieces(StructurePiecesCollector collector, Structure.Context context) { throw new UnsupportedOperationException(); }
	public StructureType<?> getType() { throw new UnsupportedOperationException(); }
	public enum BiomeTemperature implements StringIdentifiable {
		WARM, COLD;
		BiomeTemperature() {}
		public static Codec<OceanRuinStructure.BiomeTemperature> CODEC;
		public static Codec<OceanRuinStructure.BiomeTemperature> ENUM_NAME_CODEC;
		private String name;
		BiomeTemperature(String name) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public OceanRuinStructure() {}
}
