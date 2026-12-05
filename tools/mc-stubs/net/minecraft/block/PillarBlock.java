package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.Direction;

public class PillarBlock extends Block {
	public static MapCodec<PillarBlock> CODEC;
	public static EnumProperty<Direction.Axis> AXIS;
	public MapCodec<? extends PillarBlock> getCodec() { throw new UnsupportedOperationException(); }
	public PillarBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public static BlockState changeRotation(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public PillarBlock() {}
}
