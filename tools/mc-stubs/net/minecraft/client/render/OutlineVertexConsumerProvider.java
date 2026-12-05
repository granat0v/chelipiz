package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.BufferAllocator;
import java.util.Optional;

public class OutlineVertexConsumerProvider implements VertexConsumerProvider {
	private VertexConsumerProvider.Immediate plainDrawer;
	private int OUTLINE_COLOR;
	public VertexConsumer getBuffer(RenderLayer layer) { throw new UnsupportedOperationException(); }
	public void setColor(int red) { throw new UnsupportedOperationException(); }
	public void draw() { throw new UnsupportedOperationException(); }
	record OutlineVertexConsumer(VertexConsumer delegate, int color) implements VertexConsumer {
		public VertexConsumer vertex(float x, float y, float z) { throw new UnsupportedOperationException(); }
		public VertexConsumer color(int red, int green, int blue, int alpha) { throw new UnsupportedOperationException(); }
		public VertexConsumer color(int argb) { throw new UnsupportedOperationException(); }
		public VertexConsumer texture(float u, float v) { throw new UnsupportedOperationException(); }
		public VertexConsumer overlay(int u, int v) { throw new UnsupportedOperationException(); }
		public VertexConsumer light(int u, int v) { throw new UnsupportedOperationException(); }
		public VertexConsumer normal(float x, float y, float z) { throw new UnsupportedOperationException(); }
		public VertexConsumer lineWidth(float width) { throw new UnsupportedOperationException(); }
	}
}
