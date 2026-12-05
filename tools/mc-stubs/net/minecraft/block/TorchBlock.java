package net.minecraft.block;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class TorchBlock extends AbstractTorchBlock {
	protected static MapCodec<SimpleParticleType> PARTICLE_TYPE_CODEC;
	public static MapCodec<TorchBlock> CODEC;
	protected SimpleParticleType particle;
	public MapCodec<? extends TorchBlock> getCodec() { throw new UnsupportedOperationException(); }
	public TorchBlock(SimpleParticleType particle, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public TorchBlock() {}
}
