package net.minecraft.block;

import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import java.util.Map;
import java.util.function.Function;

public interface Segmented {
	public static final int SEGMENTS_PER_PLACEMENT = 0;
	public static final int MAX_SEGMENTS = 0;
	public static final IntProperty SEGMENT_AMOUNT = null;
	default Function<BlockState, VoxelShape> createShapeFunction(EnumProperty<Direction> directionProperty, IntProperty segmentAmountProperty) { throw new UnsupportedOperationException(); }
	default IntProperty getAmountProperty() { throw new UnsupportedOperationException(); }
	default double getHeight() { throw new UnsupportedOperationException(); }
	default boolean shouldAddSegment(BlockState state, ItemPlacementContext context, IntProperty property) { throw new UnsupportedOperationException(); }
	default BlockState getPlacementState(ItemPlacementContext context, Block block, IntProperty amountProperty, EnumProperty<Direction> directionProperty) { throw new UnsupportedOperationException(); }
}
