package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.ParticleUtil;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class TintedParticleLeavesBlock extends LeavesBlock {
	public static MapCodec<TintedParticleLeavesBlock> CODEC;
	public TintedParticleLeavesBlock(float f, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void spawnLeafParticle(World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public MapCodec<? extends TintedParticleLeavesBlock> getCodec() { throw new UnsupportedOperationException(); }
	public TintedParticleLeavesBlock() {}
}
