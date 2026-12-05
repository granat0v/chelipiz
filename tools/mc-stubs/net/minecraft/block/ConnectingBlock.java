package net.minecraft.block;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;

public abstract class ConnectingBlock extends Block {
	public static BooleanProperty NORTH;
	public static BooleanProperty EAST;
	public static BooleanProperty SOUTH;
	public static BooleanProperty WEST;
	public static BooleanProperty UP;
	public static BooleanProperty DOWN;
	public static Map<Direction, BooleanProperty> FACING_PROPERTIES;
	private Function<BlockState, VoxelShape> shapeFunction;
	public ConnectingBlock(float radius, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends ConnectingBlock> getCodec();
	private Function<BlockState, VoxelShape> createShapeFunction(float radius) { throw new UnsupportedOperationException(); }
	protected boolean isTransparent(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public ConnectingBlock() {}
}
