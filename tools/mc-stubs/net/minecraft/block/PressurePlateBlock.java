package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class PressurePlateBlock extends AbstractPressurePlateBlock {
	public static MapCodec<PressurePlateBlock> CODEC;
	public static BooleanProperty POWERED;
	public MapCodec<PressurePlateBlock> getCodec() { throw new UnsupportedOperationException(); }
	public PressurePlateBlock(BlockSetType type, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected int getRedstoneOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState setRedstoneOutput(BlockState state, int rsOut) { throw new UnsupportedOperationException(); }
	protected int getRedstoneOutput(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public PressurePlateBlock() {}
}
