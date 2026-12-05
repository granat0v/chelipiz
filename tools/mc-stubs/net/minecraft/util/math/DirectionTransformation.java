package net.minecraft.util.math;

import net.minecraft.block.enums.Orientation;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import org.joml.Matrix3f;
import org.joml.Matrix3fc;
import org.joml.Vector3i;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum DirectionTransformation implements StringIdentifiable {
	IDENTITY, ROT_180_FACE_XY, ROT_180_FACE_XZ, ROT_180_FACE_YZ, ROT_120_NNN, ROT_120_NNP, ROT_120_NPN, ROT_120_NPP, ROT_120_PNN, ROT_120_PNP, ROT_120_PPN, ROT_120_PPP, ROT_180_EDGE_XY_NEG, ROT_180_EDGE_XY_POS, ROT_180_EDGE_XZ_NEG, ROT_180_EDGE_XZ_POS, ROT_180_EDGE_YZ_NEG, ROT_180_EDGE_YZ_POS, ROT_90_X_NEG, ROT_90_X_POS, ROT_90_Y_NEG, ROT_90_Y_POS, ROT_90_Z_NEG, ROT_90_Z_POS, INVERSION, INVERT_X, INVERT_Y, INVERT_Z, ROT_60_REF_NNN, ROT_60_REF_NNP, ROT_60_REF_NPN, ROT_60_REF_NPP, ROT_60_REF_PNN, ROT_60_REF_PNP, ROT_60_REF_PPN, ROT_60_REF_PPP, SWAP_XY, SWAP_YZ, SWAP_XZ, SWAP_NEG_XY, SWAP_NEG_YZ, SWAP_NEG_XZ, ROT_90_REF_X_NEG, ROT_90_REF_X_POS, ROT_90_REF_Y_NEG, ROT_90_REF_Y_POS, ROT_90_REF_Z_NEG, ROT_90_REF_Z_POS, ROT_X_POS_270, ROT_X_180, ROT_X_NEG_270, ROT_Y_POS_270, ROT_Y_180, ROT_Y_NEG_270, ROT_Z_POS_270, ROT_Z_180, ROT_Z_NEG_270;
	DirectionTransformation() {}
	private static DirectionTransformation[][] COMBINATIONS;
	private static DirectionTransformation[] INVERSES;
	private Matrix3fc matrix;
	private String name;
	private Map<Direction, Direction> mappings;
	private boolean flipX;
	private boolean flipY;
	private boolean flipZ;
	private AxisTransformation axisTransformation;
	DirectionTransformation(String name, AxisTransformation axisTransformation, boolean flipX, boolean flipY, boolean flipZ) { throw new UnsupportedOperationException(); }
	private static int toIndex(boolean flipX, boolean flipY, boolean flipZ, AxisTransformation axisTransformation) { throw new UnsupportedOperationException(); }
	private int getIndex() { throw new UnsupportedOperationException(); }
	public DirectionTransformation prepend(DirectionTransformation transformation) { throw new UnsupportedOperationException(); }
	public DirectionTransformation inverse() { throw new UnsupportedOperationException(); }
	public Matrix3fc getMatrix() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public Direction map(Direction direction) { throw new UnsupportedOperationException(); }
	public Vector3i map(Vector3i vec) { throw new UnsupportedOperationException(); }
	public boolean shouldFlipDirection(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public AxisTransformation getAxisTransformation() { throw new UnsupportedOperationException(); }
	public Orientation mapJigsawOrientation(Orientation orientation) { throw new UnsupportedOperationException(); }
}
