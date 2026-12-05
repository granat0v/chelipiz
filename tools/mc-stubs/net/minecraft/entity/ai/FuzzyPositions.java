package net.minecraft.entity.ai;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;

public class FuzzyPositions {
	private static int GAUSS_RANGE;
	public static BlockPos localFuzz(Random random, int horizontalRange, int verticalRange) { throw new UnsupportedOperationException(); }
	public static BlockPos localFuzz(Random random, double minHorizontalRange, double maxHorizontalRange, int verticalRange, int startHeight, double directionX, double directionZ, double angleRange) { throw new UnsupportedOperationException(); }
	public static BlockPos upWhile(BlockPos pos, int maxY, Predicate<BlockPos> condition) { throw new UnsupportedOperationException(); }
	public static BlockPos upWhile(BlockPos pos, int extraAbove, int max, Predicate<BlockPos> condition) { throw new UnsupportedOperationException(); }
	public static Vec3d guessBestPathTarget(PathAwareEntity entity, Supplier< BlockPos> factory) { throw new UnsupportedOperationException(); }
	public static Vec3d guessBest(Supplier< BlockPos> factory, ToDoubleFunction<BlockPos> scorer) { throw new UnsupportedOperationException(); }
	public static BlockPos towardTarget(PathAwareEntity entity, double horizontalRange, Random random, BlockPos fuzz) { throw new UnsupportedOperationException(); }
}
