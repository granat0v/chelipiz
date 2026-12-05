package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.util.math.ColorHelper;
import org.joml.*;

public interface VertexConsumer {
	VertexConsumer vertex(float x, float y, float z);
	VertexConsumer color(int red, int green, int blue, int alpha);
	VertexConsumer color(int argb);
	VertexConsumer texture(float u, float v);
	VertexConsumer overlay(int u, int v);
	VertexConsumer light(int u, int v);
	VertexConsumer normal(float x, float y, float z);
	VertexConsumer lineWidth(float width);
	default void vertex(float x, float y, float z, int color, float u, float v, int overlay, int light, float normalX, float normalY, float normalZ) { throw new UnsupportedOperationException(); }
	default VertexConsumer color(float red, float green, float blue, float alpha) { throw new UnsupportedOperationException(); }
	default VertexConsumer light(int uv) { throw new UnsupportedOperationException(); }
	default VertexConsumer overlay(int uv) { throw new UnsupportedOperationException(); }
	default void quad(MatrixStack.Entry matrixEntry, BakedQuad quad, float red, float green, float blue, float alpha, int light, int overlay) { throw new UnsupportedOperationException(); }
	default void quad(MatrixStack.Entry matrixEntry, BakedQuad quad, float[] brightnesses, float red, float green, float blue, float alpha, int[] lights, int overlay) { throw new UnsupportedOperationException(); }
	default VertexConsumer vertex(Vector3fc vec) { throw new UnsupportedOperationException(); }
	default VertexConsumer vertex(MatrixStack.Entry matrix, Vector3f vec) { throw new UnsupportedOperationException(); }
	default VertexConsumer vertex(MatrixStack.Entry matrix, float x, float y, float z) { throw new UnsupportedOperationException(); }
	default VertexConsumer vertex(Matrix4fc matrix, float x, float y, float z) { throw new UnsupportedOperationException(); }
	default VertexConsumer vertex(Matrix3x2fc matrix, float x, float y) { throw new UnsupportedOperationException(); }
	default VertexConsumer normal(MatrixStack.Entry matrix, float x, float y, float z) { throw new UnsupportedOperationException(); }
	default VertexConsumer normal(MatrixStack.Entry matrix, Vector3f vec) { throw new UnsupportedOperationException(); }
}
