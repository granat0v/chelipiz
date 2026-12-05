package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;
import org.jspecify.annotations.Nullable;

public class ReplaceBlobsFeature extends Feature<ReplaceBlobsFeatureConfig> {
	public ReplaceBlobsFeature(Codec<ReplaceBlobsFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<ReplaceBlobsFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static BlockPos moveDownToTarget(WorldAccess world, BlockPos.Mutable mutablePos, Block target) { throw new UnsupportedOperationException(); }
	public ReplaceBlobsFeature() {}
}
