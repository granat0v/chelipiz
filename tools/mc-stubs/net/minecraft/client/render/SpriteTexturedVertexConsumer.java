package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;

public class SpriteTexturedVertexConsumer implements VertexConsumer {
	private VertexConsumer delegate;
	private Sprite sprite;
	public SpriteTexturedVertexConsumer(VertexConsumer delegate, Sprite sprite) { throw new UnsupportedOperationException(); }
	public VertexConsumer vertex(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public VertexConsumer color(int red, int green, int blue, int alpha) { throw new UnsupportedOperationException(); }
	public VertexConsumer color(int argb) { throw new UnsupportedOperationException(); }
	public VertexConsumer texture(float u, float v) { throw new UnsupportedOperationException(); }
	public VertexConsumer overlay(int u, int v) { throw new UnsupportedOperationException(); }
	public VertexConsumer light(int u, int v) { throw new UnsupportedOperationException(); }
	public VertexConsumer normal(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public VertexConsumer lineWidth(float width) { throw new UnsupportedOperationException(); }
	public void vertex(float x, float y, float z, int color, float u, float v, int overlay, int light, float normalX, float normalY, float normalZ) { throw new UnsupportedOperationException(); }
	public SpriteTexturedVertexConsumer() {}
}
