package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.floats.Float2FloatFunction;
import net.minecraft.block.entity.*;
import net.minecraft.block.enums.ChestType;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.mob.PiglinBrain;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.inventory.DoubleInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.Registries;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.stat.Stat;
import net.minecraft.stat.Stats;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Supplier;

public class ChestBlock extends AbstractChestBlock<ChestBlockEntity> implements Waterloggable {
	public static MapCodec<ChestBlock> CODEC;
	public static EnumProperty<Direction> FACING;
	public static EnumProperty<ChestType> CHEST_TYPE;
	public static BooleanProperty WATERLOGGED;
	public static int DOUBLE_CHEST_OFFSET;
	private static VoxelShape SINGLE_SHAPE;
	private static Map<Direction, VoxelShape> DOUBLE_SHAPES_BY_DIRECTION;
	private SoundEvent openSound;
	private SoundEvent closeSound;
	private static DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Optional<Inventory>> INVENTORY_RETRIEVER;
	private static DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Optional<NamedScreenHandlerFactory>> NAME_RETRIEVER;
	public MapCodec<? extends ChestBlock> getCodec() { throw new UnsupportedOperationException(); }
	public ChestBlock(Supplier<BlockEntityType<? extends ChestBlockEntity>> blockEntityTypeSupplier, SoundEvent openSound, SoundEvent closeSound, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public static DoubleBlockProperties.Type getDoubleBlockType(BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	public boolean canMergeWith(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public static Direction getFacing(BlockState state) { throw new UnsupportedOperationException(); }
	public static BlockPos getPosInFrontOf(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected ChestType getChestType(World world, BlockPos pos, Direction facing) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	private Direction getNeighborChestDirection(World world, BlockPos pos, Direction neighborOffset) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected Stat<Identifier> getOpenStat() { throw new UnsupportedOperationException(); }
	public BlockEntityType<? extends ChestBlockEntity> getExpectedEntityType() { throw new UnsupportedOperationException(); }
	public static Inventory getInventory(ChestBlock block, BlockState state, World world, BlockPos pos, boolean ignoreBlocked) { throw new UnsupportedOperationException(); }
	public DoubleBlockProperties.PropertySource<? extends ChestBlockEntity> getBlockEntitySource(BlockState state, World world, BlockPos pos, boolean ignoreBlocked) { throw new UnsupportedOperationException(); }
	protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Float2FloatFunction> getAnimationProgressRetriever(LidOpenable progress) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public <T extends BlockEntity>BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) { throw new UnsupportedOperationException(); }
	public static boolean isChestBlocked(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean hasBlockOnTop(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean hasCatOnTop(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean hasComparatorOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public SoundEvent getOpenSound() { throw new UnsupportedOperationException(); }
	public SoundEvent getCloseSound() { throw new UnsupportedOperationException(); }
	public ChestBlock() {}
}
