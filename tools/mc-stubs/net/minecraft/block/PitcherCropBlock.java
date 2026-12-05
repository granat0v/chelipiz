package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.function.Function;

public class PitcherCropBlock extends TallPlantBlock implements Fertilizable {
	public static MapCodec<PitcherCropBlock> CODEC;
	public static int MAX_AGE;
	public static IntProperty AGE;
	public static EnumProperty<DoubleBlockHalf> HALF;
	private static int FULL_GROWN_AGE;
	private static int LOWER_HALF_MIN_AGE;
	private static VoxelShape AGE_0_SHAPE;
	private static VoxelShape LOWER_COLLISION_SHAPE;
	private Function<BlockState, VoxelShape> shapeFunction;
	public MapCodec<PitcherCropBlock> getCodec() { throw new UnsupportedOperationException(); }
	public PitcherCropBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private Function<BlockState, VoxelShape> createShapeFunction() { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	public boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	public boolean canReplace(BlockState state, ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public boolean hasRandomTicks(BlockState state) { throw new UnsupportedOperationException(); }
	public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private void tryGrow(ServerWorld world, BlockState state, BlockPos pos, int amount) { throw new UnsupportedOperationException(); }
	private static boolean canGrowAt(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean canPlaceAt(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isLowerHalf(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean isDoubleTallAtAge(int age) { throw new UnsupportedOperationException(); }
	private boolean canGrow(WorldView world, BlockPos pos, BlockState state, int age) { throw new UnsupportedOperationException(); }
	private boolean isFullyGrown(BlockState state) { throw new UnsupportedOperationException(); }
	private PitcherCropBlock.LowerHalfContext getLowerHalfContext(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	record LowerHalfContext(BlockPos pos, BlockState state) {
	}
	public PitcherCropBlock() {}
}
