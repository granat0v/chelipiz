package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.floatprovider.FloatProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.CaveSurface;
import net.minecraft.world.gen.feature.util.DripstoneHelper;
import net.minecraft.world.gen.feature.util.FeatureContext;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class LargeDripstoneFeature extends Feature<LargeDripstoneFeatureConfig> {
	private static int MIN_CAVE_HEIGHT;
	public LargeDripstoneFeature(Codec<LargeDripstoneFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<LargeDripstoneFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static DripstoneGenerator createGenerator(BlockPos pos, boolean isStalagmite, Random random, int scale, FloatProvider bluntness, FloatProvider heightScale) { throw new UnsupportedOperationException(); }
	private void testGeneration(StructureWorldAccess world, BlockPos pos, CaveSurface.Bounded surface, WindModifier wind) { throw new UnsupportedOperationException(); }
	static final class DripstoneGenerator {
		private BlockPos pos;
		private boolean isStalagmite;
		private int scale;
		private double bluntness;
		private double heightScale;
		public DripstoneGenerator(BlockPos pos, boolean isStalagmite, int scale, double bluntness, double heightScale) { throw new UnsupportedOperationException(); }
		private int getBaseScale() { throw new UnsupportedOperationException(); }
		private int getBottomY() { throw new UnsupportedOperationException(); }
		private int getTopY() { throw new UnsupportedOperationException(); }
		boolean canGenerate(StructureWorldAccess world, WindModifier wind) { throw new UnsupportedOperationException(); }
		private int scale(float height) { throw new UnsupportedOperationException(); }
		void generate(StructureWorldAccess world, Random random, WindModifier wind) { throw new UnsupportedOperationException(); }
		boolean generateWind(LargeDripstoneFeatureConfig config) { throw new UnsupportedOperationException(); }
		public DripstoneGenerator() {}
	}
	static final class WindModifier {
		private int baseY;
		private Vec3d wind;
		public WindModifier(int baseY, Random random, FloatProvider windProvider) { throw new UnsupportedOperationException(); }
		public WindModifier() { throw new UnsupportedOperationException(); }
		static WindModifier create() { throw new UnsupportedOperationException(); }
		BlockPos modify(BlockPos pos) { throw new UnsupportedOperationException(); }
	}
	public LargeDripstoneFeature() {}
}
