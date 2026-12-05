package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.ConduitBlockEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.block.entity.state.ConduitBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.SpriteMapper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

public class ConduitBlockEntityRenderer implements BlockEntityRenderer<ConduitBlockEntity, ConduitBlockEntityRenderState> {
	public static SpriteMapper SPRITE_MAPPER;
	public static SpriteIdentifier BASE_TEXTURE;
	public static SpriteIdentifier CAGE_TEXTURE;
	public static SpriteIdentifier WIND_TEXTURE;
	public static SpriteIdentifier WIND_VERTICAL_TEXTURE;
	public static SpriteIdentifier OPEN_EYE_TEXTURE;
	public static SpriteIdentifier CLOSED_EYE_TEXTURE;
	private SpriteHolder materials;
	private ModelPart conduitEye;
	private ModelPart conduitWind;
	private ModelPart conduitShell;
	private ModelPart conduit;
	public ConduitBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getEyeTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getWindTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getShellTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getPlainTexturedModelData() { throw new UnsupportedOperationException(); }
	public ConduitBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(ConduitBlockEntity conduitBlockEntity, ConduitBlockEntityRenderState conduitBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public void render(ConduitBlockEntityRenderState conduitBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public ConduitBlockEntityRenderer() {}
}
