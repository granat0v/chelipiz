package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.cauldron.CauldronBehavior;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Util;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public abstract class AbstractCauldronBlock extends Block {
	protected static int WALL_HEIGHT;
	private static VoxelShape RAYCAST_SHAPE;
	protected static VoxelShape OUTLINE_SHAPE;
	protected CauldronBehavior.CauldronBehaviorMap behaviorMap;
	public AbstractCauldronBlock(AbstractBlock.Settings settings, CauldronBehavior.CauldronBehaviorMap behaviorMap) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends AbstractCauldronBlock> getCodec();
	protected double getFluidHeight(BlockState state) { throw new UnsupportedOperationException(); }
	public abstract boolean isFull(BlockState state);
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getRaycastShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean hasComparatorOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean canBeFilledByDripstone(Fluid fluid) { throw new UnsupportedOperationException(); }
	protected void fillFromDripstone(BlockState state, World world, BlockPos pos, Fluid fluid) { throw new UnsupportedOperationException(); }
	public AbstractCauldronBlock() {}
}
