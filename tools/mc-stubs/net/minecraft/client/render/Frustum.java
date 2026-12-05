package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.Box;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Frustum {
	public static int RECESSION_SCALE;
	private FrustumIntersection frustumIntersection;
	private Matrix4f positionProjectionMatrix;
	private Vector4f recession;
	private double x;
	private double y;
	private double z;
	public Frustum(Matrix4f positionMatrix, Matrix4f projectionMatrix) { throw new UnsupportedOperationException(); }
	public Frustum(Frustum frustum) { throw new UnsupportedOperationException(); }
	public Frustum offset(float distance) { throw new UnsupportedOperationException(); }
	public Frustum coverBoxAroundSetPosition(int boxSize) { throw new UnsupportedOperationException(); }
	public void setPosition(double cameraX, double cameraY, double cameraZ) { throw new UnsupportedOperationException(); }
	private void init(Matrix4f positionMatrix, Matrix4f projectionMatrix) { throw new UnsupportedOperationException(); }
	public boolean isVisible(Box box) { throw new UnsupportedOperationException(); }
	public int intersectAab(BlockBox box) { throw new UnsupportedOperationException(); }
	private int intersectAab(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) { throw new UnsupportedOperationException(); }
	public boolean intersectPoint(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Vector4f[] getBoundaryPoints() { throw new UnsupportedOperationException(); }
	public double getX() { throw new UnsupportedOperationException(); }
	public double getY() { throw new UnsupportedOperationException(); }
	public double getZ() { throw new UnsupportedOperationException(); }
	public Frustum() {}
}
