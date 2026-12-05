package net.minecraft.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class WeightedPressurePlateBlock extends AbstractPressurePlateBlock {
	public static MapCodec<WeightedPressurePlateBlock> CODEC;
	public static IntProperty POWER;
	private int weight;
	public MapCodec<WeightedPressurePlateBlock> getCodec() { throw new UnsupportedOperationException(); }
	public WeightedPressurePlateBlock(int weight, BlockSetType type, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected int getRedstoneOutput(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected int getRedstoneOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState setRedstoneOutput(BlockState state, int rsOut) { throw new UnsupportedOperationException(); }
	protected int getTickRate() { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public WeightedPressurePlateBlock() {}
}
