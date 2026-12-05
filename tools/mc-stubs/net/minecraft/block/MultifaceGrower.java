package net.minecraft.block;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class MultifaceGrower {
	public static MultifaceGrower.GrowType[] GROW_TYPES;
	private MultifaceGrower.GrowChecker growChecker;
	public MultifaceGrower(MultifaceBlock lichen) { throw new UnsupportedOperationException(); }
	public MultifaceGrower(MultifaceGrower.GrowChecker growChecker) { throw new UnsupportedOperationException(); }
	public boolean canGrow(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public Optional<MultifaceGrower.GrowPos> grow(BlockState state, WorldAccess world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public long grow(BlockState state, WorldAccess world, BlockPos pos, boolean markForPostProcessing) { throw new UnsupportedOperationException(); }
	public Optional<MultifaceGrower.GrowPos> grow(BlockState state, WorldAccess world, BlockPos pos, Direction direction, Random random, boolean markForPostProcessing) { throw new UnsupportedOperationException(); }
	private long grow(BlockState state, WorldAccess world, BlockPos pos, Direction direction, boolean markForPostProcessing) { throw new UnsupportedOperationException(); }
	public Optional<MultifaceGrower.GrowPos> grow(BlockState state, WorldAccess world, BlockPos pos, Direction oldDirection, Direction newDirection, boolean markForPostProcessing) { throw new UnsupportedOperationException(); }
	public Optional<MultifaceGrower.GrowPos> getGrowPos(BlockState state, BlockView world, BlockPos pos, Direction oldDirection, Direction newDirection, MultifaceGrower.GrowPosPredicate predicate) { throw new UnsupportedOperationException(); }
	public Optional<MultifaceGrower.GrowPos> place(WorldAccess world, MultifaceGrower.GrowPos pos, boolean markForPostProcessing) { throw new UnsupportedOperationException(); }
	public interface GrowChecker {
		BlockState getStateWithDirection(BlockState state, BlockView world, BlockPos pos, Direction direction);
		boolean canGrow(BlockView world, BlockPos pos, MultifaceGrower.GrowPos growPos);
		default MultifaceGrower.GrowType[] getGrowTypes() { throw new UnsupportedOperationException(); }
		default boolean hasDirection(BlockState state, Direction direction) { throw new UnsupportedOperationException(); }
		default boolean canGrow(BlockState state) { throw new UnsupportedOperationException(); }
		default boolean canGrow(BlockState state, Direction direction) { throw new UnsupportedOperationException(); }
		default boolean place(WorldAccess world, MultifaceGrower.GrowPos growPos, BlockState state, boolean markForPostProcessing) { throw new UnsupportedOperationException(); }
	}
	public record GrowPos(BlockPos pos, Direction face) {
	}
	public interface GrowPosPredicate {
		boolean test(BlockView world, BlockPos pos, MultifaceGrower.GrowPos growPos);
	}
	enum GrowType {
		SAME_POSITION, SAME_PLANE, WRAP_AROUND;
		public MultifaceGrower.GrowPos getGrowPos(BlockPos pos, Direction newDirection, Direction oldDirection) { throw new UnsupportedOperationException(); }
	}
	public static class LichenGrowChecker implements MultifaceGrower.GrowChecker {
		protected MultifaceBlock lichen;
		public LichenGrowChecker(MultifaceBlock lichen) { throw new UnsupportedOperationException(); }
		public BlockState getStateWithDirection(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
		protected boolean canGrow(BlockView world, BlockPos pos, BlockPos growPos, Direction direction, BlockState state) { throw new UnsupportedOperationException(); }
		public boolean canGrow(BlockView world, BlockPos pos, MultifaceGrower.GrowPos growPos) { throw new UnsupportedOperationException(); }
		public LichenGrowChecker() {}
	}
	public MultifaceGrower() {}
}
