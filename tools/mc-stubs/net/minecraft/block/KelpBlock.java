package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;

public class KelpBlock extends AbstractPlantStemBlock implements FluidFillable {
	public static MapCodec<KelpBlock> CODEC;
	private static double GROWTH_CHANCE;
	private static VoxelShape SHAPE;
	public MapCodec<KelpBlock> getCodec() { throw new UnsupportedOperationException(); }
	public KelpBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean chooseStemState(BlockState state) { throw new UnsupportedOperationException(); }
	protected Block getPlant() { throw new UnsupportedOperationException(); }
	protected boolean canAttachTo(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canFillWithFluid(LivingEntity filler, BlockView world, BlockPos pos, BlockState state, Fluid fluid) { throw new UnsupportedOperationException(); }
	public boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) { throw new UnsupportedOperationException(); }
	protected int getGrowthLength(Random random) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	public KelpBlock() {}
}
