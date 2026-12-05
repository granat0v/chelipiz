package net.minecraft.util.math;

import net.minecraft.util.Util;
import org.joml.Matrix3f;
import org.joml.Matrix3fc;
import org.joml.Vector3f;
import org.joml.Vector3i;
import java.util.Arrays;

public enum AxisTransformation {
	P123, P213, P132, P312, P231, P321;
	AxisTransformation() {}
	private static AxisTransformation[][] COMBINATIONS;
	private static AxisTransformation[] INVERSE;
	private int xMapping;
	private int yMapping;
	private int zMapping;
	private Matrix3fc matrix;
	AxisTransformation(int xMapping, int yMapping, int zMapping) { throw new UnsupportedOperationException(); }
	public AxisTransformation prepend(AxisTransformation transformation) { throw new UnsupportedOperationException(); }
	public AxisTransformation getInverse() { throw new UnsupportedOperationException(); }
	public int map(int axis) { throw new UnsupportedOperationException(); }
	public Direction.Axis map(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public Vector3f map(Vector3f vec) { throw new UnsupportedOperationException(); }
	public Vector3i map(Vector3i vec) { throw new UnsupportedOperationException(); }
	public Matrix3fc getMatrix() { throw new UnsupportedOperationException(); }
}
