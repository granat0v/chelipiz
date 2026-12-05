package net.minecraft.world.gen.structure;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.RuinedPortalStructurePiece;
import net.minecraft.structure.StructurePiecesCollector;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.chunk.VerticalBlockSample;
import net.minecraft.world.gen.noise.NoiseConfig;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RuinedPortalStructure extends Structure {
	private static String[] COMMON_PORTAL_STRUCTURE_IDS;
	private static String[] RARE_PORTAL_STRUCTURE_IDS;
	private static float RARE_PORTAL_CHANCE;
	private static int MIN_BLOCKS_ABOVE_WORLD_BOTTOM;
	private List<RuinedPortalStructure.Setup> setups;
	public static MapCodec<RuinedPortalStructure> CODEC;
	public RuinedPortalStructure(Structure.Config config, List<RuinedPortalStructure.Setup> setups) { throw new UnsupportedOperationException(); }
	public RuinedPortalStructure(Structure.Config config, RuinedPortalStructure.Setup setup) { throw new UnsupportedOperationException(); }
	public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) { throw new UnsupportedOperationException(); }
	private RuinedPortalStructure.Setup pickWeightedSetup(ChunkRandom random) { throw new UnsupportedOperationException(); }
	private static boolean shouldPlaceAirPocket(ChunkRandom random, float probability) { throw new UnsupportedOperationException(); }
	private static boolean isColdAt(BlockPos pos, RegistryEntry<Biome> biome, int seaLevel) { throw new UnsupportedOperationException(); }
	private static int getFloorHeight(Random random, ChunkGenerator chunkGenerator, RuinedPortalStructurePiece.VerticalPlacement verticalPlacement, boolean airPocket, int height, int blockCountY, BlockBox box, HeightLimitView world, NoiseConfig noiseConfig) { throw new UnsupportedOperationException(); }
	private static int choosePlacementHeight(Random random, int min, int max) { throw new UnsupportedOperationException(); }
	public StructureType<?> getType() { throw new UnsupportedOperationException(); }
	public record Setup(RuinedPortalStructurePiece.VerticalPlacement placement, float airPocketProbability, float mossiness, boolean overgrown, boolean vines, boolean canBeCold, boolean replaceWithBlackstone, float weight) {
		public static Codec<RuinedPortalStructure.Setup> CODEC;
	}
	public RuinedPortalStructure() {}
}
