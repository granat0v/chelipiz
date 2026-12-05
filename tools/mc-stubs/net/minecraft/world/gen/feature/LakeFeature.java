package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;

public class LakeFeature extends Feature<LakeFeature.Config> {
	private static BlockState CAVE_AIR;
	private static int LAKE_WIDTH;
	private static int LAKE_HEIGHT;
	private static int WATER_LEVEL;
	private static int MIN_Y_ABOVE_BOTTOM;
	private static int ORIGIN_DEPTH;
	private static int ELLIPSOID_COUNT_MIN;
	private static int ELLIPSOID_COUNT_EXTRA;
	public LakeFeature(Codec<LakeFeature.Config> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<LakeFeature.Config> context) { throw new UnsupportedOperationException(); }
	private boolean canReplace(BlockState state) { throw new UnsupportedOperationException(); }
	public record Config(BlockStateProvider fluid, BlockStateProvider barrier) implements FeatureConfig {
		public static Codec<LakeFeature.Config> CODEC;
	}
	public LakeFeature() {}
}
