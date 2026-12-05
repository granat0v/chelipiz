package net.minecraft.util.math;

import org.joml.Quaternionf;
import org.joml.Vector3f;

public interface RotationAxis {
	public static final RotationAxis NEGATIVE_X = null;
	public static final RotationAxis POSITIVE_X = null;
	public static final RotationAxis NEGATIVE_Y = null;
	public static final RotationAxis POSITIVE_Y = null;
	public static final RotationAxis NEGATIVE_Z = null;
	public static final RotationAxis POSITIVE_Z = null;
	static RotationAxis of(Vector3f axis) { throw new UnsupportedOperationException(); }
	Quaternionf rotation(float rad);
	default Quaternionf rotationDegrees(float deg) { throw new UnsupportedOperationException(); }
}
