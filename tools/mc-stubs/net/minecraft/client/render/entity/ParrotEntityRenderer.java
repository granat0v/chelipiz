package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.ParrotEntityModel;
import net.minecraft.client.render.entity.state.ParrotEntityRenderState;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class ParrotEntityRenderer extends MobEntityRenderer<ParrotEntity, ParrotEntityRenderState, ParrotEntityModel> {
	private static Identifier RED_BLUE_TEXTURE;
	private static Identifier BLUE_TEXTURE;
	private static Identifier GREEN_TEXTURE;
	private static Identifier YELLOW_TEXTURE;
	private static Identifier GREY_TEXTURE;
	public ParrotEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(ParrotEntityRenderState parrotEntityRenderState) { throw new UnsupportedOperationException(); }
	public ParrotEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(ParrotEntity parrotEntity, ParrotEntityRenderState parrotEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public static Identifier getTexture(ParrotEntity.Variant variant) { throw new UnsupportedOperationException(); }
	public ParrotEntityRenderer() {}
}
