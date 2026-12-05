package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;

public class KelpPlantBlock extends AbstractPlantBlock implements FluidFillable {
	public static MapCodec<KelpPlantBlock> CODEC;
	public MapCodec<KelpPlantBlock> getCodec() { throw new UnsupportedOperationException(); }
	public KelpPlantBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected AbstractPlantStemBlock getStem() { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canAttachTo(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canFillWithFluid(LivingEntity filler, BlockView world, BlockPos pos, BlockState state, Fluid fluid) { throw new UnsupportedOperationException(); }
	public boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) { throw new UnsupportedOperationException(); }
	public KelpPlantBlock() {}
}
