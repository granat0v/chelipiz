package net.minecraft.entity.ai;

import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class NoPenaltyTargeting {
	public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange) { throw new UnsupportedOperationException(); }
	public static Vec3d findTo(PathAwareEntity entity, int horizontalRange, int verticalRange, Vec3d end, double angleRange) { throw new UnsupportedOperationException(); }
	public static Vec3d findFrom(PathAwareEntity entity, int horizontalRange, int verticalRange, Vec3d start) { throw new UnsupportedOperationException(); }
	private static BlockPos tryMake(PathAwareEntity entity, int horizontalRange, boolean posTargetInRange, BlockPos fuzz) { throw new UnsupportedOperationException(); }
}
