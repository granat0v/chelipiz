package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.ParticleUtil;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class UntintedParticleLeavesBlock extends LeavesBlock {
	public static MapCodec<UntintedParticleLeavesBlock> CODEC;
	protected ParticleEffect leafParticleEffect;
	public UntintedParticleLeavesBlock(float leafParticleChance, ParticleEffect leafParticleEffect, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void spawnLeafParticle(World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public MapCodec<UntintedParticleLeavesBlock> getCodec() { throw new UnsupportedOperationException(); }
	public UntintedParticleLeavesBlock() {}
}
