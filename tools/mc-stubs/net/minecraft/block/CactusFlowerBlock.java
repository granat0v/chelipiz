package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

public class CactusFlowerBlock extends PlantBlock {
	public static MapCodec<CactusFlowerBlock> CODEC;
	private static VoxelShape SHAPE;
	public MapCodec<? extends CactusFlowerBlock> getCodec() { throw new UnsupportedOperationException(); }
	public CactusFlowerBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public CactusFlowerBlock() {}
}
