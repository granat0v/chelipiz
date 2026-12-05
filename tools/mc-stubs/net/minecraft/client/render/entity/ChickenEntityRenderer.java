package net.minecraft.client.render.entity;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.BabyModelPair;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.ChickenEntityModel;
import net.minecraft.client.render.entity.model.ColdChickenEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.ChickenEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.entity.passive.ChickenVariant;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import java.util.Map;

public class ChickenEntityRenderer extends MobEntityRenderer<ChickenEntity, ChickenEntityRenderState, ChickenEntityModel> {
	private Map<ChickenVariant.Model, BabyModelPair<ChickenEntityModel>> babyModelPairMap;
	public ChickenEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	private static Map<ChickenVariant.Model, BabyModelPair<ChickenEntityModel>> createBabyModelPairMap(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public void render(ChickenEntityRenderState chickenEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(ChickenEntityRenderState chickenEntityRenderState) { throw new UnsupportedOperationException(); }
	public ChickenEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(ChickenEntity chickenEntity, ChickenEntityRenderState chickenEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public ChickenEntityRenderer() {}
}
