package net.minecraft.client.render.entity;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.BabyModelPair;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.CowEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.CowEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.passive.CowVariant;
import net.minecraft.util.Identifier;
import java.util.Map;

public class CowEntityRenderer extends MobEntityRenderer<CowEntity, CowEntityRenderState, CowEntityModel> {
	private Map<CowVariant.Model, BabyModelPair<CowEntityModel>> babyModelPairMap;
	public CowEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	private static Map<CowVariant.Model, BabyModelPair<CowEntityModel>> createBabyModelPairMap(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(CowEntityRenderState cowEntityRenderState) { throw new UnsupportedOperationException(); }
	public CowEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(CowEntity cowEntity, CowEntityRenderState cowEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public void render(CowEntityRenderState cowEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public CowEntityRenderer() {}
}
