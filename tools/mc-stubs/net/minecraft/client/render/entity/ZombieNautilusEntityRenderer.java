package net.minecraft.client.render.entity;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.feature.SaddleFeatureRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.render.entity.state.NautilusEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.ZombieNautilusEntity;
import net.minecraft.entity.mob.ZombieNautilusVariant;
import net.minecraft.util.Identifier;
import java.util.Map;

public class ZombieNautilusEntityRenderer extends MobEntityRenderer<ZombieNautilusEntity, NautilusEntityRenderState, NautilusEntityModel> {
	private Map<ZombieNautilusVariant.Model, NautilusEntityModel> models;
	public ZombieNautilusEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	private static Map<ZombieNautilusVariant.Model, NautilusEntityModel> createModels(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public void render(NautilusEntityRenderState nautilusEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(NautilusEntityRenderState nautilusEntityRenderState) { throw new UnsupportedOperationException(); }
	public NautilusEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(ZombieNautilusEntity zombieNautilusEntity, NautilusEntityRenderState nautilusEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public ZombieNautilusEntityRenderer() {}
}
