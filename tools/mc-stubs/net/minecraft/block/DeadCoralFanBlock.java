package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

public class DeadCoralFanBlock extends AbstractCoralBlock {
	public static MapCodec<DeadCoralFanBlock> CODEC;
	private static VoxelShape SHAPE;
	public MapCodec<? extends DeadCoralFanBlock> getCodec() { throw new UnsupportedOperationException(); }
	public DeadCoralFanBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public DeadCoralFanBlock() {}
}
