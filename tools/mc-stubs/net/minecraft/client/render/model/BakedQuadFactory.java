package net.minecraft.client.render.model;

import com.google.common.annotations.VisibleForTesting;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.json.ModelElementFace;
import net.minecraft.client.render.model.json.ModelRotation;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.util.math.AffineTransformation;
import net.minecraft.util.math.AxisRotation;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MatrixUtil;
import org.joml.GeometryUtils;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public class BakedQuadFactory {
	private static Vector3fc TRANSFORM_CENTER;
	static ModelElementFace.UV setDefaultUV(Vector3fc from, Vector3fc to, Direction facing) { throw new UnsupportedOperationException(); }
	public static BakedQuad bake(Baker.VertexInterner arg, Vector3fc vector3fc, Vector3fc vector3fc2, ModelElementFace modelElementFace, Sprite sprite, Direction direction, ModelBakeSettings modelBakeSettings, ModelRotation modelRotation, boolean bl, int i) { throw new UnsupportedOperationException(); }
	private static void packVertexData(int i, CubeFace cubeFace, ModelElementFace.UV uV, AxisRotation axisRotation, Matrix4fc matrix4fc, Vector3fc vector3fc, Vector3fc vector3fc2, Sprite sprite, AffineTransformation affineTransformation, ModelRotation modelRotation, Vector3fc[] vector3fcs, long[] ls, Baker.VertexInterner arg) { throw new UnsupportedOperationException(); }
	private static float setCenterBack(float f) { throw new UnsupportedOperationException(); }
	private static float setCenterForward(float f) { throw new UnsupportedOperationException(); }
	private static void transformVertex(Vector3f vertex, Vector3fc vector3fc, Matrix4fc matrix4fc) { throw new UnsupportedOperationException(); }
	private static Direction decodeDirection(Vector3fc[] vector3fcs) { throw new UnsupportedOperationException(); }
	private static Direction findDirectionByNormal(Vector3f vector3f) { throw new UnsupportedOperationException(); }
	private static void encodeDirection(Vector3fc[] vector3fcs, long[] ls, Direction direction) { throw new UnsupportedOperationException(); }
	private static int findVertexIndex(Vector3fc[] vector3fcs, int i, float f, float g, float h) { throw new UnsupportedOperationException(); }
	private static void swapVertices(Vector3fc[] vector3fcs, int i, int j) { throw new UnsupportedOperationException(); }
	private static void swapVertexData(long[] ls, int i, int j) { throw new UnsupportedOperationException(); }
}
