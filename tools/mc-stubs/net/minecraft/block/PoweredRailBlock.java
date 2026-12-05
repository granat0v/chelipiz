package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.enums.RailShape;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class PoweredRailBlock extends AbstractRailBlock {
	public static MapCodec<PoweredRailBlock> CODEC;
	public static EnumProperty<RailShape> SHAPE;
	public static BooleanProperty POWERED;
	public MapCodec<PoweredRailBlock> getCodec() { throw new UnsupportedOperationException(); }
	public PoweredRailBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean isPoweredByOtherRails(World world, BlockPos pos, BlockState state, boolean forward, int distance) { throw new UnsupportedOperationException(); }
	protected boolean isPoweredByOtherRails(World world, BlockPos pos, boolean forward, int distance, RailShape shape) { throw new UnsupportedOperationException(); }
	protected void updateBlockState(BlockState state, World world, BlockPos pos, Block neighbor) { throw new UnsupportedOperationException(); }
	public Property<RailShape> getShapeProperty() { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public PoweredRailBlock() {}
}
