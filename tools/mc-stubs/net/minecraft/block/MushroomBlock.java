package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import java.util.Map;

public class MushroomBlock extends Block {
	public static MapCodec<MushroomBlock> CODEC;
	public static BooleanProperty NORTH;
	public static BooleanProperty EAST;
	public static BooleanProperty SOUTH;
	public static BooleanProperty WEST;
	public static BooleanProperty UP;
	public static BooleanProperty DOWN;
	private static Map<Direction, BooleanProperty> FACING_PROPERTIES;
	public MapCodec<MushroomBlock> getCodec() { throw new UnsupportedOperationException(); }
	public MushroomBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public MushroomBlock() {}
}
