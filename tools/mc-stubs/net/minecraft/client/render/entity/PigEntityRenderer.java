package net.minecraft.client.render.entity;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.BabyModelPair;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.feature.SaddleFeatureRenderer;
import net.minecraft.client.render.entity.model.ColdPigEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PigEntityModel;
import net.minecraft.client.render.entity.state.PigEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.entity.passive.PigVariant;
import net.minecraft.util.Identifier;
import java.util.Map;

public class PigEntityRenderer extends MobEntityRenderer<PigEntity, PigEntityRenderState, PigEntityModel> {
	private Map<PigVariant.Model, BabyModelPair<PigEntityModel>> modelPairs;
	public PigEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	private static Map<PigVariant.Model, BabyModelPair<PigEntityModel>> createModelPairs(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public void render(PigEntityRenderState pigEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(PigEntityRenderState pigEntityRenderState) { throw new UnsupportedOperationException(); }
	public PigEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(PigEntity pigEntity, PigEntityRenderState pigEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public PigEntityRenderer() {}
}
