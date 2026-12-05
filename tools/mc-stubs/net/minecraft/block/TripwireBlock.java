package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.tick.ScheduledTickView;
import java.util.List;
import java.util.Map;

public class TripwireBlock extends Block {
	public static MapCodec<TripwireBlock> CODEC;
	public static BooleanProperty POWERED;
	public static BooleanProperty ATTACHED;
	public static BooleanProperty DISARMED;
	public static BooleanProperty NORTH;
	public static BooleanProperty EAST;
	public static BooleanProperty SOUTH;
	public static BooleanProperty WEST;
	private static Map<Direction, BooleanProperty> FACING_PROPERTIES;
	private static VoxelShape ATTACHED_SHAPE;
	private static VoxelShape UNATTACHED_SHAPE;
	private static int SCHEDULED_TICK_DELAY;
	private Block hookBlock;
	public MapCodec<TripwireBlock> getCodec() { throw new UnsupportedOperationException(); }
	public TripwireBlock(Block hookBlock, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void update(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private void updatePowered(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void updatePowered(World world, BlockPos pos, List<? extends Entity> entities) { throw new UnsupportedOperationException(); }
	public boolean shouldConnectTo(BlockState state, Direction facing) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public TripwireBlock() {}
}
