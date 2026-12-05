package net.minecraft.util.math;

import com.google.common.collect.Lists;
import java.util.List;

public class GravityField {
	private List<Point> points;
	public void addPoint(BlockPos pos, double mass) { throw new UnsupportedOperationException(); }
	public double calculate(BlockPos pos, double mass) { throw new UnsupportedOperationException(); }
	private static class Point {
		private BlockPos pos;
		private double mass;
		public Point(BlockPos pos, double mass) { throw new UnsupportedOperationException(); }
		double getGravityFactor(BlockPos target) { throw new UnsupportedOperationException(); }
		public Point() {}
	}
}
