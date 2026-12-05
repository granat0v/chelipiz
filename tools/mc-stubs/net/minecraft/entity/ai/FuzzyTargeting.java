package net.minecraft.entity.ai;

import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.function.ToDoubleFunction;

public class FuzzyTargeting {
	public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange) { throw new UnsupportedOperationException(); }
	public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange, ToDoubleFunction<BlockPos> scorer) { throw new UnsupportedOperationException(); }
	public static Vec3d findTo(PathAwareEntity entity, int horizontalRange, int verticalRange, Vec3d end) { throw new UnsupportedOperationException(); }
	public static Vec3d findFrom(PathAwareEntity entity, int horizontalRange, int verticalRange, Vec3d start) { throw new UnsupportedOperationException(); }
	public static Vec3d findFrom(PathAwareEntity entity, double minHorizontalRange, double maxHorizontalRange, int verticalRange, Vec3d start) { throw new UnsupportedOperationException(); }
	private static Vec3d findValid(PathAwareEntity entity, double minHorizontalRange, double maxHorizontalRange, int verticalRange, Vec3d direction, boolean posTargetInRange) { throw new UnsupportedOperationException(); }
	public static BlockPos validate(PathAwareEntity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static BlockPos towardTarget(PathAwareEntity entity, double horizontalRange, boolean posTargetInRange, BlockPos relativePos) { throw new UnsupportedOperationException(); }
}
