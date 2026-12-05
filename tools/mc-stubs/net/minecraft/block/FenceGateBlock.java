package net.minecraft.block;

import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Util;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.function.BiConsumer;

public class FenceGateBlock extends HorizontalFacingBlock {
	public static MapCodec<FenceGateBlock> CODEC;
	public static BooleanProperty OPEN;
	public static BooleanProperty POWERED;
	public static BooleanProperty IN_WALL;
	private static Map<Direction.Axis, VoxelShape> REGULAR_OUTLINE_SHAPES;
	private static Map<Direction.Axis, VoxelShape> IN_WALL_OUTLINE_SHAPES;
	private static Map<Direction.Axis, VoxelShape> CLOSED_COLLISION_SHAPES;
	private static Map<Direction.Axis, VoxelShape> CLOSED_SIDES_SHAPES;
	private static Map<Direction.Axis, VoxelShape> REGULAR_CULLING_SHAPES;
	private static Map<Direction.Axis, VoxelShape> IN_WALL_CULLING_SHAPES;
	private WoodType type;
	public MapCodec<FenceGateBlock> getCodec() { throw new UnsupportedOperationException(); }
	public FenceGateBlock(WoodType type, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCullingShape(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	private boolean isWall(BlockState state) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public static boolean canWallConnect(BlockState state, Direction side) { throw new UnsupportedOperationException(); }
	public FenceGateBlock() {}
}
