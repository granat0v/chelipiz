package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ChunkSectionCache;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.BitSet;
import java.util.function.Function;

public class OreFeature extends Feature<OreFeatureConfig> {
	private static int Y_RANDOM_RANGE;
	private static int Y_RANDOM_OFFSET;
	public OreFeature(Codec<OreFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<OreFeatureConfig> context) { throw new UnsupportedOperationException(); }
	protected boolean generateVeinPart(StructureWorldAccess world, Random random, OreFeatureConfig config, double startX, double endX, double startZ, double endZ, double startY, double endY, int x, int y, int z, int horizontalSize, int verticalSize) { throw new UnsupportedOperationException(); }
	public static boolean shouldPlace(BlockState state, Function<BlockPos, BlockState> posToState, Random random, OreFeatureConfig config, OreFeatureConfig.Target target, BlockPos.Mutable pos) { throw new UnsupportedOperationException(); }
	protected static boolean shouldNotDiscard(Random random, float chance) { throw new UnsupportedOperationException(); }
	public OreFeature() {}
}
