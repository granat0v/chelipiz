package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.util.math.Vec3d;
import java.util.Optional;

public class VillagerWalkTowardsTask {
	private static int SEARCH_HORIZONTAL_RANGE;
	private static int SEARCH_VERTICAL_RANGE;
	private static int MAX_SEARCH_ATTEMPTS;
	public static SingleTickTask<VillagerEntity> create(MemoryModuleType<GlobalPos> destination, float speed, int completionRange, int maxDistance, int maxRunTime) { throw new UnsupportedOperationException(); }
}
