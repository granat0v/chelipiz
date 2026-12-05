package net.minecraft.block;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.enums.WireConnection;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Util;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.*;
import net.minecraft.world.block.OrientationHelper;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;

public class RedstoneWireBlock extends Block {
	public static MapCodec<RedstoneWireBlock> CODEC;
	public static EnumProperty<WireConnection> WIRE_CONNECTION_NORTH;
	public static EnumProperty<WireConnection> WIRE_CONNECTION_EAST;
	public static EnumProperty<WireConnection> WIRE_CONNECTION_SOUTH;
	public static EnumProperty<WireConnection> WIRE_CONNECTION_WEST;
	public static IntProperty POWER;
	public static Map<Direction, EnumProperty<WireConnection>> DIRECTION_TO_WIRE_CONNECTION_PROPERTY;
	private static int[] COLORS;
	private static float PARTICLE_SPAWN_CHANCE;
	private Function<BlockState, VoxelShape> shapeFunction;
	private BlockState dotState;
	private RedstoneController redstoneController;
	private boolean wiresGivePower;
	public MapCodec<RedstoneWireBlock> getCodec() { throw new UnsupportedOperationException(); }
	public RedstoneWireBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private Function<BlockState, VoxelShape> createShapeFunction() { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	private BlockState getPlacementState(BlockView world, BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	private BlockState getDefaultWireState(BlockView world, BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	private static boolean isFullyConnected(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean isNotConnected(BlockState state) { throw new UnsupportedOperationException(); }
	protected void prepare(BlockState state, WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	private WireConnection getRenderConnectionType(BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	private WireConnection getRenderConnectionType(BlockView world, BlockPos pos, Direction direction, boolean bl) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean canRunOnTop(BlockView world, BlockPos pos, BlockState floor) { throw new UnsupportedOperationException(); }
	private void update(World world, BlockPos pos, BlockState state, WireOrientation orientation, boolean blockAdded) { throw new UnsupportedOperationException(); }
	public int getStrongPower(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void updateNeighbors(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	private void updateOffsetNeighbors(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	private static boolean areRedstoneExperimentsEnabled(World world) { throw new UnsupportedOperationException(); }
	protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected static boolean connectsTo(BlockState state) { throw new UnsupportedOperationException(); }
	protected static boolean connectsTo(BlockState state, Direction dir) { throw new UnsupportedOperationException(); }
	protected boolean emitsRedstonePower(BlockState state) { throw new UnsupportedOperationException(); }
	public static int getWireColor(int powerLevel) { throw new UnsupportedOperationException(); }
	private static void addPoweredParticles(World world, Random random, BlockPos pos, int color, Direction perpendicular, Direction direction, float minOffset, float maxOffset) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	private void updateForNewState(World world, BlockPos pos, BlockState oldState, BlockState newState) { throw new UnsupportedOperationException(); }
	public RedstoneWireBlock() {}
}
