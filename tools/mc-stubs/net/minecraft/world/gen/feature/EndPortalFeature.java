package net.minecraft.world.gen.feature;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.WallTorchBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class EndPortalFeature extends Feature<DefaultFeatureConfig> {
	public static int PORTAL_RADIUS;
	public static int PORTAL_HEIGHT;
	public static int TORCH_HEIGHT_OFFSET;
	public static float INNER_RADIUS;
	private static BlockPos ORIGIN;
	private boolean open;
	public static BlockPos offsetOrigin(BlockPos pos) { throw new UnsupportedOperationException(); }
	public EndPortalFeature(boolean open) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private void placeOrBreak(StructureWorldAccess world, BlockPos pos, Block block) { throw new UnsupportedOperationException(); }
	public EndPortalFeature() {}
}
