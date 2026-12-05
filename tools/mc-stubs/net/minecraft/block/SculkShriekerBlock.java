package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.SculkShriekerBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.Vibrations;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;

public class SculkShriekerBlock extends BlockWithEntity implements Waterloggable {
	public static MapCodec<SculkShriekerBlock> CODEC;
	public static BooleanProperty SHRIEKING;
	public static BooleanProperty WATERLOGGED;
	public static BooleanProperty CAN_SUMMON;
	private static VoxelShape SHAPE;
	public static double TOP;
	public MapCodec<SculkShriekerBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SculkShriekerBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCullingShape(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean hasSidedTransparency(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) { throw new UnsupportedOperationException(); }
	public <T extends BlockEntity>BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) { throw new UnsupportedOperationException(); }
	public SculkShriekerBlock() {}
}
