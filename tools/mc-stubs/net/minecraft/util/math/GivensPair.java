package net.minecraft.util.math;

import org.joml.Math;
import org.joml.Matrix3f;
import org.joml.Quaternionf;

public record GivensPair(float sinHalf, float cosHalf) {
	public static GivensPair normalize(float a, float b) { throw new UnsupportedOperationException(); }
	public static GivensPair fromAngle(float radians) { throw new UnsupportedOperationException(); }
	public GivensPair negateSin() { throw new UnsupportedOperationException(); }
	public Quaternionf setXRotation(Quaternionf quaternionf) { throw new UnsupportedOperationException(); }
	public Quaternionf setYRotation(Quaternionf quaternionf) { throw new UnsupportedOperationException(); }
	public Quaternionf setZRotation(Quaternionf quaternionf) { throw new UnsupportedOperationException(); }
	public float cosDouble() { throw new UnsupportedOperationException(); }
	public float sinDouble() { throw new UnsupportedOperationException(); }
	public Matrix3f setRotationX(Matrix3f matrix3f) { throw new UnsupportedOperationException(); }
	public Matrix3f setRotationY(Matrix3f matrix3f) { throw new UnsupportedOperationException(); }
	public Matrix3f setRotationZ(Matrix3f matrix3f) { throw new UnsupportedOperationException(); }
}
