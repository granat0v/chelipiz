package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class NetherrackBlock extends Block implements Fertilizable {
	public static MapCodec<NetherrackBlock> CODEC;
	public MapCodec<NetherrackBlock> getCodec() { throw new UnsupportedOperationException(); }
	public NetherrackBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public Fertilizable.FertilizableType getFertilizableType() { throw new UnsupportedOperationException(); }
	public NetherrackBlock() {}
}
