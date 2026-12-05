package net.minecraft.client.render.model.json;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MatrixUtil;
import org.joml.*;
import org.joml.Math;

public record ModelRotation(Vector3fc origin, ModelRotation.RotationValue value, boolean rescale, Matrix4fc transform) {
	private static Matrix4f computeTransform(ModelRotation.RotationValue arg, boolean bl) { throw new UnsupportedOperationException(); }
	private static Vector3fc computeRescaleVector(Matrix4fc matrix4fc) { throw new UnsupportedOperationException(); }
	private static float computeAxisScale(Matrix4fc matrix4fc, Direction.Axis axis, Vector3f vector3f) { throw new UnsupportedOperationException(); }
	public record EulerRotation(float x, float y, float z) implements ModelRotation.RotationValue {
		public Matrix4f toMatrix() { throw new UnsupportedOperationException(); }
	}
	public interface RotationValue {
		Matrix4f toMatrix();
	}
	public record AxisAngleRotation(Direction.Axis axis, float angle) implements ModelRotation.RotationValue {
		public Matrix4f toMatrix() { throw new UnsupportedOperationException(); }
	}
}
