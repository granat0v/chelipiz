package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.cauldron.CauldronBehavior;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.event.GameEvent;

public class CauldronBlock extends AbstractCauldronBlock {
	public static MapCodec<CauldronBlock> CODEC;
	private static float FILL_WITH_RAIN_CHANCE;
	private static float FILL_WITH_SNOW_CHANCE;
	public MapCodec<CauldronBlock> getCodec() { throw new UnsupportedOperationException(); }
	public CauldronBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean isFull(BlockState state) { throw new UnsupportedOperationException(); }
	protected static boolean canFillWithPrecipitation(World world, Biome.Precipitation precipitation) { throw new UnsupportedOperationException(); }
	public void precipitationTick(BlockState state, World world, BlockPos pos, Biome.Precipitation precipitation) { throw new UnsupportedOperationException(); }
	protected boolean canBeFilledByDripstone(Fluid fluid) { throw new UnsupportedOperationException(); }
	protected void fillFromDripstone(BlockState state, World world, BlockPos pos, Fluid fluid) { throw new UnsupportedOperationException(); }
	public CauldronBlock() {}
}
