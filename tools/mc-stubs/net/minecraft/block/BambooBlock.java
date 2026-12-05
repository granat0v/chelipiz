package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.enums.BambooLeaves;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;

public class BambooBlock extends Block implements Fertilizable {
	public static MapCodec<BambooBlock> CODEC;
	private static VoxelShape SMALL_LEAVES_SHAPE;
	private static VoxelShape LARGE_LEAVES_SHAPE;
	private static VoxelShape NO_LEAVES_SHAPE;
	private static int MIN_GROWTH_LIGHT;
	private static int GROWTH_RANDOM_BOUND;
	private static int MATURE_STAGE_HEIGHT_THRESHOLD;
	private static float MATURE_STAGE_CHANCE;
	public static IntProperty AGE;
	public static EnumProperty<BambooLeaves> LEAVES;
	public static IntProperty STAGE;
	public static int MAX_BAMBOO_HEIGHT;
	public static int AGE_YOUNG;
	public static int AGE_MATURE;
	public static int STAGE_GROWING;
	public static int STAGE_MATURE;
	public MapCodec<BambooBlock> getCodec() { throw new UnsupportedOperationException(); }
	public BambooBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected boolean isTransparent(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean isShapeFullCube(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean hasRandomTicks(BlockState state) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void updateLeaves(BlockState state, World world, BlockPos pos, Random random, int height) { throw new UnsupportedOperationException(); }
	protected int countBambooAbove(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected int countBambooBelow(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BambooBlock() {}
}
