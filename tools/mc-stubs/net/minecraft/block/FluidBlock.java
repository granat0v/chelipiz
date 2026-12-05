package net.minecraft.block;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class FluidBlock extends Block implements FluidDrainable {
	private static Codec<FlowableFluid> FLUID_CODEC;
	public static MapCodec<FluidBlock> CODEC;
	public static IntProperty LEVEL;
	protected FlowableFluid fluid;
	private List<FluidState> statesByLevel;
	public static VoxelShape COLLISION_SHAPE;
	public static ImmutableList<Direction> FLOW_DIRECTIONS;
	public MapCodec<FluidBlock> getCodec() { throw new UnsupportedOperationException(); }
	public FluidBlock(FlowableFluid fluid, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean hasRandomTicks(BlockState state) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean isTransparent(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) { throw new UnsupportedOperationException(); }
	protected BlockRenderType getRenderType(BlockState state) { throw new UnsupportedOperationException(); }
	protected List<ItemStack> getDroppedStacks(BlockState state, LootWorldContext.Builder builder) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	private boolean receiveNeighborFluids(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private void playExtinguishSound(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public ItemStack tryDrainFluid(LivingEntity drainer, WorldAccess world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public Optional<SoundEvent> getBucketFillSound() { throw new UnsupportedOperationException(); }
	public FluidBlock() {}
}
