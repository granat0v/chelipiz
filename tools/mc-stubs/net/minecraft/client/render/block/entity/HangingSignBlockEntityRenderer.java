package net.minecraft.client.render.block.entity;

import com.google.common.collect.ImmutableMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.HangingSignBlock;
import net.minecraft.block.WoodType;
import net.minecraft.client.model.*;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.state.property.Properties;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Unit;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Stream;

public class HangingSignBlockEntityRenderer extends AbstractSignBlockEntityRenderer {
	private static String PLANK;
	private static String V_CHAINS;
	private static String NORMAL_CHAINS;
	private static String CHAIN_L1;
	private static String CHAIN_L2;
	private static String CHAIN_R1;
	private static String CHAIN_R2;
	private static String BOARD;
	public static float MODEL_SCALE;
	private static float TEXT_SCALE;
	private static Vec3d TEXT_OFFSET;
	private Map<HangingSignBlockEntityRenderer.Variant, Model.SinglePartModel> models;
	public HangingSignBlockEntityRenderer(BlockEntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public static Model.SinglePartModel createModel(LoadedEntityModels models, WoodType woodType, HangingSignBlockEntityRenderer.AttachmentType attachmentType) { throw new UnsupportedOperationException(); }
	protected float getSignScale() { throw new UnsupportedOperationException(); }
	protected float getTextScale() { throw new UnsupportedOperationException(); }
	public static void setAngles(MatrixStack matrices, float blockRotationDegrees) { throw new UnsupportedOperationException(); }
	protected void applyTransforms(MatrixStack matrices, float blockRotationDegrees, BlockState state) { throw new UnsupportedOperationException(); }
	protected Model.SinglePartModel getModel(BlockState state, WoodType woodType) { throw new UnsupportedOperationException(); }
	protected SpriteIdentifier getTextureId(WoodType woodType) { throw new UnsupportedOperationException(); }
	protected Vec3d getTextOffset() { throw new UnsupportedOperationException(); }
	public static void renderAsItem(SpriteHolder spriteHolder, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, int overlay, Model.SinglePartModel singlePartModel, SpriteIdentifier spriteIdentifier) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData(HangingSignBlockEntityRenderer.AttachmentType attachmentType) { throw new UnsupportedOperationException(); }
	public enum AttachmentType implements StringIdentifiable {
		WALL, CEILING, CEILING_MIDDLE;
		AttachmentType() {}
		private String id;
		AttachmentType(String id) { throw new UnsupportedOperationException(); }
		public static HangingSignBlockEntityRenderer.AttachmentType from(BlockState state) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public record Variant(WoodType woodType, HangingSignBlockEntityRenderer.AttachmentType attachmentType) {
	}
	public HangingSignBlockEntityRenderer() {}
}
