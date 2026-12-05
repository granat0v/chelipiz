package net.minecraft.client.render.block.entity;

import com.google.common.collect.ImmutableMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.SignBlock;
import net.minecraft.block.WoodType;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Unit;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import java.util.Map;

public class SignBlockEntityRenderer extends AbstractSignBlockEntityRenderer {
	public static float SCALE;
	private static Vec3d TEXT_OFFSET;
	private Map<WoodType, SignBlockEntityRenderer.SignModelPair> typeToModelPair;
	public SignBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) { throw new UnsupportedOperationException(); }
	protected Model.SinglePartModel getModel(BlockState state, WoodType woodType) { throw new UnsupportedOperationException(); }
	protected SpriteIdentifier getTextureId(WoodType woodType) { throw new UnsupportedOperationException(); }
	protected float getSignScale() { throw new UnsupportedOperationException(); }
	protected float getTextScale() { throw new UnsupportedOperationException(); }
	private static void setAngles(MatrixStack matrices, float blockRotationDegrees) { throw new UnsupportedOperationException(); }
	protected void applyTransforms(MatrixStack matrices, float blockRotationDegrees, BlockState state) { throw new UnsupportedOperationException(); }
	protected Vec3d getTextOffset() { throw new UnsupportedOperationException(); }
	public static void renderAsItem(SpriteHolder spriteHolder, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, Model.SinglePartModel model, SpriteIdentifier texture) { throw new UnsupportedOperationException(); }
	public static void setTransformsForItem(MatrixStack matrices) { throw new UnsupportedOperationException(); }
	public static Model.SinglePartModel createSignModel(LoadedEntityModels models, WoodType type, boolean standing) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData(boolean standing) { throw new UnsupportedOperationException(); }
	record SignModelPair(Model.SinglePartModel standing, Model.SinglePartModel wall) {
	}
	public SignBlockEntityRenderer() {}
}
