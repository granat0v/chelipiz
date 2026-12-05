package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;

public class WetSpongeBlock extends Block {
	public static MapCodec<WetSpongeBlock> CODEC;
	public MapCodec<WetSpongeBlock> getCodec() { throw new UnsupportedOperationException(); }
	public WetSpongeBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public WetSpongeBlock() {}
}
