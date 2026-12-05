package net.minecraft.client.util.math;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MatrixUtil;
import net.minecraft.util.math.Vec3d;
import org.joml.*;
import java.lang.Math;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class MatrixStack {
	private static int INITIAL_CAPACITY;
	private List<Entry> stack;
	private int stackDepth;
	public MatrixStack() { throw new UnsupportedOperationException(); }
	public void translate(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void translate(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public void translate(Vec3d vec) { throw new UnsupportedOperationException(); }
	public void scale(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public void multiply(Quaternionfc quaternion) { throw new UnsupportedOperationException(); }
	public void multiply(Quaternionfc quaternion, float originX, float originY, float originZ) { throw new UnsupportedOperationException(); }
	public void push() { throw new UnsupportedOperationException(); }
	public void pop() { throw new UnsupportedOperationException(); }
	public Entry peek() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void loadIdentity() { throw new UnsupportedOperationException(); }
	public void multiplyPositionMatrix(Matrix4fc matrix) { throw new UnsupportedOperationException(); }
	public static final class Entry {
		private Matrix4f positionMatrix;
		private Matrix3f normalMatrix;
		private boolean canSkipNormalization;
		private void computeNormal() { throw new UnsupportedOperationException(); }
		public void copy(Entry source) { throw new UnsupportedOperationException(); }
		public Matrix4f getPositionMatrix() { throw new UnsupportedOperationException(); }
		public Matrix3f getNormalMatrix() { throw new UnsupportedOperationException(); }
		public Vector3f transformNormal(Vector3fc vec, Vector3f dest) { throw new UnsupportedOperationException(); }
		public Vector3f transformNormal(float x, float y, float z, Vector3f dest) { throw new UnsupportedOperationException(); }
		public Matrix4f translate(float x, float y, float z) { throw new UnsupportedOperationException(); }
		public void scale(float x, float y, float z) { throw new UnsupportedOperationException(); }
		public void rotate(Quaternionfc quaternion) { throw new UnsupportedOperationException(); }
		public void rotateAround(Quaternionfc quaternion, float originX, float originY, float originZ) { throw new UnsupportedOperationException(); }
		public void loadIdentity() { throw new UnsupportedOperationException(); }
		public void multiplyPositionMatrix(Matrix4fc matrix) { throw new UnsupportedOperationException(); }
		public Entry copy() { throw new UnsupportedOperationException(); }
	}
}
