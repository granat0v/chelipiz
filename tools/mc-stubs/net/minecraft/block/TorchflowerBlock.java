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

public class TorchflowerBlock extends CropBlock {
	public static MapCodec<TorchflowerBlock> CODEC;
	public static int MAX_AGE;
	public static IntProperty AGE;
	private static VoxelShape[] SHAPES_BY_AGE;
	private static int FULLY_GROWN_AGE;
	public MapCodec<TorchflowerBlock> getCodec() { throw new UnsupportedOperationException(); }
	public TorchflowerBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected IntProperty getAgeProperty() { throw new UnsupportedOperationException(); }
	public int getMaxAge() { throw new UnsupportedOperationException(); }
	protected ItemConvertible getSeedsItem() { throw new UnsupportedOperationException(); }
	public BlockState withAge(int age) { throw new UnsupportedOperationException(); }
	public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected int getGrowthAmount(World world) { throw new UnsupportedOperationException(); }
	public TorchflowerBlock() {}
}
