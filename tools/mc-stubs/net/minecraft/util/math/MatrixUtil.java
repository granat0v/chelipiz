package net.minecraft.util.math;

import org.apache.commons.lang3.tuple.Triple;
import org.joml.Math;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class MatrixUtil {
	private static float COT_PI_OVER_8;
	private static GivensPair SIN_COS_PI_OVER_8;
	private static int PROPERTY_IDENTITY;
	private static int PROPERTY_TRANSLATION;
	private static int PROPERTY_ORTHONORMAL;
	public MatrixUtil() { throw new UnsupportedOperationException(); }
	public static Matrix4f scale(Matrix4f matrix, float scalar) { throw new UnsupportedOperationException(); }
	private static GivensPair approximateGivensQuaternion(float a11, float a12, float a22) { throw new UnsupportedOperationException(); }
	private static GivensPair qrGivensQuaternion(float a1, float a2) { throw new UnsupportedOperationException(); }
	private static void conjugate(Matrix3f X, Matrix3f A) { throw new UnsupportedOperationException(); }
	private static void applyJacobiIteration(Matrix3f AtA, Matrix3f rotation, Quaternionf tempQuat, Quaternionf accumQuat) { throw new UnsupportedOperationException(); }
	public static Quaternionf applyJacobiIterations(Matrix3f AtA, int numJacobiIterations) { throw new UnsupportedOperationException(); }
	public static Triple<Quaternionf, Vector3f, Quaternionf> svdDecompose(Matrix3f A) { throw new UnsupportedOperationException(); }
	private static boolean isPropertyBitSet(Matrix4fc matrix, int property) { throw new UnsupportedOperationException(); }
	public static boolean hasProperty(Matrix4fc matrix, int property) { throw new UnsupportedOperationException(); }
	public static boolean isIdentity(Matrix4fc matrix) { throw new UnsupportedOperationException(); }
	public static boolean isTranslation(Matrix4fc matrix) { throw new UnsupportedOperationException(); }
	public static boolean isOrthonormal(Matrix4fc matrix) { throw new UnsupportedOperationException(); }
}
