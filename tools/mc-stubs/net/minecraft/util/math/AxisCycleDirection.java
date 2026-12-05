package net.minecraft.util.math;

public enum AxisCycleDirection {
	NONE, FORWARD, BACKWARD;
	public static Direction.Axis[] AXES;
	public static AxisCycleDirection[] VALUES;
	public int choose(int x, int y, int z, Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public double choose(double x, double y, double z, Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public Direction.Axis cycle(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public AxisCycleDirection opposite() { throw new UnsupportedOperationException(); }
	public static AxisCycleDirection between(Direction.Axis from, Direction.Axis to) { throw new UnsupportedOperationException(); }
}
