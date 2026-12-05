package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.tick.ScheduledTickView;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;

public class FireBlock extends AbstractFireBlock {
	public static MapCodec<FireBlock> CODEC;
	public static int MAX_AGE;
	private static int UPDATE_FLAGS_NO_RERENDER;
	public static IntProperty AGE;
	public static BooleanProperty NORTH;
	public static BooleanProperty EAST;
	public static BooleanProperty SOUTH;
	public static BooleanProperty WEST;
	public static BooleanProperty UP;
	public static Map<Direction, BooleanProperty> DIRECTION_PROPERTIES;
	private Function<BlockState, VoxelShape> shapeFunction;
	private static int WOOD_FLAMMABILITY;
	private static int LEAVES_FLAMMABILITY;
	private static int WOOL_FLAMMABILITY;
	private static int STONE_FLAMMABILITY;
	private static int DRY_GRASS_FLAMMABILITY;
	private static int PLANKS_FLAMMABILITY;
	private static int FENCE_FLAMMABILITY;
	private static int COAL_FLAMMABILITY;
	private Object2IntMap<Block> burnChances;
	private Object2IntMap<Block> spreadChances;
	public MapCodec<FireBlock> getCodec() { throw new UnsupportedOperationException(); }
	public FireBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private Function<BlockState, VoxelShape> createShapeFunction() { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForPosition(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean isRainingAround(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private int getSpreadChance(BlockState state) { throw new UnsupportedOperationException(); }
	private int getBurnChance(BlockState state) { throw new UnsupportedOperationException(); }
	private void trySpreadingFire(World world, BlockPos pos, int spreadFactor, Random random, int currentAge) { throw new UnsupportedOperationException(); }
	private BlockState getStateWithAge(WorldView world, BlockPos pos, int age) { throw new UnsupportedOperationException(); }
	private boolean areBlocksAroundFlammable(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private int getBurnChance(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean isFlammable(BlockState state) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	private static int getFireTickDelay(Random random) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public void registerFlammableBlock(Block block, int burnChance, int spreadChance) { throw new UnsupportedOperationException(); }
	public static void registerDefaultFlammables() { throw new UnsupportedOperationException(); }
	public FireBlock() {}
}
