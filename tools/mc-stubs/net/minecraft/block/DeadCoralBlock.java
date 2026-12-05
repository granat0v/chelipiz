package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

public class DeadCoralBlock extends AbstractCoralBlock {
	public static MapCodec<DeadCoralBlock> CODEC;
	private static VoxelShape SHAPE;
	public MapCodec<DeadCoralBlock> getCodec() { throw new UnsupportedOperationException(); }
	public DeadCoralBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public DeadCoralBlock() {}
}
