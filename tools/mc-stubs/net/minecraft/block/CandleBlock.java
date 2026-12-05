package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Util;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import java.util.List;
import java.util.function.ToIntFunction;

public class CandleBlock extends AbstractCandleBlock implements Waterloggable {
	public static MapCodec<CandleBlock> CODEC;
	public static int MIN_CANDLE_AMOUNT;
	public static int MAX_CANDLE_AMOUNT;
	public static IntProperty CANDLES;
	public static BooleanProperty LIT;
	public static BooleanProperty WATERLOGGED;
	public static ToIntFunction<BlockState> STATE_TO_LUMINANCE;
	private static float PIXEL;
	private static Int2ObjectMap<List<Vec3d>> CANDLES_TO_PARTICLE_OFFSETS;
	private static VoxelShape[] SHAPES_BY_CANDLES;
	public MapCodec<CandleBlock> getCodec() { throw new UnsupportedOperationException(); }
	public CandleBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected boolean canReplace(BlockState state, ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) { throw new UnsupportedOperationException(); }
	public static boolean canBeLit(BlockState state) { throw new UnsupportedOperationException(); }
	protected Iterable<Vec3d> getParticleOffsets(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean isNotLit(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public CandleBlock() {}
}
