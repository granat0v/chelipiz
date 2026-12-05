package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class WalkTowardsFuzzyPosTask {
	private static BlockPos fuzz(MobEntity mob, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static int fuzz(Random random) { throw new UnsupportedOperationException(); }
	public static <E extends MobEntity>SingleTickTask<E> create(MemoryModuleType<BlockPos> posModule, int completionRange, float speed) { throw new UnsupportedOperationException(); }
}
