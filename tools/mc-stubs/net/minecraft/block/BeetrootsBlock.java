package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class BeetrootsBlock extends CropBlock {
	public static MapCodec<BeetrootsBlock> CODEC;
	public static int BEETROOTS_MAX_AGE;
	public static IntProperty AGE;
	private static int GROWTH_SKIP_CHANCE;
	private static VoxelShape[] SHAPES_BY_AGE;
	public MapCodec<BeetrootsBlock> getCodec() { throw new UnsupportedOperationException(); }
	public BeetrootsBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected IntProperty getAgeProperty() { throw new UnsupportedOperationException(); }
	public int getMaxAge() { throw new UnsupportedOperationException(); }
	protected ItemConvertible getSeedsItem() { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected int getGrowthAmount(World world) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public BeetrootsBlock() {}
}
