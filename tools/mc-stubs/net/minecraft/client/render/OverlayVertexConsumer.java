package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Direction;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class OverlayVertexConsumer implements VertexConsumer {
	private VertexConsumer delegate;
	private Matrix4f inverseTextureMatrix;
	private Matrix3f inverseNormalMatrix;
	private float textureScale;
	private Vector3f normal;
	private Vector3f pos;
	private float x;
	private float y;
	private float z;
	public OverlayVertexConsumer(VertexConsumer delegate, MatrixStack.Entry matrix, float textureScale) { throw new UnsupportedOperationException(); }
	public VertexConsumer vertex(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public VertexConsumer color(int red, int green, int blue, int alpha) { throw new UnsupportedOperationException(); }
	public VertexConsumer color(int argb) { throw new UnsupportedOperationException(); }
	public VertexConsumer texture(float u, float v) { throw new UnsupportedOperationException(); }
	public VertexConsumer overlay(int u, int v) { throw new UnsupportedOperationException(); }
	public VertexConsumer light(int u, int v) { throw new UnsupportedOperationException(); }
	public VertexConsumer normal(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public VertexConsumer lineWidth(float width) { throw new UnsupportedOperationException(); }
	public OverlayVertexConsumer() {}
}
