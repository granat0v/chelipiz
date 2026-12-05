package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.IllagerEntityModel;
import net.minecraft.client.render.entity.state.IllagerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.VindicatorEntity;
import net.minecraft.util.Identifier;

public class VindicatorEntityRenderer extends IllagerEntityRenderer<VindicatorEntity, IllagerEntityRenderState> {
	private static Identifier TEXTURE;
	public VindicatorEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(IllagerEntityRenderState illagerEntityRenderState) { throw new UnsupportedOperationException(); }
	public IllagerEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public VindicatorEntityRenderer() {}
}
