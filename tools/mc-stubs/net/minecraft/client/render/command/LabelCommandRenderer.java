package net.minecraft.client.render.command;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LabelCommandRenderer {
	public void render(BatchingRenderCommandQueue queue, VertexConsumerProvider.Immediate vertexConsumers, TextRenderer renderer) { throw new UnsupportedOperationException(); }
	public static class Commands {
		private static int SEETHROUGH_COLOR;
		private static float LABEL_SCALE;
		private static double LABEL_Y_OFFSET;
		private static int NORMAL_LABEL_EMISSION;
		public List<OrderedRenderCommandQueueImpl.LabelCommand> seethroughLabels;
		public List<OrderedRenderCommandQueueImpl.LabelCommand> normalLabels;
		public void add(MatrixStack matrices, Vec3d pos, int y, Text label, boolean notSneaking, int light, double squaredDistanceToCamera, CameraRenderState cameraState) { throw new UnsupportedOperationException(); }
		public void clear() { throw new UnsupportedOperationException(); }
	}
}
