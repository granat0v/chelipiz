package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.poi.PointOfInterestStorage;

public class GoToCloserPointOfInterestTask {
	private static int SEARCH_ATTEMPTS;
	private static int HORIZONTAL_RANGE;
	private static int VERTICAL_RANGE;
	public static Task<VillagerEntity> create(float speed, int completionRange) { throw new UnsupportedOperationException(); }
}
