package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.RedstoneView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.block.OrientationHelper;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.tick.TickPriority;
import org.jspecify.annotations.Nullable;

public abstract class AbstractRedstoneGateBlock extends HorizontalFacingBlock {
	public static BooleanProperty POWERED;
	private static VoxelShape SHAPE;
	public AbstractRedstoneGateBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends AbstractRedstoneGateBlock> getCodec();
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAbove(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	protected void updatePowered(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isLocked(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean hasPower(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected int getPower(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected int getMaxInputLevelSides(RedstoneView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean emitsRedstonePower(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	protected void updateTarget(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean getSideInputFromGatesOnly() { throw new UnsupportedOperationException(); }
	protected int getOutputLevel(BlockView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static boolean isRedstoneGate(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isTargetNotAligned(BlockView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected abstract int getUpdateDelayInternal(BlockState state);
	public AbstractRedstoneGateBlock() {}
}
