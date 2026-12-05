package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import java.util.Optional;

public class GoToPointOfInterestTask {
	private static int DEFAULT_HORIZONTAL_RANGE;
	private static int DEFAULT_VERTICAL_RANGE;
	private static int POI_SEARCH_RADIUS;
	private static float HALF_PI;
	public static SingleTickTask<PathAwareEntity> create(float walkSpeed) { throw new UnsupportedOperationException(); }
	public static SingleTickTask<PathAwareEntity> create(float walkSpeed, int horizontalRange, int verticalRange) { throw new UnsupportedOperationException(); }
}
