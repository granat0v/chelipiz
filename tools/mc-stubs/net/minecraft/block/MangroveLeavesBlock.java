package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class MangroveLeavesBlock extends TintedParticleLeavesBlock implements Fertilizable {
	public static MapCodec<MangroveLeavesBlock> CODEC;
	public MapCodec<MangroveLeavesBlock> getCodec() { throw new UnsupportedOperationException(); }
	public MangroveLeavesBlock(float f, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockPos getFertilizeParticlePos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public MangroveLeavesBlock() {}
}
