package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;
import net.minecraft.util.math.Direction;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import java.util.EnumMap;
import java.util.Map;

public enum CubeFace {
	DOWN, UP, NORTH, SOUTH, WEST, EAST;
	CubeFace() {}
	private static Map<Direction, CubeFace> DIRECTION_LOOKUP;
	private CubeFace.Corner[] corners;
	CubeFace(CubeFace.Corner... corners) { throw new UnsupportedOperationException(); }
	public static CubeFace getFace(Direction direction) { throw new UnsupportedOperationException(); }
	public CubeFace.Corner getCorner(int corner) { throw new UnsupportedOperationException(); }
	public record Corner(CubeFace.AxisBound xSide, CubeFace.AxisBound ySide, CubeFace.AxisBound zSide) {
		public Vector3f resolve(Vector3fc from, Vector3fc to) { throw new UnsupportedOperationException(); }
	}
	public enum AxisBound {
		MIN_X, MIN_Y, MIN_Z, MAX_X, MAX_Y, MAX_Z;
		public float select(Vector3fc from, Vector3fc to) { throw new UnsupportedOperationException(); }
		public float selectFloat(float minX, float minY, float minZ, float maxX, float maxY, float maxZ) { throw new UnsupportedOperationException(); }
	}
}
