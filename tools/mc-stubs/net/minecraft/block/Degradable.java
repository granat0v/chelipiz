package net.minecraft.block;

import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import java.util.Optional;

public interface Degradable<T> {
	public static final int DEGRADING_RANGE = 0;
	public static final float BASE_DEGRADATION_CHANCE = 0f;
	Optional<BlockState> getDegradationResult(BlockState state);
	float getDegradationChanceMultiplier();
	T getDegradationLevel();
	default void tickDegradation(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	default Optional<BlockState> tryDegrade(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
}
