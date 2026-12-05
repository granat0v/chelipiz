package net.minecraft.world.gen.feature.util;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.TestableWorld;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Predicate;

public abstract class CaveSurface {
	public static CaveSurface.Bounded createBoundedExpanded(int floor, int ceiling) { throw new UnsupportedOperationException(); }
	public static CaveSurface.Bounded createBounded(int floor, int ceiling) { throw new UnsupportedOperationException(); }
	public static CaveSurface createHalfWithCeiling(int ceiling) { throw new UnsupportedOperationException(); }
	public static CaveSurface createHalfWithCeilingExpanded(int ceiling) { throw new UnsupportedOperationException(); }
	public static CaveSurface createHalfWithFloor(int floor) { throw new UnsupportedOperationException(); }
	public static CaveSurface createHalfWithFloorExpanded(int floor) { throw new UnsupportedOperationException(); }
	public static CaveSurface createEmpty() { throw new UnsupportedOperationException(); }
	public static CaveSurface create(OptionalInt ceilingHeight, OptionalInt floorHeight) { throw new UnsupportedOperationException(); }
	public abstract OptionalInt getCeilingHeight();
	public abstract OptionalInt getFloorHeight();
	public abstract OptionalInt getOptionalHeight();
	public CaveSurface withFloor(OptionalInt floor) { throw new UnsupportedOperationException(); }
	public CaveSurface withCeiling(OptionalInt ceiling) { throw new UnsupportedOperationException(); }
	public static Optional<CaveSurface> create(TestableWorld world, BlockPos pos, int height, Predicate<BlockState> canGenerate, Predicate<BlockState> canReplace) { throw new UnsupportedOperationException(); }
	private static OptionalInt getCaveSurface(TestableWorld world, int height, Predicate<BlockState> canGenerate, Predicate<BlockState> canReplace, BlockPos.Mutable mutablePos, int y, Direction direction) { throw new UnsupportedOperationException(); }
	public static final class Bounded extends CaveSurface {
		private int floor;
		private int ceiling;
		public Bounded(int floor, int ceiling) { throw new UnsupportedOperationException(); }
		public OptionalInt getCeilingHeight() { throw new UnsupportedOperationException(); }
		public OptionalInt getFloorHeight() { throw new UnsupportedOperationException(); }
		public OptionalInt getOptionalHeight() { throw new UnsupportedOperationException(); }
		public int getCeiling() { throw new UnsupportedOperationException(); }
		public int getFloor() { throw new UnsupportedOperationException(); }
		public int getHeight() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public Bounded() {}
	}
	public static final class Empty extends CaveSurface {
		static CaveSurface.Empty INSTANCE;
		public Empty() { throw new UnsupportedOperationException(); }
		public OptionalInt getCeilingHeight() { throw new UnsupportedOperationException(); }
		public OptionalInt getFloorHeight() { throw new UnsupportedOperationException(); }
		public OptionalInt getOptionalHeight() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public static final class Half extends CaveSurface {
		private int height;
		private boolean floor;
		public Half(int height, boolean floor) { throw new UnsupportedOperationException(); }
		public OptionalInt getCeilingHeight() { throw new UnsupportedOperationException(); }
		public OptionalInt getFloorHeight() { throw new UnsupportedOperationException(); }
		public OptionalInt getOptionalHeight() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public Half() {}
	}
}
