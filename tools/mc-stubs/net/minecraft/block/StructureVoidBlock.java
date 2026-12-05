package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

public class StructureVoidBlock extends Block {
	public static MapCodec<StructureVoidBlock> CODEC;
	private static VoxelShape SHAPE;
	public MapCodec<StructureVoidBlock> getCodec() { throw new UnsupportedOperationException(); }
	public StructureVoidBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected BlockRenderType getRenderType(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public StructureVoidBlock() {}
}
