package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;

public class VegetationPatchFeature extends Feature<VegetationPatchFeatureConfig> {
	public VegetationPatchFeature(Codec<VegetationPatchFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<VegetationPatchFeatureConfig> context) { throw new UnsupportedOperationException(); }
	protected Set<BlockPos> placeGroundAndGetPositions(StructureWorldAccess world, VegetationPatchFeatureConfig config, Random random, BlockPos pos, Predicate<BlockState> replaceable, int radiusX, int radiusZ) { throw new UnsupportedOperationException(); }
	protected void generateVegetation(FeatureContext<VegetationPatchFeatureConfig> context, StructureWorldAccess world, VegetationPatchFeatureConfig config, Random random, Set<BlockPos> positions, int radiusX, int radiusZ) { throw new UnsupportedOperationException(); }
	protected boolean generateVegetationFeature(StructureWorldAccess world, VegetationPatchFeatureConfig config, ChunkGenerator generator, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean placeGround(StructureWorldAccess world, VegetationPatchFeatureConfig config, Predicate<BlockState> replaceable, Random random, BlockPos.Mutable pos, int depth) { throw new UnsupportedOperationException(); }
	public VegetationPatchFeature() {}
}
