package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.NavigationConditions;
import net.minecraft.entity.ai.NoPenaltySolidTargeting;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

public class StrollTask {
	private static int DEFAULT_HORIZONTAL_RADIUS;
	private static int DEFAULT_VERTICAL_RADIUS;
	private static int[][] RADII;
	public static SingleTickTask<PathAwareEntity> create(float speed) { throw new UnsupportedOperationException(); }
	public static SingleTickTask<PathAwareEntity> create(float speed, boolean strollInsideWater) { throw new UnsupportedOperationException(); }
	public static Task<PathAwareEntity> create(float speed, int horizontalRadius, int verticalRadius) { throw new UnsupportedOperationException(); }
	public static Task<PathAwareEntity> createSolidTargeting(float speed) { throw new UnsupportedOperationException(); }
	public static Task<PathAwareEntity> createDynamicRadius(float speed) { throw new UnsupportedOperationException(); }
	private static SingleTickTask<PathAwareEntity> create(float speed, Function<PathAwareEntity, Vec3d> targetGetter, Predicate<PathAwareEntity> shouldRun) { throw new UnsupportedOperationException(); }
	private static Vec3d findTargetPos(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private static Vec3d findTargetPos(PathAwareEntity entity, int horizontalRadius, int verticalRadius) { throw new UnsupportedOperationException(); }
}
