package net.minecraft.util.math;

import com.google.gson.JsonParseException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;

public enum AxisRotation {
	R0, R90, R180, R270;
	AxisRotation() {}
	public static Codec<AxisRotation> CODEC;
	public int index;
	public DirectionTransformation xAxisTransformation;
	public DirectionTransformation yAxisTransformation;
	public DirectionTransformation zAxisTransformation;
	AxisRotation(int index, DirectionTransformation xTransform, DirectionTransformation yTransform, DirectionTransformation zTransform) { throw new UnsupportedOperationException(); }
	public static AxisRotation fromDegrees(int degrees) { throw new UnsupportedOperationException(); }
	public static DirectionTransformation combineXY(AxisRotation rotX, AxisRotation rotY) { throw new UnsupportedOperationException(); }
	public static DirectionTransformation combineXYZ(AxisRotation rotX, AxisRotation rotY, AxisRotation rotZ) { throw new UnsupportedOperationException(); }
	public int rotate(int index) { throw new UnsupportedOperationException(); }
}
