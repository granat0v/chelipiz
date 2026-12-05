package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;
import net.minecraft.util.math.AffineTransformation;
import net.minecraft.util.math.AffineTransformations;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.DirectionTransformation;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import java.util.EnumMap;
import java.util.Map;

public class ModelRotation implements ModelBakeSettings {
	private static Map<DirectionTransformation, ModelRotation> BY_DIRECTION_TRANSFORMATION;
	public static ModelRotation IDENTITY;
	public DirectionTransformation directionTransformation;
	public AffineTransformation rotation;
	public Map<Direction, Matrix4fc> faces;
	public Map<Direction, Matrix4fc> invertedFaces;
	private ModelRotation.UVModel uvModel;
	public ModelRotation(DirectionTransformation directionTransformation) { throw new UnsupportedOperationException(); }
	public AffineTransformation getRotation() { throw new UnsupportedOperationException(); }
	public static ModelRotation fromDirectionTransformation(DirectionTransformation directionTransformation) { throw new UnsupportedOperationException(); }
	public ModelBakeSettings getUVModel() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	record UVModel(ModelRotation parent) implements ModelBakeSettings {
		public AffineTransformation getRotation() { throw new UnsupportedOperationException(); }
		public Matrix4fc forward(Direction facing) { throw new UnsupportedOperationException(); }
		public Matrix4fc reverse(Direction facing) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public ModelRotation() {}
}
