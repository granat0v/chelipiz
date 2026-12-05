package net.minecraft.client.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import org.joml.*;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

public final class ModelPart {
	public static float SCALE_FACTOR;
	public float originX;
	public float originY;
	public float originZ;
	public float pitch;
	public float yaw;
	public float roll;
	public float xScale;
	public float yScale;
	public float zScale;
	public boolean visible;
	public boolean hidden;
	private List<ModelPart.Cuboid> cuboids;
	private Map<String, ModelPart> children;
	private ModelTransform defaultTransform;
	public ModelPart(List<ModelPart.Cuboid> cuboids, Map<String, ModelPart> children) { throw new UnsupportedOperationException(); }
	public ModelTransform getTransform() { throw new UnsupportedOperationException(); }
	public ModelTransform getDefaultTransform() { throw new UnsupportedOperationException(); }
	public void setDefaultTransform(ModelTransform transform) { throw new UnsupportedOperationException(); }
	public void resetTransform() { throw new UnsupportedOperationException(); }
	public void setTransform(ModelTransform transform) { throw new UnsupportedOperationException(); }
	public boolean hasChild(String child) { throw new UnsupportedOperationException(); }
	public ModelPart getChild(String name) { throw new UnsupportedOperationException(); }
	public void setOrigin(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public void setAngles(float pitch, float yaw, float roll) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) { throw new UnsupportedOperationException(); }
	public void rotate(Quaternionf quaternion) { throw new UnsupportedOperationException(); }
	public void collectVertices(MatrixStack matrices, Consumer<Vector3fc> collector) { throw new UnsupportedOperationException(); }
	public void forEachCuboid(MatrixStack matrices, ModelPart.CuboidConsumer consumer) { throw new UnsupportedOperationException(); }
	private void forEachCuboid(MatrixStack matrices, ModelPart.CuboidConsumer consumer, String path) { throw new UnsupportedOperationException(); }
	public void applyTransform(MatrixStack matrices) { throw new UnsupportedOperationException(); }
	private void renderCuboids(MatrixStack.Entry entry, VertexConsumer vertexConsumer, int light, int overlay, int color) { throw new UnsupportedOperationException(); }
	public ModelPart.Cuboid getRandomCuboid(Random random) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void moveOrigin(Vector3f delta) { throw new UnsupportedOperationException(); }
	public void rotate(Vector3f delta) { throw new UnsupportedOperationException(); }
	public void scale(Vector3f delta) { throw new UnsupportedOperationException(); }
	public List<ModelPart> traverse() { throw new UnsupportedOperationException(); }
	public Function<String, ModelPart> createPartGetter() { throw new UnsupportedOperationException(); }
	private void forEachChild(BiConsumer<String, ModelPart> consumer) { throw new UnsupportedOperationException(); }
	public static class Cuboid {
		public ModelPart.Quad[] sides;
		public float minX;
		public float minY;
		public float minZ;
		public float maxX;
		public float maxY;
		public float maxZ;
		public Cuboid(int u, int v, float x, float y, float z, float sizeX, float sizeY, float sizeZ, float extraX, float extraY, float extraZ, boolean mirror, float textureWidth, float textureHeight, Set<Direction> visibleSides) { throw new UnsupportedOperationException(); }
		public void renderCuboid(MatrixStack.Entry entry, VertexConsumer vertexConsumer, int light, int overlay, int color) { throw new UnsupportedOperationException(); }
		public Cuboid() {}
	}
	public interface CuboidConsumer {
		void accept(MatrixStack.Entry matrix, String path, int index, ModelPart.Cuboid cuboid);
	}
	public record Quad(ModelPart.Vertex vertices, Vector3fc direction) {
		private static Direction getMirrorDirection(Direction direction) { throw new UnsupportedOperationException(); }
	}
	public record Vertex(float x, float y, float z, float u, float v) {
		public static float SCALE_FACTOR;
		public ModelPart.Vertex remap(float newU, float newV) { throw new UnsupportedOperationException(); }
		public float worldX() { throw new UnsupportedOperationException(); }
		public float worldY() { throw new UnsupportedOperationException(); }
		public float worldZ() { throw new UnsupportedOperationException(); }
	}
	public ModelPart() {}
}
