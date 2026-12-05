package net.minecraft.client.render.gizmo;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.debug.gizmo.GizmoDrawer;
import net.minecraft.world.debug.gizmo.TextGizmo;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import java.util.ArrayList;
import java.util.List;

public class GizmoDrawerImpl implements GizmoDrawer {
	private static int FULL_BRIGHT;
	private GizmoDrawerImpl.Division opaque;
	private GizmoDrawerImpl.Division transparent;
	private boolean empty;
	private GizmoDrawerImpl.Division getDivision(int color) { throw new UnsupportedOperationException(); }
	public void addPoint(Vec3d pos, int color, float size) { throw new UnsupportedOperationException(); }
	public void addLine(Vec3d start, Vec3d end, int color, float width) { throw new UnsupportedOperationException(); }
	public void addPolygon(Vec3d[] vertices, int color) { throw new UnsupportedOperationException(); }
	public void addQuad(Vec3d a, Vec3d b, Vec3d c, Vec3d d, int color) { throw new UnsupportedOperationException(); }
	public void addText(Vec3d pos, String text, TextGizmo.Style style) { throw new UnsupportedOperationException(); }
	public void draw(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CameraRenderState cameraRenderState, Matrix4f posMatrix) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	record Division(boolean opaque, List<GizmoDrawerImpl.Line> lines, List<GizmoDrawerImpl.Quad> quads, List<GizmoDrawerImpl.Polygon> triangleFans, List<GizmoDrawerImpl.Text> texts, List<GizmoDrawerImpl.Point> points) {
		public void draw(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CameraRenderState cameraRenderState, Matrix4f posMatrix) { throw new UnsupportedOperationException(); }
		private void drawText(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
		private void drawLines(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CameraRenderState cameraRenderState, Matrix4f posMatrix) { throw new UnsupportedOperationException(); }
		private void drawTriangleFans(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
		private void drawQuads(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
		private void drawPoints(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	}
	record Line(Vec3d start, Vec3d end, int color, float width) {
	}
	record Point(Vec3d pos, int color, float size) {
	}
	record Polygon(Vec3d points, int color) {
	}
	record Quad(Vec3d a, Vec3d b, Vec3d c, Vec3d d, int color) {
	}
	record Text(Vec3d pos, String text, TextGizmo.Style style) {
	}
}
