package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BeamEmitter;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.entity.state.BeaconBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class BeaconBlockEntityRenderer<T> implements BlockEntityRenderer<T, BeaconBlockEntityRenderState> {
	public static Identifier BEAM_TEXTURE;
	public static int MAX_BEAM_HEIGHT;
	private static float BEAM_TEXTURE_SIZE;
	public static float BEAM_INNER_RADIUS;
	public static float BEAM_OUTER_RADIUS;
	public BeaconBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T blockEntity, BeaconBlockEntityRenderState beaconBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public static <T extends BlockEntity & BeamEmitter>void updateBeaconRenderState(T blockEntity, BeaconBlockEntityRenderState state, float tickProgress, Vec3d cameraPos) { throw new UnsupportedOperationException(); }
	public void render(BeaconBlockEntityRenderState beaconBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private static void renderBeam(MatrixStack matrices, OrderedRenderCommandQueue queue, float scale, float rotationDegrees, int minHeight, int maxHeight, int color) { throw new UnsupportedOperationException(); }
	public static void renderBeam(MatrixStack matrices, OrderedRenderCommandQueue queue, Identifier textureId, float beamHeight, float beamRotationDegrees, int minHeight, int maxHeight, int color, float innerScale, float outerScale) { throw new UnsupportedOperationException(); }
	private static void renderBeamLayer(MatrixStack.Entry matricesEntry, VertexConsumer vertices, int color, int yOffset, int height, float x1, float z1, float x2, float z2, float x3, float z3, float x4, float z4, float u1, float u2, float v1, float v2) { throw new UnsupportedOperationException(); }
	private static void renderBeamFace(MatrixStack.Entry matrix, VertexConsumer vertices, int color, int yOffset, int height, float x1, float z1, float x2, float z2, float u1, float u2, float v1, float v2) { throw new UnsupportedOperationException(); }
	private static void renderBeamVertex(MatrixStack.Entry matrix, VertexConsumer vertices, int color, int y, float x, float z, float u, float v) { throw new UnsupportedOperationException(); }
	public boolean rendersOutsideBoundingBox() { throw new UnsupportedOperationException(); }
	public int getRenderDistance() { throw new UnsupportedOperationException(); }
	public boolean isInRenderDistance(T blockEntity, Vec3d pos) { throw new UnsupportedOperationException(); }
}
