package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class EndPlatformFeature extends Feature<DefaultFeatureConfig> {
	public EndPlatformFeature(Codec<DefaultFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) { throw new UnsupportedOperationException(); }
	public static void generate(ServerWorldAccess world, BlockPos pos, boolean breakBlocks) { throw new UnsupportedOperationException(); }
	public EndPlatformFeature() {}
}
