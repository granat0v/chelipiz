package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public class TransparentBlock extends TranslucentBlock {
	public static MapCodec<TransparentBlock> CODEC;
	public TransparentBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected MapCodec<? extends TransparentBlock> getCodec() { throw new UnsupportedOperationException(); }
	protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean isTransparent(BlockState state) { throw new UnsupportedOperationException(); }
	public TransparentBlock() {}
}
