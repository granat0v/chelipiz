package net.minecraft.block;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stats;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.block.WireOrientation;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.function.Function;

public class HopperBlock extends BlockWithEntity {
	public static MapCodec<HopperBlock> CODEC;
	public static EnumProperty<Direction> FACING;
	public static BooleanProperty ENABLED;
	private Function<BlockState, VoxelShape> shapeFunction;
	private Map<Direction, VoxelShape> shapesByDirection;
	public MapCodec<HopperBlock> getCodec() { throw new UnsupportedOperationException(); }
	public HopperBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private Function<BlockState, VoxelShape> createShapeFunction(VoxelShape shape) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getRaycastShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public <T extends BlockEntity>BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	private void updateEnabled(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	protected boolean hasComparatorOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	public HopperBlock() {}
}
