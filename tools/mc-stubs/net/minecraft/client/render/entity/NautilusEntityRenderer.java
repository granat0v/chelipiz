package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.feature.SaddleFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.NautilusArmorEntityModel;
import net.minecraft.client.render.entity.model.NautilusEntityModel;
import net.minecraft.client.render.entity.model.NautilusSaddleEntityModel;
import net.minecraft.client.render.entity.state.NautilusEntityRenderState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.AbstractNautilusEntity;
import net.minecraft.util.Identifier;

public class NautilusEntityRenderer<T> extends AgeableMobEntityRenderer<T, NautilusEntityRenderState, NautilusEntityModel> {
	private static Identifier TEXTURE;
	private static Identifier BABY_TEXTURE;
	public NautilusEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(NautilusEntityRenderState nautilusEntityRenderState) { throw new UnsupportedOperationException(); }
	public NautilusEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T abstractNautilusEntity, NautilusEntityRenderState nautilusEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public NautilusEntityRenderer() {}
}
