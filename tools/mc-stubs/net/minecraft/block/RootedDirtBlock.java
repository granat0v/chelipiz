package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class RootedDirtBlock extends Block implements Fertilizable {
	public static MapCodec<RootedDirtBlock> CODEC;
	public MapCodec<RootedDirtBlock> getCodec() { throw new UnsupportedOperationException(); }
	public RootedDirtBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockPos getFertilizeParticlePos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public RootedDirtBlock() {}
}
