package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class MyceliumBlock extends SpreadableBlock {
	public static MapCodec<MyceliumBlock> CODEC;
	public MapCodec<MyceliumBlock> getCodec() { throw new UnsupportedOperationException(); }
	public MyceliumBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public MyceliumBlock() {}
}
