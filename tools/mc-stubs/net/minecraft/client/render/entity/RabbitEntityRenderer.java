package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.RabbitEntityModel;
import net.minecraft.client.render.entity.state.RabbitEntityRenderState;
import net.minecraft.entity.passive.RabbitEntity;
import net.minecraft.util.Identifier;

public class RabbitEntityRenderer extends AgeableMobEntityRenderer<RabbitEntity, RabbitEntityRenderState, RabbitEntityModel> {
	private static Identifier BROWN_TEXTURE;
	private static Identifier WHITE_TEXTURE;
	private static Identifier BLACK_TEXTURE;
	private static Identifier GOLD_TEXTURE;
	private static Identifier SALT_TEXTURE;
	private static Identifier WHITE_SPLOTCHED_TEXTURE;
	private static Identifier TOAST_TEXTURE;
	private static Identifier CAERBANNOG_TEXTURE;
	public RabbitEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(RabbitEntityRenderState rabbitEntityRenderState) { throw new UnsupportedOperationException(); }
	public RabbitEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(RabbitEntity rabbitEntity, RabbitEntityRenderState rabbitEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public RabbitEntityRenderer() {}
}
