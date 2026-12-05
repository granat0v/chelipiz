package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.IllagerEntityModel;
import net.minecraft.client.render.entity.state.EvokerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.SpellcastingIllagerEntity;
import net.minecraft.util.Identifier;

public class EvokerEntityRenderer<T> extends IllagerEntityRenderer<T, EvokerEntityRenderState> {
	private static Identifier TEXTURE;
	public EvokerEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(EvokerEntityRenderState evokerEntityRenderState) { throw new UnsupportedOperationException(); }
	public EvokerEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T spellcastingIllagerEntity, EvokerEntityRenderState evokerEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public EvokerEntityRenderer() {}
}
