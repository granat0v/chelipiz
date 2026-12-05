package net.minecraft.util.math;

import com.google.common.collect.Maps;
import net.minecraft.util.Util;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import java.util.Map;

public class AffineTransformations {
	private static Map<Direction, AffineTransformation> DIRECTION_ROTATIONS;
	private static Map<Direction, AffineTransformation> INVERTED_DIRECTION_ROTATIONS;
	public static AffineTransformation setupUvLock(AffineTransformation transformation) { throw new UnsupportedOperationException(); }
	public static AffineTransformation setupBlockTransform(AffineTransformation transformation) { throw new UnsupportedOperationException(); }
	public static AffineTransformation getTransformed(AffineTransformation affineTransformation, Direction direction) { throw new UnsupportedOperationException(); }
}
