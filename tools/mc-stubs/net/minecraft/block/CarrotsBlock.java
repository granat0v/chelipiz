package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

public class CarrotsBlock extends CropBlock {
	public static MapCodec<CarrotsBlock> CODEC;
	private static VoxelShape[] SHAPES_BY_AGE;
	public MapCodec<CarrotsBlock> getCodec() { throw new UnsupportedOperationException(); }
	public CarrotsBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected ItemConvertible getSeedsItem() { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public CarrotsBlock() {}
}
