package net.minecraft.entity.ai;

import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class NavigationConditions {
	public static boolean hasMobNavigation(MobEntity entity) { throw new UnsupportedOperationException(); }
	public static boolean isPositionTargetInRange(PathAwareEntity entity, double extraDistance) { throw new UnsupportedOperationException(); }
	public static boolean isHeightInvalid(BlockPos pos, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	public static boolean isPositionTargetOutOfWalkRange(boolean posTargetInRange, PathAwareEntity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean isPositionTargetOutOfWalkRange(boolean posTargetInRange, PathAwareEntity entity, Vec3d pos) { throw new UnsupportedOperationException(); }
	public static boolean isInvalidPosition(EntityNavigation navigation, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean isWaterAt(PathAwareEntity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean hasPathfindingPenalty(PathAwareEntity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean isSolidAt(PathAwareEntity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
}
