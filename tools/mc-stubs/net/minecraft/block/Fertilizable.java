package net.minecraft.block;

import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import java.util.List;
import java.util.Optional;

public interface Fertilizable {
	boolean isFertilizable(WorldView world, BlockPos pos, BlockState state);
	boolean canGrow(World world, Random random, BlockPos pos, BlockState state);
	void grow(ServerWorld world, Random random, BlockPos pos, BlockState state);
	static boolean canSpread(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	static Optional<BlockPos> findPosToSpreadTo(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private static Optional<BlockPos> findPosToSpreadTo(List<Direction> directions, WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	default BlockPos getFertilizeParticlePos(BlockPos pos) { throw new UnsupportedOperationException(); }
	default Fertilizable.FertilizableType getFertilizableType() { throw new UnsupportedOperationException(); }
	public static enum FertilizableType {
		NEIGHBOR_SPREADER, GROWER;
	}
}
