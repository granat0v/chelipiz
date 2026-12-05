package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.enums.RailShape;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class RailBlock extends AbstractRailBlock {
	public static MapCodec<RailBlock> CODEC;
	public static EnumProperty<RailShape> SHAPE;
	public MapCodec<RailBlock> getCodec() { throw new UnsupportedOperationException(); }
	public RailBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void updateBlockState(BlockState state, World world, BlockPos pos, Block neighbor) { throw new UnsupportedOperationException(); }
	public Property<RailShape> getShapeProperty() { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public RailBlock() {}
}
