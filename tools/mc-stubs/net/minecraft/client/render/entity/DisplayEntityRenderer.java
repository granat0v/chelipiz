package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.RenderCommandQueue;
import net.minecraft.client.render.entity.state.BlockDisplayEntityRenderState;
import net.minecraft.client.render.entity.state.DisplayEntityRenderState;
import net.minecraft.client.render.entity.state.ItemDisplayEntityRenderState;
import net.minecraft.client.render.entity.state.TextDisplayEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.decoration.DisplayEntity;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.math.AffineTransformation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import java.util.ArrayList;
import java.util.List;

public abstract class DisplayEntityRenderer<T, S, ST> extends EntityRenderer<T, ST> {
	private EntityRenderManager renderDispatcher;
	public DisplayEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected Box getBoundingBox(T displayEntity) { throw new UnsupportedOperationException(); }
	protected boolean canBeCulled(T displayEntity) { throw new UnsupportedOperationException(); }
	private static int getBrightnessOverride(DisplayEntity entity) { throw new UnsupportedOperationException(); }
	protected int getSkyLight(T displayEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(T displayEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	protected float getShadowRadius(ST displayEntityRenderState) { throw new UnsupportedOperationException(); }
	protected float getShadowOpacity(ST displayEntityRenderState) { throw new UnsupportedOperationException(); }
	public void render(ST displayEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private Quaternionf getBillboardRotation(DisplayEntity.RenderState renderState, ST state, Quaternionf rotation) { throw new UnsupportedOperationException(); }
	private static float getBackwardsYaw(float yaw) { throw new UnsupportedOperationException(); }
	private static float getNegatedPitch(float pitch) { throw new UnsupportedOperationException(); }
	private static <T extends DisplayEntity>float lerpYaw(T entity, float deltaTicks) { throw new UnsupportedOperationException(); }
	private static <T extends DisplayEntity>float lerpPitch(T entity, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected abstract void render(ST state, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, float tickProgress);
	public void updateRenderState(T displayEntity, ST displayEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public static class BlockDisplayEntityRenderer extends DisplayEntityRenderer<DisplayEntity.BlockDisplayEntity, DisplayEntity.BlockDisplayEntity.Data, BlockDisplayEntityRenderState> {
		public BlockDisplayEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
		public BlockDisplayEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
		public void updateRenderState(DisplayEntity.BlockDisplayEntity blockDisplayEntity, BlockDisplayEntityRenderState blockDisplayEntityRenderState, float f) { throw new UnsupportedOperationException(); }
		public void render(BlockDisplayEntityRenderState blockDisplayEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, float f) { throw new UnsupportedOperationException(); }
		public BlockDisplayEntityRenderer() {}
	}
	public static class ItemDisplayEntityRenderer extends DisplayEntityRenderer<DisplayEntity.ItemDisplayEntity, DisplayEntity.ItemDisplayEntity.Data, ItemDisplayEntityRenderState> {
		private ItemModelManager itemModelManager;
		public ItemDisplayEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
		public ItemDisplayEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
		public void updateRenderState(DisplayEntity.ItemDisplayEntity itemDisplayEntity, ItemDisplayEntityRenderState itemDisplayEntityRenderState, float f) { throw new UnsupportedOperationException(); }
		public void render(ItemDisplayEntityRenderState itemDisplayEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, float f) { throw new UnsupportedOperationException(); }
		public ItemDisplayEntityRenderer() {}
	}
	public static class TextDisplayEntityRenderer extends DisplayEntityRenderer<DisplayEntity.TextDisplayEntity, DisplayEntity.TextDisplayEntity.Data, TextDisplayEntityRenderState> {
		private TextRenderer displayTextRenderer;
		public TextDisplayEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
		public TextDisplayEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
		public void updateRenderState(DisplayEntity.TextDisplayEntity textDisplayEntity, TextDisplayEntityRenderState textDisplayEntityRenderState, float f) { throw new UnsupportedOperationException(); }
		private DisplayEntity.TextDisplayEntity.TextLines getLines(Text text, int width) { throw new UnsupportedOperationException(); }
		public void render(TextDisplayEntityRenderState textDisplayEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, float f) { throw new UnsupportedOperationException(); }
		public TextDisplayEntityRenderer() {}
	}
	public DisplayEntityRenderer() {}
}
