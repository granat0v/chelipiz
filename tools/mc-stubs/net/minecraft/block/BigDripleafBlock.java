package net.minecraft.block;

import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.block.enums.Tilt;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Util;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.*;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.function.Function;

public class BigDripleafBlock extends HorizontalFacingBlock implements Fertilizable, Waterloggable {
	public static MapCodec<BigDripleafBlock> CODEC;
	private static BooleanProperty WATERLOGGED;
	private static EnumProperty<Tilt> TILT;
	private static int NO_TILT_DELAY;
	private static int UNSTABLE_TILT_DELAY;
	private static int LEAF_SHAPE_MIN_HEIGHT;
	private static int LEAF_SHAPE_MAX_HEIGHT;
	private static Object2IntMap<Tilt> NEXT_TILT_DELAYS;
	private static Map<Tilt, VoxelShape> SHAPES_BY_TILT;
	private Function<BlockState, VoxelShape> shapeFunction;
	public MapCodec<BigDripleafBlock> getCodec() { throw new UnsupportedOperationException(); }
	public BigDripleafBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private Function<BlockState, VoxelShape> createShapeFunction() { throw new UnsupportedOperationException(); }
	public static void grow(WorldAccess world, Random random, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	private static boolean canGrowInto(BlockState state) { throw new UnsupportedOperationException(); }
	protected static boolean canGrowInto(HeightLimitView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected static boolean placeDripleafAt(WorldAccess world, BlockPos pos, FluidState fluidState, Direction direction) { throw new UnsupportedOperationException(); }
	protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	private static void playTiltSound(World world, BlockPos pos, SoundEvent soundEvent) { throw new UnsupportedOperationException(); }
	private static boolean isEntityAbove(BlockPos pos, Entity entity) { throw new UnsupportedOperationException(); }
	private void changeTilt(BlockState state, World world, BlockPos pos, Tilt tilt, SoundEvent sound) { throw new UnsupportedOperationException(); }
	private static void resetTilt(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static void changeTilt(BlockState state, World world, BlockPos pos, Tilt tilt) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public BigDripleafBlock() {}
}
