package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;
import org.apache.commons.lang3.mutable.MutableInt;

public class FossilFeature extends Feature<FossilFeatureConfig> {
	private static int DEPTH_BELOW_SURFACE;
	private static int DEPTH_RANDOM_EXTRA;
	private static int MIN_Y_ABOVE_BOTTOM;
	private static int PLACE_FLAGS;
	public FossilFeature(Codec<FossilFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<FossilFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static int getEmptyCorners(StructureWorldAccess world, BlockBox box) { throw new UnsupportedOperationException(); }
	public FossilFeature() {}
}
