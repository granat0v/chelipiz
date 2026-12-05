package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;

public class BarrierBlock extends Block implements Waterloggable {
	public static MapCodec<BarrierBlock> CODEC;
	public static BooleanProperty WATERLOGGED;
	public MapCodec<BarrierBlock> getCodec() { throw new UnsupportedOperationException(); }
	public BarrierBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean isTransparent(BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockRenderType getRenderType(BlockState state) { throw new UnsupportedOperationException(); }
	protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public ItemStack tryDrainFluid(LivingEntity drainer, WorldAccess world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canFillWithFluid(LivingEntity filler, BlockView world, BlockPos pos, BlockState state, Fluid fluid) { throw new UnsupportedOperationException(); }
	public BarrierBlock() {}
}
